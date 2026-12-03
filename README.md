# First Java CRUD – REST API

**Student ID:** 74025
**Partner:** Kamal Abbasli (Student ID: 73740)

A Spring Boot application that manages students with full CRUD operations.
It is available both as a web interface (Thymeleaf) and as a REST API (JSON).
Both use the same H2 in-memory database.

## Requirements

- JDK 17 or newer
- IntelliJ IDEA (or Maven)
- Internet connection for Maven to download dependencies

## How to run

### IntelliJ IDEA
1. Open the project folder (the folder that contains `pom.xml`).
2. Let IntelliJ import the Maven project.
3. Open `src/main/java/com/student/crud/JavaCrudStudentApplication.java` and click **Run**.
4. The application starts on `http://localhost:8080`.

### Maven (terminal)
```bash
./mvnw spring-boot:run
```

## Application info

`GET /api/info` returns the student ID, application name and version. No authentication is required.

```json
{
  "studentId": "74025",
  "applicationName": "First-Java-CRUD-REST",
  "version": "1.0.0"
}
```

## REST API endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/api/info` | Application information | 200 | – |
| GET | `/api/students` | Return all students | 200 | – |
| GET | `/api/students?name=John` | Filter students by name (case-insensitive, partial match) | 200 | – |
| GET | `/api/students/{id}` | Return one student by ID | 200 | 404 |
| POST | `/api/students` | Create a new student | 201 | 400 |
| PUT | `/api/students/{id}` | Update an existing student | 200 | 400, 404 |
| DELETE | `/api/students/{id}` | Delete a student | 204 | 404 |
| GET | `/api/students/statistics` | Total number of students and the contributor's student ID (implemented by the partner via Pull Request) | 200 | – |

### Student JSON format

```json
{
  "id": 1,
  "name": "Alex Johnson",
  "email": "alex.johnson@example.com",
  "course": "Computer Science"
}
```

Validation rules: `name` and `email` are required, `email` must be a valid address, `name` is at most 80 characters, `email` at most 120 characters, `course` at most 80 characters.

### Statistics response

```json
{
  "totalCustomers": 3,
  "contributorStudentId": "73740"
}
```

## Example requests

Ready-to-run requests are also in `http/students.http`.

### curl

```bash
# Get all students
curl http://localhost:8080/api/students

# Filter by name
curl "http://localhost:8080/api/students?name=emily"

# Get one student
curl http://localhost:8080/api/students/1

# Create a student (returns 201 Created)
curl -i -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Ali Veli","email":"ali@example.com","course":"Artificial Intelligence"}'

# Update a student (returns 200 OK)
curl -X PUT http://localhost:8080/api/students/4 \
  -H "Content-Type: application/json" \
  -d '{"name":"Ali Veli Updated","email":"ali.updated@example.com","course":"Machine Learning"}'

# Delete a student (returns 204 No Content)
curl -i -X DELETE http://localhost:8080/api/students/4

# Statistics
curl http://localhost:8080/api/students/statistics

# Error example: student does not exist (returns 404 Not Found)
curl -i http://localhost:8080/api/students/999

# Error example: invalid data (returns 400 Bad Request)
curl -i -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"","email":"invalid"}'
```

### PowerShell

```powershell
Invoke-RestMethod "http://localhost:8080/api/students?name=emily"
Invoke-WebRequest "http://localhost:8080/api/students/statistics" -UseBasicParsing | Select-Object StatusCode, Content
```

## Screenshots

All screenshots are stored in the `doc/` folder.

| Screenshot | Description |
|---|---|
| `doc/09-get-all.png` | Application running, GET all students |
| `doc/10-get-one.png` | GET one student (200) |
| `doc/11-post-201.png` | POST create (201 Created) |
| `doc/12-put-200.png` | PUT update (200 OK) |
| `doc/13-delete-204.png` | DELETE (204 No Content) |
| `doc/14-filter.png` | Filtering students by name |
| `doc/15-error-404.png` | Error response: 404 Not Found |
| `doc/16-error-400.png` | Error response: 400 Bad Request |
| `doc/17-info.jpg` | GET /api/info |
| `doc/18-statistics.png` | GET statistics endpoint |
| `doc/19-browser-get-all.jpg` | GET all students in the browser |
| `doc/20-merged-pr.jpg` | Merged Pull Request in this repository |

## Pull Requests

- **Partner's PR, merged into this repository (statistics endpoint):** https://github.com/vistula-team-project-74025/First-Java-CRUD-REST/pull/1
- **This student's PR, merged into the partner's repository (statistics endpoint):** https://github.com/Kamal-Abbasli-73740/First-Java-CRUD-REST/pull/REPLACE_WITH_PR_NUMBER

## Web interface (from the previous assignment)

The Thymeleaf interface is still available at `http://localhost:8080/students`.

| Operation | URL | Method |
|---|---|---|
| List students | `/students` | GET |
| Add form | `/students/new` | GET |
| Save student | `/students` | POST |
| Student details | `/students/{id}` | GET |
| Edit form | `/students/{id}/edit` | GET |
| Update student | `/students/{id}` | POST |
| Delete student | `/students/{id}/delete` | POST |

## Database console

While the application runs, open `http://localhost:8080/h2-console` with:

- JDBC URL: `jdbc:h2:mem:studentdb`
- User Name: `sa`
- Password: *(leave blank)*

The data is stored in memory and resets when the application stops.

## Project structure

```text
First-Java-CRUD-REST/
├── pom.xml
├── README.md
├── doc/                        screenshots
├── http/students.http          example requests
└── src/
    ├── main/
    │   ├── java/com/student/crud/
    │   │   ├── JavaCrudStudentApplication.java
    │   │   ├── config/DataInitializer.java
    │   │   ├── controller/
    │   │   │   ├── AppInfoController.java
    │   │   │   ├── StudentApiController.java
    │   │   │   ├── StudentController.java
    │   │   │   └── StudentNotFoundException.java
    │   │   ├── model/Student.java
    │   │   └── repository/StudentRepository.java
    │   └── resources/
    │       ├── application.properties
    │       ├── static/css/style.css
    │       └── templates/
    └── test/
```
