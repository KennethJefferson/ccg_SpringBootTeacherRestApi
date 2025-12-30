# CLAUDE.md - Spring Boot Teacher REST API

## Project Overview

This is a Spring Boot REST API project demonstrating CRUD operations for Teacher entities using a layered architecture pattern. The project showcases multiple implementation approaches for data access including standard JPA DAO pattern and Spring Data JPA Repository.

## Tech Stack

- **Java 17** - Programming language
- **Spring Boot 3.2.0** - Application framework with embedded Tomcat
- **Spring MVC** - Web layer for REST endpoints
- **Spring Data JPA** - JPA abstraction layer
- **Spring Data REST** - Auto-expose repositories as REST endpoints
- **Hibernate** - JPA implementation / ORM framework
- **MySQL 8** - Relational database
- **Maven** - Build tool and dependency management
- **Jackson** - JSON data binding
- **Postman** - API testing tool (recommended)

## Architecture Pattern

```
┌─────────────────┐
│   REST Client   │  (Postman, Browser, or other HTTP client)
└────────┬────────┘
         │ HTTP Requests (JSON)
         ▼
┌─────────────────┐
│ TeacherController│  @RestController - handles HTTP requests
│   (REST Layer)   │  Endpoints: GET, POST, PUT, DELETE /api/teachers
└────────┬────────┘
         │ Method calls
         ▼
┌─────────────────┐
│ TeacherService   │  @Service - business logic & transactions
│ (Service Layer)  │  Two implementations: DAO-based or JPA Repository
└────────┬────────┘
         │
    ┌────┴────┐
    │         │
    ▼         ▼
┌────────┐  ┌──────────────┐
│DAO     │  │ Repository   │  Data access layer (choose one)
│Pattern │  │ (Spring JPA) │
└───┬────┘  └──────┬───────┘
    │              │
    ▼              ▼
┌─────────────────────────────┐
│          MySQL              │  Persistence layer
│   (teacher_directory DB)    │
└─────────────────────────────┘
```

## Project Structure

```
src/main/java/com/example/springboot/
├── RestApiApplication.java           # Main Spring Boot entry point
├── entity/
│   └── Teacher.java                  # JPA Entity mapped to 'teacher' table
├── rest/
│   └── TeacherController.java        # REST Controller with CRUD endpoints
├── service/
│   ├── TeacherServiceInterface.java  # Service layer interface
│   ├── TeacherServiceDao.java        # Implementation using DAO pattern
│   └── TeacherServiceJpaImpl.java    # Implementation using JPA Repository (@Primary)
├── dao/
│   ├── TeacherDAOInterface.java      # DAO interface
│   └── TeacherDAO.java               # DAO implementation with EntityManager
├── repository/
│   └── TeacherRepository.java        # Spring Data JPA Repository
└── exceptions/
    ├── TeacherException.java         # Error response DTO
    ├── TeacherNotFoundException.java # Custom 404 exception
    └── TeacherRestExceptions.java    # Global exception handler (@ControllerAdvice)

src/main/resources/
├── application.properties            # Spring Boot configuration
└── teacher.sql                       # Database setup script
```

## API Endpoints

| HTTP Method | Endpoint                | Description              | Request Body |
|-------------|------------------------|--------------------------|--------------|
| GET         | `/api/teachers`        | Get all teachers         | None         |
| GET         | `/api/teachers/{id}`   | Get teacher by ID        | None         |
| POST        | `/api/teachers`        | Create new teacher       | Teacher JSON |
| PUT         | `/api/teachers`        | Update existing teacher  | Teacher JSON |
| DELETE      | `/api/teachers/{id}`   | Delete teacher by ID     | None         |

### Spring Data REST Endpoints (Auto-generated)

When using Spring Data REST, endpoints are automatically exposed with pagination/sorting:

| Endpoint                                  | Description                    |
|------------------------------------------|--------------------------------|
| `/api/teachers?page=0`                   | Get page 0 of teachers         |
| `/api/teachers?size=10`                  | Get 10 teachers per page       |
| `/api/teachers?sort=lastName`            | Sort by last name (ascending)  |
| `/api/teachers?sort=firstName,desc`      | Sort by first name descending  |

