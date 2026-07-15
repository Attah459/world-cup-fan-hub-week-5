# Lab 4 - Advanced Spring Data JPA (Custom Queries & Dynamic Pagination)

## Course Information
**Course:** CPAN 228  
**Topic:** Custom Repository Queries & Pagination with Spring Data JPA

## Overview
In Lab 3 you converted the in-memory **WatchEvent** system into a persistent JPA database system. Now you'll take it further by implementing custom repository methods using both derived queries and `@Query` annotations. You'll then refactor the `WatchEventController` to support pagination and multi-criteria sorting, and finally update the `events.html` template with search, sorting, and pagination controls. You can use the `home.html` (which shows participating Teams) as a reference!

## Getting Started
Follow the standard workflow below to begin your lab assignment:

### GitHub Setup
1. **Fork the Repository** on GitHub to your account.
2. **Clone Your Fork** locally:
   ```bash
   git clone https://github.com/YOUR-USERNAME/world-cup-fan-hub.git
   cd world-cup-fan-hub
   ```
3. **Create a Feature Branch** for Lab 4:
   ```bash
   git checkout -b feature/lab4-yourname
   ```
   *(e.g., `feature/lab4-john-doe`)*

---

## Reference Examples in Codebase
As part of the lecture demo, the `Team` model has been fully configured to support search, custom queries, pagination, and sorting:
- **Custom JPA Queries:** Check [TeamRepositoryJpa.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/repository/TeamRepositoryJpa.java) for examples of derived query methods (e.g., `findByNameContainingIgnoreCase`, `findByRankLessThan`) and custom `@Query` JPQL queries (e.g., `findEliteTeams`, `findTopTeams`).
- **Pagination & Sorting Controller Logic:** Check [TeamController.java](file:///src/main/java/com/cpan228/World/Cup/Event/Hub/controllers/TeamController.java) to see how page requests, sorting directions, and query filters are handled.
- **Thymeleaf Template Integration:** Check [home.html](file:///src/main/resources/templates/home.html) for search form filters, column-header sorting toggles, and bootstrap-styled pagination controls.

---

## Lab 4 Assignment

In this lab, you will implement pagination, sorting, search, and custom queries for the **WatchEvent** system.

### Part 1 — Add Custom Query Methods to WatchEventRepository
Open `WatchEventRepository` and add the following custom methods to support searching and filtering watch events:

#### Derived Query Methods (use Spring Data method naming convention):
1. **`findByTitleContainingIgnoreCase(String title, Pageable pageable)`**
   - Returns watch events whose title contains the search term (case-insensitive).
   - Returns a `Page<WatchEvent>`.
2. **`findByCapacityGreaterThan(int capacity, Pageable pageable)`**
   - Returns watch events with capacity greater than the specified value.
   - Returns a `Page<WatchEvent>`.

#### `@Query` Methods (use JPQL):
3. **`findLargestEvents(Pageable pageable)`**
   - Use a custom JPQL query: `SELECT e FROM WatchEvent e ORDER BY e.capacity DESC`
   - Returns the largest events ranked by capacity (descending).
   - Returns a `Page<WatchEvent>`.
4. **`findEventsByVenueAndCapacity(String venue, int minCapacity, Pageable pageable)`**
   - Use a custom JPQL query with two parameters: `SELECT e FROM WatchEvent e WHERE e.venue LIKE %?1% AND e.capacity >= ?2 ORDER BY e.eventTime ASC`
   - Finds events whose venue matches the search term (partial match) and have a capacity of at least the specified minimum, ordered by event date/time.
   - Returns a `Page<WatchEvent>`.

---

### Part 2 — Refactor WatchEventController for Pagination & Sorting
Update the `WatchEventController` to handle the following request parameters and route requests to the appropriate repository queries:

1. **Pagination Parameters:** `@RequestParam` for `page` (default: 0) and `size` (default: 5).
2. **Sorting Parameters:** `@RequestParam` for `sort` (default: "id") and `direction` (default: "ASC").
   - Allow sorting by: `id`, `title`, `venue`, `capacity`, `eventTime`.
3. **Search & Filter Parameters:**
   - `@RequestParam` for `search` (optional search string).
   - `@RequestParam` for `filterType` (default: "all") to choose which custom query to use:
     - `title` → Use `findByTitleContainingIgnoreCase()`
     - `capacity` → Use `findByCapacityGreaterThan()` (parse the `search` input as an integer; default to `0` if format is invalid)
     - `largest` → Use `findLargestEvents()`
     - `venueCapacity` → Use `findEventsByVenueAndCapacity()` (pass `search` as the venue query, and a fixed capacity limit like `10` or `20` as the minimum capacity)
     - Default: Show all events using `findAll(pageable)`.

Pass these attributes to the Thymeleaf model:
- `events` (List of watch events on the current page, i.e., `eventPage.getContent()`)
- `totalPages`, `totalElements`, `currentPage`, `pageSize`
- `hasPrevious`, `hasNext`
- `search`, `sort`, `direction`, `filterType`

---

### Part 3 — Update events.html Template
Update the `events.html` template to support filtering, sorting, and pagination controls. Use `home.html` as a reference!

1. **Search/Filter Form at the top:**
   - Add a text input for search.
   - Add a dropdown selection for filter types (All, By Title, By Capacity, Largest, Venue & Min Capacity).
   - Add Search and Reset buttons. Make sure fields preserve their selected values on submission.
2. **Sorting Controls:**
   - Add clickable sorting links at the top of the event listing or headers to sort by: Title, Venue, Capacity, and Event Time.
   - Toggle between `ASC` and `DESC` on click, and display indicator arrows (↑ or ↓) representing the active sort column and direction.
3. **Pagination Navigation:**
   - Add Bootstrap-styled navigation buttons: First, Previous, Page Numbers, Next, and Last.
   - Display a text block such as: "Page X of Y (Z total events)".
   - Make sure Thymeleaf parameter paths preserve all query parameters (search, filterType, sort, direction, size) during pagination clicks.

---

## Testing Your Work
Verify each of the following manually:
1. **Create & List** — Create a valid watch event and confirm it appears in the paginated list.
2. **Pagination** — Set small page sizes (e.g. `size=2`) and verify navigation links.
3. **Sorting** — Click sorting controls for Title, Capacity, and Event Time and verify the list ordering.
4. **Search by Title** — Enter a partial title in the search box, select "By Title", and verify results.
5. **Filter by Capacity** — Select "By Capacity", search for a capacity threshold (e.g. 50), and verify the list.
6. **Largest Events** — Select "Largest" and confirm events rank by capacity descending.
7. **Venue & Capacity** — Select "Venue & Min Capacity", enter a venue search query, and verify the filtered result.

---

## Development Workflow
```bash
# Run the app
mvn spring-boot:run

# Commit your changes
git add .
git commit -m "Lab 4: Implement custom repository queries with pagination and sorting for WatchEvent"

# Push to your fork
git push origin feature/lab4-yourname
```
