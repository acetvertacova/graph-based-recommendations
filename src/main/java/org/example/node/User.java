package org.example.node;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import org.springframework.data.neo4j.core.schema.*;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Node("User")
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;

    @Property("username")
    private String username;

    @Property("email")
    private String email;

    @Relationship(type = "PURCHASED", direction = Relationship.Direction.OUTGOING)
    private Set<Furniture> purchases = new HashSet<>();

    @Relationship(type = "VIEWED", direction = Relationship.Direction.OUTGOING)
    private Set<Furniture> viewedFurniture = new HashSet<>();
}
