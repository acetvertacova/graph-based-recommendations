package org.example.repository;

import org.example.node.Furniture;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FurnitureRepository extends Neo4jRepository<Furniture, String> {
    @Query("""
    MATCH (u:User {id: $userId})-[:PURCHASED|VIEWED]->(history:Furniture)
    MATCH (history)-[:HAS_STYLE|BELONG_TO]->(feature)
    MATCH (rec:Furniture)-[:HAS_STYLE|BELONG_TO]->(feature)
    WHERE NOT (u)-[:PURCHASED]->(rec) AND rec <> history
    WITH rec, count(feature) AS score
    RETURN rec
    ORDER BY score DESC
    LIMIT $limit
    """)
    List<Furniture> getContentBasedRecommendations(String userId, int limit);

    @Query("""
    MATCH (u:User {id: $userId})-[:PURCHASED]->(:Furniture)<-[:PURCHASED]-(other:User)
    MATCH (other)-[:PURCHASED]->(rec:Furniture)
    WHERE NOT (u)-[:PURCHASED]->(rec)
    RETURN rec, count(other) AS weight
    ORDER BY weight DESC
    LIMIT $limit
    """)
    List<Furniture> getUserBasedRecommendations(String userId, int limit);

    @Query("""
    MATCH (u:User {id: $userId})-[rel:SIMILAR_USER]->(similar)
    MATCH (similar)-[:PURCHASED]->(rec:Furniture)
    WHERE NOT (u)-[:PURCHASED]->(rec)
    RETURN rec
    ORDER BY rel.score DESC
    LIMIT $limit
    """)
    List<Furniture> getGdsRecommendations(String userId, int limit);
}
