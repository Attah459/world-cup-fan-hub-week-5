# World Cup Fan & Event Hub

Welcome to the World Cup Fan & Event Hub repository. This week, we focused on transitioning to a database architecture and setting up comprehensive server-side form validations.

> [!NOTE]
> **There is no lab assignment for this week.** All work has been incorporated directly into this project.

---

## What Was Achieved

### 1. Database Integration
- **H2 In-Memory Database Setup**: Integrated a lightweight, in-memory H2 database to persist and manage teams.
- **Schema & Seeding**:
  - Defined the database structure in [schema.sql](src/main/resources/schema.sql).
  - Seeded initial team data in `data.sql`.
- **JDBC Repositories**: Replaced in-memory data structures in `TeamService` with database queries using Spring `JdbcTemplate` inside the `TeamRepositoryJDC` repository.

### 2. Validation Implementation
- **Model Constraints**: Applied validation annotations to the `Match` model fields (e.g., ensuring `matchTime` uses `@FutureOrPresent` and that teams are not null).
- **Controller Validations**:
  - Implemented `@Valid` form parsing in `MatchController` to validate the incoming match submissions.
  - Added custom server-side validation rules, such as preventing a team from playing against itself (Home Team and Away Team cannot be identical).
- **Thymeleaf Integration**:
  - Linked input errors dynamically using `th:errors` and `th:classappend` to show the exact server-side validation messages with Bootstrap styling.

---

## Resources & Guides

- **Validation Cheat Sheet**: For detail on Java Bean constraints, Controller handlers, and Thymeleaf integration, see [VALIDATION_CHEAT_SHEET.md](VALIDATION_CHEAT_SHEET.md).
- **Thymeleaf Cheat Sheet**: General syntax and rendering cheat sheet is available in `THYMELEAF_CHEATSHEET.md`.
