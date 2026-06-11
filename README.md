# Lab 2 - Thymeleaf - Post Mapping & Validation Demo
## Course Information
**Course:** CPAN 228  
**Topic:** Implementing Controllers, Post Mappings & Form Validation with Thymeleaf

## Getting Started
This is a starter template for your lab assignments. Follow the GitHub setup below before beginning your work.

### GitHub Setup
1. **Fork the Repository**
   - Go to the repository on GitHub
   - Click the "Fork" button in the top-right corner
   - This creates your own copy of the project

2. **Clone Your Fork**
   ```bash
   git clone https://github.com/YOUR-USERNAME/world-cup-fan-hub-week-2.git
   cd world-cup-fan-hub-week-2
   ```

3. **Add Upstream Remote**
   ```bash
   git remote add upstream https://github.com/Web-App-Development-S-2026/world-cup-fan-hub-week-2.git
   ```

4. **Pull Latest Changes**
   ```bash
   git pull upstream main
   ```

5. **Create a Feature Branch**
   ```bash
   git checkout -b feature/lab-yourname
   ```
   *(Replace yourname with your actual name, e.g., feature/lab2-john-doe)*

## Lab 2 Assignment
### Watch Event Form Submission

In this lab, you will implement a creation form and submission system for **Watch Events** (where fans gather to watch the World Cup games). The starter codebase already has the `WatchEvent` model class defined and seeded with 3 default opening games in the schedule.

### Requirements

#### 1. Controller & Service Implementation
Create a new `WatchEventController` and a supporting class/service to manage watch events:
- **Service/List:** Maintain an in-memory list of `WatchEvent` objects.
- **GET `/create-event`:** Render a registration form to create a new watch event. 
  - Add a new `WatchEvent` object to the model to bind with the form.
  - Pass the list of scheduled matches (from `MatchService`) to the model so users can choose which match the event is for.
- **POST `/create-event`:** Process the submitted form data.
  - Fetch the selected `Match` object using its ID (from the selected match in the form), set it on the `WatchEvent`, add the `WatchEvent` to your list, and redirect to the event listing page.
- **GET `/events`:** Render a list of all registered watch events in a table or structured view.

#### 2. Templates & Display
- **Create Event Template (`create-event.html`):**
  - Design a form matching the app's dark green aesthetics using Bootstrap.
  - Use `th:object` and `th:field` to bind to the model.
  - Include a dropdown select for matches populated dynamically from the model.
- **Events List Template (`events.html`):**
  - Render all registered watch events in a table or as clean cards.
  - Show the event title, venue, date & time, capacity, and the associated match (Home Team vs Away Team).
- **Navigation Update:**
  - Update `navbar.html` to include links to `Events` (`/events`) and `Create Event` (`/create-event`).

### Development Workflow
1. Create your feature branch with your name
2. Make changes for the lab assignment
3. Test locally: `mvn spring-boot:run`
4. Commit your changes:
   ```bash
   git add .
   git commit -m "Lab 2: Implement WatchEventController and Templates"
   ```
5. Push to your fork:
   ```bash
   git push origin feature/lab-yourname
   ```
6. Create a pull request

## Resources
- **Thymeleaf Cheat Sheet:** Common Thymeleaf syntax and patterns (see `THYMELEAF_CHEATSHEET.md`)
- **Spring Boot Documentation**
- **Thymeleaf Official Docs**

## Thymeleaf Reference Quick Table

| Attribute | Purpose |
|---|---|
| `th:text` | Display variable (escaped HTML) |
| `th:utext` | Display variable (raw HTML) |
| `th:href` | Generate URLs |
| `th:src` | Bind image/resource URLs |
| `th:value` | Bind form input values |
| `th:each` | Loop through collections |
| `th:if` | Conditional rendering (true) |
| `th:unless` | Conditional rendering (false) |
| `th:switch`/`case` | Multiple conditions |
| `th:object` | Bind form to model object |
| `th:field` | Bind form input to model field |
| `th:errors` | Display field validation errors |
| `th:class` | Conditional CSS classes |
| `th:style` | Conditional inline styles |
| `th:with` | Define local variables |
| `th:insert` | Include fragment as child |
| `th:replace` | Replace element with fragment |

**Expressions:**
- `@{}` : URL expression
- `${}` : Variable expression
- `*{}` : Object variable expression
- `#{}` : Utility object expression
