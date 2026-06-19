# Spring Boot & Thymeleaf Validation Cheat Sheet

This cheat sheet provides a quick reference for implementing validation in Spring Boot application models, controllers, and Thymeleaf views.

---

## 1. Common Jakarta/JSR-380 Validation Annotations

These annotations are placed on model fields to define constraints:

| Annotation | Description | Example |
| :--- | :--- | :--- |
| `@NotNull` | Element cannot be null (useful for Objects, Selects, dates, etc.) | `@NotNull(message = "Selection is required")` |
| `@NotEmpty` | Element cannot be null or empty (CharSequence, Collection, Map, Array) | `@NotEmpty(message = "List cannot be empty")` |
| `@NotBlank` | CharSequence cannot be null, and must have length > 0 after trimming | `@NotBlank(message = "Name is required")` |
| `@Size(min, max)` | Size/length must be within the specified limits | `@Size(min = 2, max = 50, message = "Must be 2-50 chars")` |
| `@Min(value)` | Must be a number greater than or equal to value | `@Min(value = 1, message = "Value must be at least 1")` |
| `@Max(value)` | Must be a number less than or equal to value | `@Max(value = 10, message = "Value cannot exceed 10")` |
| `@Positive` | Must be a strictly positive number (> 0) | `@Positive(message = "Must be positive")` |
| `@FutureOrPresent`| Date/time must be in the present or future | `@FutureOrPresent(message = "Date must not be in the past")` |
| `@Future` | Date/time must be strictly in the future | `@Future(message = "Date must be in the future")` |
| `@PastOrPresent` | Date/time must be in the past or present | `@PastOrPresent(message = "Date cannot be in the future")` |
| `@Pattern(regexp)`| Must match the specified regular expression | `@Pattern(regexp = "^[0-9]{5}$", message = "Must be a 5-digit ZIP code")` |

---

## 2. Spring Boot Controller Handling

To trigger validation in the controller, annotate the model attribute with `@Valid` (or `@Validated`) and include a `BindingResult` parameter directly following the validated object:

```java
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@PostMapping("/create-match")
public String createMatch(
    @Valid @ModelAttribute("match") Match match, 
    BindingResult result, 
    Model model
) {
    // 1. Check for validation errors
    if (result.hasErrors()) {
        // Re-populate supporting drop-down lists/data if necessary
        model.addAttribute("teams", teamService.getTeams());
        return "create-match"; // Return to the form page (do not redirect)
    }

    // 2. Process valid data
    matchService.addMatch(match);
    return "redirect:/matches";
}
```

### Manual Validation Errors in Controller
You can also manually add errors to the `BindingResult` context:
```java
// Rejects the field value with a field name, error code, and default message
result.rejectValue("awayTeam.id", "error.awayTeam", "Away Team cannot be the same as home team");
```

---

## 3. Thymeleaf HTML Template Integration

To display validation error messages dynamically:

### Step 1: Bind the Form Object
Use `th:object` on the `<form>` tag:
```html
<form th:action="@{/create-match}" th:object="${match}" method="POST">
```

### Step 2: Add Inputs and Class Conditional Styling
Use `th:field` to bind inputs, and `th:classappend` to apply CSS validation styles like Bootstrap's `.is-invalid`:
```html
<select th:field="*{homeTeam.id}" 
        th:classappend="${#fields.hasErrors('homeTeam.id') ? 'is-invalid' : ''}" 
        class="form-select">
    <option value="">Select Team</option>
</select>
```

### Step 3: Render Validation Message
Use `th:errors` to output the server-side error message. You can conditionally render the container using `th:if`:
```html
<div class="invalid-feedback" 
     th:if="${#fields.hasErrors('homeTeam.id')}" 
     th:errors="*{homeTeam.id}">
    Default fallback/design-time validation message.
</div>
```

> [!WARNING]
> **Common Typo Warning (from Live Lecture):**  
> Make sure to use **`th:errors`** (plural) and NOT `th:error` (singular). During the live lecture, using the singular `th:error` was a typo that caused the page to completely ignore the tag and fail to render the server-side error messages.

