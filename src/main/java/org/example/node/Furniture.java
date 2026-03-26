package org.example.node;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import org.springframework.data.neo4j.core.schema.*;

import java.util.Set;

@Setter
@Getter
@Node("Furniture")
@NoArgsConstructor
@AllArgsConstructor
public class Furniture {
    @Id
    private String id;

    @Property(name = "name")
    private String name;

    @Property
    private Double price;

    @Relationship(type = "PART_OF")
    private Collection collection;

    @Relationship(type = "HAS_STYLE")
    private Set<Style> styles;

    @Relationship(type = "BELONG_TO")
    private Category category;

    @Relationship(type = "HAS_COLOR")
    private Color color;
}
