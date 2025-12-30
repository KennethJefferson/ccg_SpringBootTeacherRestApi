# Spring Boot Teacher REST API

A comprehensive REST API for managing Teacher entities, demonstrating Spring Boot best practices with multiple data access patterns.

## Features

- Full CRUD operations for Teacher entities
- RESTful API design with proper HTTP methods
- Multiple data access implementations (DAO pattern vs Spring Data JPA)
- Global exception handling with custom error responses
- Spring Data REST integration for auto-exposed endpoints
- Pagination and sorting support
- MySQL database with Hibernate ORM

## Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Postman (for API testing)

### Database Setup

1. Start MySQL server
2. Run the database setup script:

```sql
-- Option 1: Execute in MySQL Workbench
SOURCE path/to/src/main/resources/teacher.sql;

-- Option 2: Command line
mysql -u root -p < src/main/resources/teacher.sql
```

3. Update database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/teacher_directory
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Running the Application

```bash
# Clone the repository (if applicable)
git clone <repository-url>
cd Project_SpringBootTeacherRestApi

# Build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

The application will start at `http://localhost:8080`

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

#### Get All Teachers
```http
GET /api/teachers
```
**Response:**
```json
[
  {
    "id": 1,
    "firstName": "Maya",
    "lastName": "Holmes",
    "email": "maya.holmes@school.edu",
    "department": "Mathematics"
  },
  {
    "id": 2,
    "firstName": "Travis",
    "lastName": "Fisher",
    "email": "travis.fisher@school.edu",
    "department": "Science"
  }
]
```

#### Get Teacher by ID
```http
GET /api/teachers/{id}
```
**Response (200 OK):**
```json
{
  "id": 1,
  "firstName": "Maya",
  "lastName": "Holmes",
  "email": "maya.holmes@school.edu",
  "department": "Mathematics"
}
```
**Response (404 Not Found):**
```json
{
  "status": 404,
  "message": "Teacher ID not found - 999",
  "timestamp": 1699500000000
}
```

#### Create Teacher
```http
POST /api/teachers
Content-Type: application/json
```
**Request Body:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@school.edu",
  "department": "History"
}
```
**Response (200 OK):**
```json
{
  "id": 6,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@school.edu",
  "department": "History"
}
```

#### Update Teacher
```http
PUT /api/teachers
Content-Type: application/json
```
**Request Body:**
```json
{
  "id": 1,
  "firstName": "Maya",
  "lastName": "Holmes-Updated",
  "email": "maya.new@school.edu",
  "department": "Advanced Mathematics"
}
```

#### Delete Teacher
```http
DELETE /api/teachers/{id}
```
**Response (200 OK):**
```
Deleted teacher with ID: 1
```

### Pagination & Sorting (Spring Data REST)

```http
# Get first page (20 items by default)
GET /api/teachers?page=0

# Get 10 items per page
GET /api/teachers?size=10

# Sort by last name ascending
GET /api/teachers?sort=lastName

# Sort by first name descending
GET /api/teachers?sort=firstName,desc

# Combined
GET /api/teachers?page=0&size=5&sort=lastName,asc
```

## Project Structure

```
src/main/java/com/example/springboot/
├── RestApiApplication.java        # Application entry point
├── entity/
│   └── Teacher.java               # JPA Entity
├── rest/
│   └── TeacherController.java     # REST Controller
├── service/
│   ├── TeacherServiceInterface.java
│   ├── TeacherServiceDao.java     # DAO-based implementation
│   └── TeacherServiceJpaImpl.java # JPA Repository implementation
├── dao/
│   ├── TeacherDAOInterface.java
│   └── TeacherDAO.java            # EntityManager-based DAO
├── repository/
│   └── TeacherRepository.java     # Spring Data JPA Repository
└── exceptions/
    ├── TeacherException.java
    ├── TeacherNotFoundException.java
    └── TeacherRestExceptions.java
```

## Architecture

The application follows a layered architecture:

1. **Controller Layer** - Handles HTTP requests and responses
2. **Service Layer** - Contains business logic and transaction management
3. **Data Access Layer** - Provides database operations (DAO or Repository)
4. **Entity Layer** - JPA entities mapped to database tables

## Data Access Implementations

### 1. DAO Pattern (Traditional JPA)
Uses `EntityManager` directly for full control over database operations.

### 2. Spring Data JPA Repository
Extends `JpaRepository` for automatic CRUD method generation.

### 3. Spring Data REST
Automatically exposes JPA repositories as RESTful endpoints with HATEOAS support.

## Configuration

Key configuration options in `application.properties`:

| Property | Description | Default |
|----------|-------------|---------|
| `server.port` | Server port | 8080 |
| `spring.data.rest.base-path` | REST API base path | /api |
| `spring.data.rest.default-page-size` | Default pagination size | 20 |
| `spring.jpa.show-sql` | Show SQL queries | true |
| `spring.jpa.hibernate.ddl-auto` | DDL mode | none |

## Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Spring Boot | 3.2.0 | Application framework |
| Spring Web MVC | 6.x | REST API support |
| Spring Data JPA | 3.x | JPA abstraction |
| Spring Data REST | 4.x | Auto REST endpoints |
| Hibernate | 6.x | ORM implementation |
| MySQL Connector | 8.x | Database driver |
| Jackson | 2.x | JSON processing |
| Maven | 3.x | Build tool |

## Testing

### Using Postman

Import the collection or manually create requests for each endpoint. Examples are provided in the API Documentation section above.

### Using cURL

```bash
# Get all teachers
curl -X GET http://localhost:8080/api/teachers

# Get single teacher
curl -X GET http://localhost:8080/api/teachers/1

# Create teacher
curl -X POST http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","email":"john@example.com","department":"Math"}'

# Update teacher
curl -X PUT http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -d '{"id":1,"firstName":"Jane","lastName":"Doe","email":"jane@example.com","department":"Science"}'

# Delete teacher
curl -X DELETE http://localhost:8080/api/teachers/1
```

## Error Handling

The application uses global exception handling with `@ControllerAdvice`:

| Exception | HTTP Status | Description |
|-----------|-------------|-------------|
| `TeacherNotFoundException` | 404 | Teacher not found by ID |
| Generic `Exception` | 400 | Bad request (invalid input) |

## License

This project is created for educational purposes as part of the "All in One! Java + Spring Boot, Spring and Hibernate" course.

## Author

Course Project - Spring Boot Teacher REST API
