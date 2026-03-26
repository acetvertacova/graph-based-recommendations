package org.example.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.neo4j.core.Neo4jClient;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;

@Service
@RequiredArgsConstructor
public class InitService {
    private final Neo4jClient neo4jClient;

    @PostConstruct
    public void init() {
        initDatabase();
        runGdsAnalysis();
    }

    @Transactional
    public void initDatabase() {
        // truncate before reload
        neo4jClient.query("MATCH (n) DETACH DELETE n").run();

        neo4jClient.query("""
            CREATE (s1:Style {id: 's1', name: 'Scandi'}),
                   (s2:Style {id: 's2', name: 'Loft'}),
                   (c1:Category {id: 'c1', name: 'Sofas'}),
                   (c2:Category {id: 'c2', name: 'Tables'})
            """).run();

        neo4jClient.query("""
            CREATE (f1:Furniture {id: 'f1', name: 'White Oak Sofa', price: 500.0}),
                   (f2:Furniture {id: 'f2', name: 'Scandi Coffee Table', price: 150.0}),
                   (f3:Furniture {id: 'f3', name: 'Black Leather Sofa', price: 800.0}),
                   (f4:Furniture {id: 'f4', name: 'Industrial Metal Table', price: 300.0})
            
            WITH f1, f2, f3, f4
            MATCH (scandi:Style {name: 'Scandi'}), (loft:Style {name: 'Loft'}),
                  (sofas:Category {name: 'Sofas'}), (tables:Category {name: 'Tables'})
            
            CREATE (f1)-[:HAS_STYLE]->(scandi), (f1)-[:BELONG_TO]->(sofas),
                   (f2)-[:HAS_STYLE]->(scandi), (f2)-[:BELONG_TO]->(tables),
                   (f3)-[:HAS_STYLE]->(loft), (f3)-[:BELONG_TO]->(sofas),
                   (f4)-[:HAS_STYLE]->(loft), (f4)-[:BELONG_TO]->(tables)
            """).run();

        neo4jClient.query("""
            CREATE (u1:User {id: 'u1', username: 'Ivan', email: 'ivan@test.com'}),
                   (u2:User {id: 'u2', username: 'Maria', email: 'maria@test.com'}),
                   (u3:User {id: 'u3', username: 'Alex', email: 'alex@test.com'})
            
            WITH u1, u2, u3
            MATCH (f1:Furniture {id: 'f1'}), (f2:Furniture {id: 'f2'}), 
                  (f3:Furniture {id: 'f3'}), (f4:Furniture {id: 'f4'})
            
            CREATE (u1)-[:PURCHASED]->(f1), (u1)-[:PURCHASED]->(f2)
            CREATE (u2)-[:PURCHASED]->(f1)
            CREATE (u3)-[:PURCHASED]->(f3)
            """).run();
    }

    @Transactional
    public void runGdsAnalysis() {
        try {
            neo4jClient.query("CALL gds.graph.drop('furniture-graph', false)").run();

            neo4jClient.query("""
                CALL gds.graph.project(
                  'furniture-graph',
                  ['User', 'Furniture'],
                  {
                    PURCHASED: { orientation: 'UNDIRECTED' }
                  }
                )
                """).run();

            // Node Similarity
            neo4jClient.query("""
                CALL gds.nodeSimilarity.write('furniture-graph', {
                    writeRelationshipType: 'SIMILAR_USER',
                    writeProperty: 'score'
                })
                """).run();

        } catch (Exception e) {
            System.err.println("Err: " + e.getMessage());
        }
    }
}
