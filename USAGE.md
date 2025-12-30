# Usage Guide - Spring Boot Teacher REST API

This guide provides detailed instructions for setting up, running, and using the Spring Boot Teacher REST API.

## Table of Contents

1. [Prerequisites](#prerequisites)
2. [Installation](#installation)
3. [Database Setup](#database-setup)
4. [Running the Application](#running-the-application)
5. [API Usage Examples](#api-usage-examples)
6. [Switching Data Access Implementations](#switching-data-access-implementations)
7. [Spring Data REST Features](#spring-data-rest-features)
8. [Configuration Options](#configuration-options)
9. [Troubleshooting](#troubleshooting)

---

## Prerequisites

Before starting, ensure you have the following installed:

| Software | Minimum Version | Download Link |
|----------|-----------------|---------------|
| Java JDK | 17 | https://adoptium.net/ |
| Maven | 3.6 | https://maven.apache.org/ |
| MySQL | 8.0 | https://dev.mysql.com/downloads/ |
| Postman | Latest | https://www.postman.com/downloads/ |

### Verify Installation

```bash
# Check Java version
java -version
# Expected: openjdk version "17.x.x" or higher

# Check Maven version
mvn -version
# Expected: Apache Maven 3.6.x or higher

# Check MySQL
mysql --version
# Expected: mysql Ver 8.x.x
```

---

## Installation

### 1. Clone or Download the Project

```bash
# Navigate to your workspace
cd /path/to/workspace

# If using git
git clone <repository-url>
cd Project_SpringBootTeacherRestApi
```

### 2. Install Dependencies

```bash
# Download all Maven dependencies
mvn dependency:resolve

# Verify build
mvn clean compile
```

---

## Database Setup

### Step 1: Start MySQL Server

**Windows:**
```bash
# Using MySQL Installer
net start MySQL80
```

**macOS:**
```bash
brew services start mysql
```

**Linux:**
```bash
sudo systemctl start mysql
```

### Step 2: Create Database and Tables

**Option A: Using MySQL Workbench**
1. Open MySQL Workbench
2. Connect to your local MySQL instance
3. Open `src/main/resources/teacher.sql`
4. Execute the entire script (Ctrl+Shift+Enter)

**Option B: Using Command Line**
```bash
# Login to MySQL
mysql -u root -p

# Execute the script
mysql> source /path/to/src/main/resources/teacher.sql;

# Verify
mysql> USE teacher_directory;
mysql> SELECT * FROM teacher;
```

### Step 3: Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
# Update these values to match your MySQL setup
spring.datasource.url=jdbc:mysql://localhost:3306/teacher_directory?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_password_here
```

---

## Running the Application

### Development Mode

```bash
# Run with Maven
mvn spring-boot:run

# Run with hot reload (DevTools enabled)
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dspring.devtools.restart.enabled=true"
```

### Production Mode

```bash
# Build JAR file
mvn clean package -DskipTests

# Run the JAR
java -jar target/springboot-teacher-rest-api-1.0.0.jar
```

### Verify Application Started

Look for this output in the console:
```
===========================================
Teacher REST API Application Started!
Access the API at: http://localhost:8080/api/teachers
===========================================
```

---

## API Usage Examples

### Using Postman

#### 1. GET All Teachers

- **Method:** GET
- **URL:** `http://localhost:8080/api/teachers`
- **Headers:** None required
- **Body:** None

**Expected Response (200 OK):**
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

#### 2. GET Single Teacher

- **Method:** GET
- **URL:** `http://localhost:8080/api/teachers/1`

**Expected Response (200 OK):**
```json
{
  "id": 1,
  "firstName": "Maya",
  "lastName": "Holmes",
  "email": "maya.holmes@school.edu",
  "department": "Mathematics"
}
```

**Error Response (404 Not Found):**
```json
{
  "status": 404,
  "message": "Teacher ID not found - 999",
  "timestamp": 1699500000000
}
```

#### 3. POST Create New Teacher

- **Method:** POST
- **URL:** `http://localhost:8080/api/teachers`
- **Headers:**
  - `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@school.edu",
  "department": "History"
}
```

**Note:** Do NOT include `id` in the request body. The database auto-generates it.

**Expected Response (200 OK):**
```json
{
  "id": 6,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@school.edu",
  "department": "History"
}
```

#### 4. PUT Update Teacher

- **Method:** PUT
- **URL:** `http://localhost:8080/api/teachers`
- **Headers:**
  - `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
  "id": 3,
  "firstName": "Richard",
  "lastName": "Dean",
  "email": "richard.dean@school.edu",
  "department": "Physics"
}
```

**Note:** You MUST include the `id` field to identify which teacher to update.

#### 5. DELETE Teacher

- **Method:** DELETE
- **URL:** `http://localhost:8080/api/teachers/4`
- **Headers:** None required
- **Body:** None

**Expected Response (200 OK):**
```
Deleted teacher with ID: 4
```

### Using cURL

```bash
# GET all teachers
curl -X GET http://localhost:8080/api/teachers

# GET single teacher
curl -X GET http://localhost:8080/api/teachers/1

# POST create teacher
curl -X POST http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","email":"john.doe@school.edu","department":"Art"}'

# PUT update teacher
curl -X PUT http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -d '{"id":1,"firstName":"Maya","lastName":"Holmes-Updated","email":"maya.new@school.edu","department":"Advanced Math"}'

# DELETE teacher
curl -X DELETE http://localhost:8080/api/teachers/3
```

---

## Switching Data Access Implementations

The project includes two service implementations:

### 1. Spring Data JPA (Default)
- File: `TeacherServiceJpaImpl.java`
- Uses: `TeacherRepository` (extends `JpaRepository`)
- Annotation: `@Primary` (makes this the default)

### 2. Traditional DAO Pattern
- File: `TeacherServiceDao.java`
- Uses: `TeacherDAO` with `EntityManager`

### How to Switch

**Option A: Move @Primary Annotation**

```java
// In TeacherServiceJpaImpl.java - REMOVE @Primary
@Service
// @Primary  <-- Remove this
public class TeacherServiceJpaImpl implements TeacherServiceInterface {...}

// In TeacherServiceDao.java - ADD @Primary
@Service
@Primary  // <-- Add this
public class TeacherServiceDao implements TeacherServiceInterface {...}
```

**Option B: Use @Qualifier**

```java
// In TeacherController.java
@Autowired
public TeacherController(@Qualifier("teacherServiceDao") TeacherServiceInterface service) {
    this.teacherService = service;
}
```

---

## Spring Data REST Features

Spring Data REST automatically exposes the `TeacherRepository` as REST endpoints with additional features:

### Pagination

```http
# Page 0 with 10 items
GET /api/teachers?page=0&size=10

# Page 2 with 5 items
GET /api/teachers?page=2&size=5
```

### Sorting

```http
# Sort by lastName ascending (default)
GET /api/teachers?sort=lastName

# Sort by firstName descending
GET /api/teachers?sort=firstName,desc

# Multiple sort fields
GET /api/teachers?sort=lastName,asc&sort=firstName,desc
```

### HATEOAS Links

Spring Data REST responses include navigation links:

```json
{
  "_embedded": {
    "teachers": [...]
  },
  "_links": {
    "self": {"href": "http://localhost:8080/api/teachers"},
    "profile": {"href": "http://localhost:8080/api/profile/teachers"}
  },
  "page": {
    "size": 20,
    "totalElements": 5,
    "totalPages": 1,
    "number": 0
  }
}
```

### Customizing Resource Path

In `TeacherRepository.java`:

```java
// Change endpoint from /teachers to /instructors
@RepositoryRestResource(path = "instructors")
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {}
```

---

## Configuration Options

### application.properties Reference

```properties
# ===========================================
# Server Configuration
# ===========================================
server.port=8080
# server.servlet.context-path=/teacher-api

# ===========================================
# Database Configuration
# ===========================================
spring.datasource.url=jdbc:mysql://localhost:3306/teacher_directory?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# ===========================================
# JPA / Hibernate Configuration
# ===========================================
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
# Options: none, validate, update, create, create-drop
spring.jpa.hibernate.ddl-auto=none

# ===========================================
# Spring Data REST Configuration
# ===========================================
spring.data.rest.base-path=/api
spring.data.rest.default-page-size=20
spring.data.rest.max-page-size=100

# ===========================================
# Logging Configuration
# ===========================================
logging.level.com.example.springboot=DEBUG
logging.level.org.springframework=INFO
logging.level.org.hibernate.SQL=DEBUG
```

---

## Troubleshooting

### Common Issues

#### 1. Database Connection Failed

**Error:**
```
Communications link failure
```

**Solutions:**
- Verify MySQL is running: `mysql -u root -p`
- Check port 3306 is not blocked
- Verify credentials in `application.properties`

#### 2. Table Not Found

**Error:**
```
Table 'teacher_directory.teacher' doesn't exist
```

**Solution:**
Run the SQL setup script:
```bash
mysql -u root -p < src/main/resources/teacher.sql
```

#### 3. Port Already in Use

**Error:**
```
Port 8080 already in use
```

**Solutions:**
```bash
# Kill the process using port 8080
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# macOS/Linux
lsof -i :8080
kill -9 <PID>

# Or change the port in application.properties
server.port=8081
```

#### 4. 404 Not Found for API

**Possible Causes:**
- Base path mismatch
- Application not started

**Check:**
- URL should be `http://localhost:8080/api/teachers` (not `/teachers`)
- Verify `spring.data.rest.base-path=/api` in properties

#### 5. JSON Parse Error on POST/PUT

**Error:**
```
JSON parse error: Unrecognized field
```

**Solution:**
Verify JSON field names match entity properties:
- `firstName` (not `first_name`)
- `lastName` (not `last_name`)

---

## Support

For issues or questions:
1. Check the troubleshooting section above
2. Review the application logs
3. Verify database connectivity
4. Ensure all prerequisites are installed correctly
