# Lab 3 - Spring Boot Data JPA & Relationships

## Course Information
**Course:** CPAN 228  
**Topic:** Spring Data JPA, Entity Mapping, Relationships, and Query Methods

## Getting Started
Follow the standard workflow below to begin your lab assignment:

### GitHub Setup
1. **Fork the Repository** on GitHub to your account.
2. **Clone Your Fork** locally:
   ```bash
   git clone https://github.com/YOUR-USERNAME/world-cup-fan-hub.git
   cd world-cup-fan-hub
   ```
3. **Create a Feature Branch** for Lab 3:
   ```bash
   git checkout -b feature/lab3-yourname
   ```
   *(e.g., `feature/lab3-john-doe`)*

---

## Reference Examples in Codebase
As part of the lecture demo, the `Team` and `Match` models have been fully refactored into JPA entities with database persistence:
- **JPA Entities & Relationships:** Check [Team.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/model/Team.java) and [Match.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/model/Match.java) (which includes a `@ManyToOne` relationship to both home and away teams).
- **Comparison of JDBC vs JPA:** Compare [TeamRepositoryJDBC.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/repository/TeamRepositoryJDBC.java) (manual `JdbcTemplate` implementation) against [TeamRepositoryJPA.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/repository/TeamRepositoryJPA.java) (Spring Data JPA).
- **Custom JPA Queries:** Look at [TeamRepositoryJPA.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/repository/TeamRepositoryJPA.java) for examples of derived query methods (e.g., `findByConfederation`, `findByRankLessThan`) and custom `@Query` JPQL queries.

---

## Lab 3 Assignment

In this lab, you will convert the in-memory **WatchEvent** system from Lab 2 into a persistent JPA database system.

### Part 1 — Annotate the WatchEvent Entity
Open [WatchEvent.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/model/WatchEvent.java). Turn it into a proper JPA Entity so Hibernate can map it to H2 database tables automatically.

**Requirements:**
1. Annotate the class with `@Entity` and `@Table(name = "WATCH_EVENTS")`.
2. Annotate the `id` field with `@Id` and `@GeneratedValue(strategy = GenerationType.IDENTITY)` to support auto-increment.
3. Map the relationship with `Match` using `@ManyToOne` and `@JoinColumn(name = "match_id")`.
4. **Validation Rules:** Add Spring Validation annotations to enforce:
  - `title`: Cannot be blank or empty (`@NotBlank`).
  - `venue`: Cannot be blank or empty (`@NotBlank`).
  - `dateTime`: Must be in the present or future (`@FutureOrPresent`) and not null (`@NotNull`).
  - `capacity`: Must be a minimum of `1` (`@Min(1)`) and not null (`@NotNull`).

### Part 2 — Create WatchEventRepository
Create a new interface named `WatchEventRepository` inside the package `com.cpan228.World.Cup.Event.Hub.repository`.

**Requirements:**
1. Make it extend `CrudRepository<WatchEvent, Long>` or `JpaRepository<WatchEvent, Long>`.
2. Annotate it with `@Repository`.

### Part 3 — Refactor Service and Controller
Update the back-end logic to interact with the database instead of the in-memory array list:

1. **WatchEventService**:
  - Refactor `WatchEventService` to inject `WatchEventRepository`.
  - Update `getWatchEvents()` to return all records using the repository's `findAll()`.
  - Update `addWatchEvent(WatchEvent)` to save using the repository's `save(event)`.
2. **WatchEventController**:
  - Enable validation by adding `@Valid` and `BindingResult` parameters to the POST mapping method (`/create-event`).
  - If validation errors exist, reject the submission and re-render the `create-event` form.
3. **Form Views (Thymeleaf)**:
  - Update `create-event.html` to output field errors (using `th:errors` and checking `#fields.hasErrors`) for validation feedback.

---

## Testing Your Work
Before submitting:
1. Verify the application builds and starts: `mvn spring-boot:run`.
2. Go to `/create-event` and try submitting invalid details (e.g. empty title, negative capacity). Verify that validation errors are displayed.
3. Submit valid details, check that you are redirected to `/events`, and confirm that the event details (including the associated Match) are printed in the table.
