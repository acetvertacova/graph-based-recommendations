package org.example.node;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Setter
@Getter
@Node("Collection")
@NoArgsConstructor
@AllArgsConstructor
public class Collection {
    @Id
    private String id;

    @Property("name")
    private String name;
}
