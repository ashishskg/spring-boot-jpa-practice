# spring-boot-jpa-practice

Java 21 + Spring Boot 3 + Hibernate 6 (Jakarta) playground to run multiple JPA/Hibernate mapping concepts.

## Prerequisites

- MySQL running on localhost:3306
- Database `hibernate_concepts` exists
- MySQL user: `root`
- Password: `ashishpwd`

## Run

List available concepts:

```bash
mvn -q spring-boot:run
```

Run a concept:

```bash
mvn -q spring-boot:run -Dspring-boot.run.arguments="--concept=c01"
```

## Concepts (in learning order)

- c01: TABLE_PER_CLASS inheritance (implicit polymorphism)
- c02: TABLE_PER_CLASS inheritance (UNION polymorphism query)
- c03: SINGLE_TABLE inheritance with discriminator
- c04: JOINED inheritance strategy
- c05: @ElementCollection Set<String>
- c06: Bag-like collection (List<String> + @OrderColumn)
- c07: @ElementCollection List<String> with @OrderColumn
- c08: @ElementCollection Map<String,String>
- c09: SortedSet element collection (TreeSet)
- c10: Ordered element collection (List<String> + @OrderColumn)
- c11: Set<@Embeddable> with @ElementCollection
- c12: List<@Embeddable> with @OrderColumn
- c13: Map<String, @Embeddable> with @ElementCollection
- c14: Map<@EmbeddableKey, @EmbeddableValue> with @ElementCollection
- c15: One-to-one shared primary key (@MapsId)
- c16: One-to-one with PK join column (shared id)
- c17: One-to-one using @JoinColumn
- c18: One-to-one using @JoinTable
- c19a: One-to-many bag-like (List without @OrderColumn)
- c19b: One-to-many List with @OrderColumn
- c20: One-to-many using join table
- c21: One-to-many embeddable collection (@ElementCollection)
- c22: Embeddable collection table with @OrderColumn
- c23: Many-to-many bidirectional
- c24: Many-to-many using link entity (composite key)
- c25: Many-to-many ternary using element collection
- c26: One-to-many MapKey mapping
- c27: Many-to-many Map-based ternary