## Build Commands

```bash
# Clean and build
mvn clean package

# Run the application
mvn spring-boot:run

# Run with specific profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Skip tests during build
mvn clean package -DskipTests
```

## Database Setup

1. Start MySQL server
2. Execute `src/main/resources/teacher.sql` in MySQL Workbench
3. Configure credentials in `application.properties`

```sql
-- Quick setup
CREATE DATABASE IF NOT EXISTS teacher_directory;
USE teacher_directory;
SOURCE /path/to/teacher.sql;
```

## Key Configuration (application.properties)

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/teacher_directory
spring.datasource.username=root
spring.datasource.password=root

# Spring Data REST
spring.data.rest.base-path=/api
spring.data.rest.default-page-size=20

# JPA/Hibernate
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=none
```

## Implementation Approaches

### 1. Standard JPA DAO Pattern
- Uses `EntityManager` directly
- Full control over queries
- Requires manual transaction management (@Transactional)
- Files: `TeacherDAOInterface.java`, `TeacherDAO.java`, `TeacherServiceDao.java`

### 2. Spring Data JPA Repository
- Extends `JpaRepository<Teacher, Integer>`
- CRUD methods provided automatically
- Transaction management handled by Spring
- Files: `TeacherRepository.java`, `TeacherServiceJpaImpl.java` (@Primary)

### 3. Spring Data REST (Optional)
- Automatically exposes repository as REST endpoints
- No controller or service code needed
- Adds pagination, sorting, HATEOAS links
- Configuration: Add `spring-boot-starter-data-rest` dependency

## Switching Implementations

The `TeacherServiceJpaImpl` is marked as `@Primary`, making it the default implementation. To switch:

```java
// Option 1: Use @Qualifier in controller
@Autowired
public TeacherController(@Qualifier("teacherServiceDao") TeacherServiceInterface service) {...}

// Option 2: Move @Primary annotation to TeacherServiceDao
@Service
@Primary  // Move from TeacherServiceJpaImpl
public class TeacherServiceDao implements TeacherServiceInterface {...}
```

## Exception Handling

Global exception handling via `@ControllerAdvice`:

- **TeacherNotFoundException** -> 404 Not Found
- **Generic Exception** -> 400 Bad Request

Error Response Format:
```json
{
  "status": 404,
  "message": "Teacher ID not found - 999",
  "timestamp": 1699500000000
}
```

## Testing with Postman

### GET All Teachers
```
GET http://localhost:8080/api/teachers
```

### GET Single Teacher
```
GET http://localhost:8080/api/teachers/1
```

### POST Create Teacher
```
POST http://localhost:8080/api/teachers
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@school.edu",
  "department": "Mathematics"
}
```

### PUT Update Teacher
```
PUT http://localhost:8080/api/teachers
Content-Type: application/json

{
  "id": 1,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@school.edu",
  "department": "Physics"
}
```

### DELETE Teacher
```
DELETE http://localhost:8080/api/teachers/1
```

## Development Notes

- Hot reload enabled via `spring-boot-devtools`
- SQL logging enabled for debugging (`spring.jpa.show-sql=true`)
- Server runs on port 8080 by default
- Base API path: `/api`

## Key Spring Annotations Used

| Annotation | Purpose |
|-----------|---------|
| `@SpringBootApplication` | Main application entry point |
| `@RestController` | REST controller returning JSON |
| `@RequestMapping` | Base URL mapping |
| `@GetMapping`, `@PostMapping`, etc. | HTTP method mappings |
| `@PathVariable` | Extract path parameters |
| `@RequestBody` | Bind JSON body to Java object |
| `@Service` | Service layer bean |
| `@Repository` | DAO/Repository bean |
| `@Transactional` | Transaction demarcation |
| `@Entity` | JPA entity mapping |
| `@ControllerAdvice` | Global exception handling |
| `@ExceptionHandler` | Handle specific exceptions |
