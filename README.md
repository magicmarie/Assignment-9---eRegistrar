# eRegistrar

A Spring Boot web application implementing an online Student Registration
system for a university (CS425 assignment).

## Tech stack

- Spring Web MVC
- Thymeleaf (server-rendered UI, Bootstrap 4 styling)
- Spring Data JPA
- H2 (file-based relational database, `./data/eregistrar.mv.db`)
- Bean Validation (Jakarta `@Valid`)

## Use cases implemented

1. **Home page** — `/eregistrar/home` with a navigation bar linking to the
   other screens.
2. **List students** — `/eregistrar/students` shows all registered students
   in a table.
3. **Register a new student** — `/eregistrar/students/new`, an HTML form
   that posts to `/eregistrar/students`.
4. **Edit a student** — `/eregistrar/students/{id}/edit` loads the existing
   record into the same form, posts back to `/eregistrar/students/{id}`.
5. **Delete a student** — a Delete button on the list page posts to
   `/eregistrar/students/{id}/delete`.
6. **Search students** (extra credit) — the search box on the list page
   filters by student number, first, middle, or last name
   (`/eregistrar/students?keyword=...`).

## Student data model

| Field           | Type      | Required | Notes                                |
|-----------------|-----------|----------|---------------------------------------|
| studentId       | Long      | —        | primary key, auto-generated           |
| studentNumber   | String    | yes      | format `000-61-0001`, unique          |
| firstName       | String    | yes      |                                        |
| middleName      | String    | no       |                                        |
| lastName        | String    | yes      |                                        |
| cgpa            | Double    | no       | 0.0–4.0                               |
| enrollmentDate  | LocalDate | yes      |                                        |
| isInternational | String    | yes      | `"Yes"` or `"No"`, radio buttons      |

## Running the app

```bash
./mvnw spring-boot:run
```

The app starts on **http://localhost:8081** (port 8080 is commonly taken by
other local services, so it's set to 8081 in `application.properties` —
change `server.port` if you'd like a different port). On first run it seeds
four sample students. Data persists across restarts in `./data/`.

- Home: http://localhost:8081/eregistrar/home
- Student list / search: http://localhost:8081/eregistrar/students
- Register a student: http://localhost:8081/eregistrar/students/new
- H2 console (dev only): http://localhost:8081/eregistrar/h2-console
  (JDBC URL `jdbc:h2:file:./data/eregistrar`, user `sa`, no password)

## Screenshots

See the [screenshots](screenshots) folder for captures of the home page,
student list, register form, edit form, search results, and form
validation.
