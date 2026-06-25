# CPAN 228: Spring Data JPA Cheat Sheet
This guide helps transition your database knowledge from traditional **SQL / JDBC Template** concepts to **Spring Data JPA (Object-Relational Mapping)**.

---

## 1. Core Concept Comparison: SQL vs. JPA

| Traditional Database Concept | Spring Data JPA Concept | Description |
|---|---|---|
| **Table** (e.g., `TEAM`) | **Entity Class** (e.g., `Team.java`) | A Java class mapped directly to a database table. |
| **Row / Record** | **Entity Object Instance** | A single row in a table is represented by a Java object. |
| **Column** (e.g., `team_rank`) | **Field / Property** (e.g., `private int rank;`) | Class properties represent columns in the database. |
| **Foreign Key (FK)** | **Object Relationship** (e.g., `@ManyToOne`) | Instead of foreign key IDs, Java classes contain references to other entity objects directly. |
| **`SELECT` / `INSERT` / `UPDATE`** | **Repository Methods** (`findAll`, `save`) | Methods on interfaces that execute operations dynamically. |

---

## 2. Standard JPA Entity Annotations

To turn a plain Java class into a JPA entity, annotate it with `jakarta.persistence` annotations:

```java
import jakarta.persistence.*;

@Entity                     // Tells JPA/Hibernate that this is a database table entity
@Table(name = "TEAMS")      // Explicitly specifies the database table name (defaults to class name)
public class Team {

    @Id                     // Defines this field as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database automatically increments this ID
    private Long id;

    @Column(name = "team_name", nullable = false, length = 100) // Customizes column constraints and names
    private String name;

    @Column(name = "group_name")
    private String group;

    private String confederation; // Mapped automatically to a column named "confederation" (uses property name)
}
```

### Common Column Mappings

*   **`@Id`**: Marks the primary key.
*   **`@GeneratedValue(strategy = GenerationType.IDENTITY)`**: Used for auto-increment fields.
*   **`@Column(name="col_name")`**: Renames column matching (e.g., camelCase in Java `flagUrl` to snake_case `flag_url` in DB).
*   **`@Column(nullable = false)`**: Adds a `NOT NULL` constraint to the database column.

---

## 3. Mapping Relationships (Many-to-One)

Instead of manually fetching foreign keys and executing extra joins in JDBC row mappers, JPA handles relationships using object references.

### Example: A `Match` has Home and Away `Team`s

#### Database Foreign Key Schema:
```sql
CREATE TABLE MATCHES (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    home_team_id BIGINT,
    away_team_id BIGINT,
    FOREIGN KEY (home_team_id) REFERENCES TEAM(id),
    FOREIGN KEY (away_team_id) REFERENCES TEAM(id)
);
```

#### Corresponding JPA Entity:
```java
@Entity
@Table(name = "MATCHES")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Establishes that many matches can share the same home team
    @JoinColumn(name = "home_team_id") // Maps the foreign key column in the MATCHES table
    private Team homeTeam; // References the Team entity object directly

    @ManyToOne
    @JoinColumn(name = "away_team_id")
    private Team awayTeam;
}
```

---

## 4. Spring Data JPA Repositories

In traditional JDBC, we write classes with `JdbcTemplate` boilers. In Spring Data JPA, we create an **interface** extending `CrudRepository` or `JpaRepository`—Spring generates all implementation code automatically at runtime!

```java
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepositoryJPA extends CrudRepository<Team, Long> {
    // Basic CRUD operations are inherited automatically!
}
```

### Inherited Methods (No Code Required)

| Method | SQL Operation Executed | Java Usage |
|---|---|---|
| `save(entity)` | `INSERT INTO ...` or `UPDATE ...` | Saves a new entity or updates an existing one |
| `findById(id)` | `SELECT * FROM table WHERE id = ?` | Returns an `Optional<Entity>` |
| `findAll()` | `SELECT * FROM table` | Returns an `Iterable<Entity>` |
| `deleteById(id)` | `DELETE FROM table WHERE id = ?` | Deletes a record by primary key |
| `count()` | `SELECT COUNT(*) FROM table` | Returns the total count of rows |
| `existsById(id)` | `SELECT 1 FROM table WHERE id = ?` | Returns boolean check of existence |

---

## 5. Derived Query Methods (Query Derivation)

Spring Data JPA parses method names to generate SQL dynamically. Methods must start with prefixes like `findBy`, `countBy`, or `existsBy`.

### Derived Query Method Operators

| Method Name Signature | SQL Generated | Description |
|---|---|---|
| `List<Team> findByConfederation(String conf);` | `WHERE confederation = ?` | Simple equality |
| `List<Team> findByRankLessThan(int rank);` | `WHERE team_rank < ?` | Numerical comparison |
| `List<Team> findByGroupAndRank(String g, int r);` | `WHERE group_name = ? AND team_rank = ?` | Multi-conditional `AND` |
| `List<Team> findByNameContaining(String str);` | `WHERE name LIKE %?%` | Substring search |
| `List<Match> findByMatchTimeAfter(LocalDateTime t);` | `WHERE match_time > ?` | Date/time filters |
| `boolean existsByGroup(String group);` | `SELECT count(*) > 0 ...` | Check existence |

---

## 6. Custom Queries using JPQL (`@Query`)

If a query is too complex for method names, write a custom query using **JPQL (Java Persistence Query Language)**.

> [!NOTE]
> **JPQL vs SQL**: JPQL queries **Java Classes (Entities) and their fields**, not database tables and columns.

```java
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface TeamRepositoryJPA extends CrudRepository<Team, Long> {

    // JPQL Query Example
    // Uses entity class 'Team' and property 'confederation' (not TEAM table / confederation column)
    @Query("SELECT t FROM Team t WHERE t.confederation = :conf AND t.rank < :maxRank")
    List<Team> findTopTeams(
        @Param("conf") String confederation, 
        @Param("maxRank") int maxRank
    );
}
```

---

## 7. Direct Code Comparison: JDBC vs. JPA

### Scenario: Find a team by its Primary Key

#### JDBC Template Implementation (Imperative)
```java
@Repository
public class TeamRepositoryJDBC {
    private final JdbcTemplate jdbcTemplate;

    public TeamRepositoryJDBC(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Team findById(Long id) {
        String sql = "SELECT id, name, group_name, confederation, team_rank, flag_url FROM TEAM WHERE id = ?";
        List<Team> results = jdbcTemplate.query(sql, (rs, rowNum) -> new Team(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("group_name"),
            rs.getString("confederation"),
            rs.getInt("team_rank"),
            rs.getString("flag_url")
        ), id);
        return results.isEmpty() ? null : results.get(0);
    }
}
```

#### Spring Data JPA Implementation (Declarative)
```java
@Repository
public interface TeamRepositoryJPA extends CrudRepository<Team, Long> {
    // Inherited from CrudRepository: Optional<Team> findById(Long id)
}
```

#### Service Layer Usage
```java
@Service
public class TeamService {
    
    // Injected JPA Repository
    private final TeamRepositoryJPA teamRepository; 

    public TeamService(TeamRepositoryJPA teamRepository) {
        this.teamRepository = teamRepository;
    }

    public Team getTeam(Long id) {
        // JPA findById returns Optional, so we unwrap using .orElse(null)
        return teamRepository.findById(id).orElse(null);
    }
}
```
