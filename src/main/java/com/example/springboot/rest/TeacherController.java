package com.example.springboot.rest;

import com.example.springboot.entity.Teacher;
import com.example.springboot.exceptions.TeacherNotFoundException;
import com.example.springboot.service.TeacherServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * TeacherController - REST Controller Exposing CRUD Endpoints for Teachers
 *
 * This class is the entry point for all REST API requests related to Teacher entities.
 * It exposes 5 endpoints for full CRUD (Create, Read, Update, Delete) operations.
 *
 * REST API Design Best Practices (followed in this controller):
 * 1. Use plural nouns for resource names (/teachers, not /teacher)
 * 2. Use HTTP methods to indicate the action (GET, POST, PUT, DELETE)
 * 3. Don't include action verbs in URLs (use DELETE /teachers/1, not /deleteTeacher/1)
 * 4. Use proper HTTP status codes (200, 201, 404, 400, etc.)
 * 5. Return JSON responses for consistency
 *
 * Endpoint Summary:
 * | HTTP Method | Endpoint              | CRUD Action | Description              |
 * |-------------|----------------------|-------------|--------------------------|
 * | GET         | /api/teachers        | READ        | Get all teachers         |
 * | GET         | /api/teachers/{id}   | READ        | Get single teacher by ID |
 * | POST        | /api/teachers        | CREATE      | Add new teacher          |
 * | PUT         | /api/teachers        | UPDATE      | Update existing teacher  |
 * | DELETE      | /api/teachers/{id}   | DELETE      | Delete teacher by ID     |
 *
 * Annotations:
 * @RestController - Combines @Controller + @ResponseBody
 *   - Marks this class as a Spring MVC controller
 *   - All methods return data directly to HTTP response body (not view names)
 *   - Jackson automatically converts return values to JSON
 *
 * @RequestMapping("/api") - Base path prefix for all endpoints in this controller
 *   - All endpoints will start with /api
 *   - This is optional but recommended for organizing REST APIs
 *
 * Layered Architecture:
 * REST Client -> TeacherController -> TeacherService -> TeacherDAO -> Database
 *
 * JSON Data Binding:
 * - Jackson (included with Spring Boot) handles JSON <-> Java conversion
 * - When receiving JSON (POST/PUT): Jackson calls setter methods on Teacher
 * - When returning Java objects: Jackson calls getter methods to create JSON
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api")
public class TeacherController {

    // ===========================================
    // Dependencies
    // ===========================================

    /**
     * Service layer for business operations
     *
     * The controller delegates all business logic to the service layer.
     * This keeps the controller thin and focused on HTTP request/response handling.
     *
     * Using the interface type (TeacherServiceInterface) instead of concrete class
     * allows for loose coupling and easy swapping of implementations.
     */
    private final TeacherServiceInterface teacherService;

    // ===========================================
    // Constructor Injection
    // ===========================================

    /**
     * Constructor with dependency injection
     *
     * Spring automatically injects the TeacherService implementation.
     * Constructor injection is preferred over field injection because:
     * 1. Makes dependencies explicit and required
     * 2. Supports immutability (final fields)
     * 3. Easier to test with mocks
     * 4. Fails fast if dependency is missing
     *
     * @Autowired is optional on single constructors (Spring 4.3+)
     * but included for clarity.
     *
     * @param theTeacherService the service layer implementation
     */
    @Autowired
    public TeacherController(TeacherServiceInterface theTeacherService) {
        this.teacherService = theTeacherService;
    }

    // ===========================================
    // READ Operations - GET Endpoints
    // ===========================================

    /**
     * GET /api/teachers - Retrieve all teachers
     *
     * Returns a JSON array of all Teacher entities in the database.
     * If no teachers exist, returns an empty array [].
     *
     * Example Request:
     * GET http://localhost:8080/api/teachers
     *
     * Example Response (200 OK):
     * [
     *   {
     *     "id": 1,
     *     "firstName": "Maya",
     *     "lastName": "Holmes",
     *     "email": "maya.holmes@school.edu",
     *     "department": "Mathematics"
     *   },
     *   {
     *     "id": 2,
     *     "firstName": "Travis",
     *     "lastName": "Fisher",
     *     "email": "travis.fisher@school.edu",
     *     "department": "Science"
     *   }
     * ]
     *
     * Jackson automatically converts List<Teacher> to JSON array.
     *
     * @return List of all teachers (may be empty)
     */
    @GetMapping("/teachers")
    public List<Teacher> findAll() {
        return teacherService.findAll();
    }

    /**
     * GET /api/teachers/{teacherId} - Retrieve a single teacher by ID
     *
     * Uses path variable to capture the teacher ID from the URL.
     * If the teacher is not found, TeacherNotFoundException is thrown
     * and handled by the global exception handler (@ControllerAdvice).
     *
     * @PathVariable binds the {teacherId} from the URL to the method parameter.
     * The parameter name must match the path variable name in the URL.
     *
     * Example Request:
     * GET http://localhost:8080/api/teachers/1
     *
     * Example Success Response (200 OK):
     * {
     *   "id": 1,
     *   "firstName": "Maya",
     *   "lastName": "Holmes",
     *   "email": "maya.holmes@school.edu",
     *   "department": "Mathematics"
     * }
     *
     * Example Error Response (404 Not Found):
     * {
     *   "status": 404,
     *   "message": "Teacher ID not found - 999",
     *   "timestamp": 1699500000000
     * }
     *
     * @param teacherId the unique identifier of the teacher (from URL path)
     * @return the Teacher entity if found
     * @throws TeacherNotFoundException if no teacher exists with the given ID
     */
    @GetMapping("/teachers/{teacherId}")
    public Teacher getTeacher(@PathVariable int teacherId) {

        Teacher theTeacher = teacherService.findById(teacherId);

        // Check if teacher was found
        // Note: This check could also be done in the service layer
        if (theTeacher == null) {
            throw new TeacherNotFoundException("Teacher ID not found - " + teacherId);
        }

        return theTeacher;
    }

    // ===========================================
    // CREATE Operation - POST Endpoint
    // ===========================================

    /**
     * POST /api/teachers - Create a new teacher
     *
     * Creates a new Teacher entity in the database.
     * The client sends teacher data as JSON in the request body.
     *
     * @RequestBody tells Spring to read the request body and use Jackson
     * to convert the JSON data to a Teacher object by calling setter methods.
     *
     * Important: Set ID to 0 (or omit it) to ensure INSERT (not UPDATE).
     * The database will auto-generate the ID.
     *
     * Example Request:
     * POST http://localhost:8080/api/teachers
     * Content-Type: application/json
     *
     * {
     *   "firstName": "Maddie",
     *   "lastName": "Collins",
     *   "email": "maddie.collins@school.edu",
     *   "department": "English"
     * }
     *
     * Example Response (200 OK):
     * {
     *   "id": 3,
     *   "firstName": "Maddie",
     *   "lastName": "Collins",
     *   "email": "maddie.collins@school.edu",
     *   "department": "English"
     * }
     *
     * The response includes the auto-generated ID.
     *
     * @param theTeacher the Teacher data from request body (JSON -> Java object)
     * @return the saved Teacher entity with generated ID
     */
    @PostMapping("/teachers")
    public Teacher addTeacher(@RequestBody Teacher theTeacher) {

        // Force ID to 0 to ensure this is an INSERT (create), not UPDATE
        // If client accidentally sends an ID, we ignore it
        theTeacher.setId(0);

        // Save to database - returns the saved entity with generated ID
        Teacher dbTeacher = teacherService.save(theTeacher);

        return dbTeacher;
    }

    // ===========================================
    // UPDATE Operation - PUT Endpoint
    // ===========================================

    /**
     * PUT /api/teachers - Update an existing teacher
     *
     * Updates an existing Teacher entity in the database.
     * The client must provide the complete teacher object including the ID.
     *
     * Important: The ID field MUST be included and must reference an
     * existing teacher. If ID is 0, a new teacher will be created instead.
     *
     * Example Request:
     * PUT http://localhost:8080/api/teachers
     * Content-Type: application/json
     *
     * {
     *   "id": 1,
     *   "firstName": "Maya",
     *   "lastName": "Holmes-Updated",
     *   "email": "maya.holmes.new@school.edu",
     *   "department": "Advanced Mathematics"
     * }
     *
     * Example Response (200 OK):
     * {
     *   "id": 1,
     *   "firstName": "Maya",
     *   "lastName": "Holmes-Updated",
     *   "email": "maya.holmes.new@school.edu",
     *   "department": "Advanced Mathematics"
     * }
     *
     * @param theTeacher the complete Teacher data from request body (must include ID)
     * @return the updated Teacher entity
     */
    @PutMapping("/teachers")
    public Teacher updateTeacher(@RequestBody Teacher theTeacher) {

        // Save will perform UPDATE because theTeacher has an existing ID
        Teacher dbTeacher = teacherService.save(theTeacher);

        return dbTeacher;
    }

    // ===========================================
    // DELETE Operation - DELETE Endpoint
    // ===========================================

    /**
     * DELETE /api/teachers/{teacherId} - Delete a teacher by ID
     *
     * Removes the Teacher entity with the specified ID from the database.
     * If the teacher is not found, TeacherNotFoundException is thrown.
     *
     * Example Request:
     * DELETE http://localhost:8080/api/teachers/3
     *
     * Example Success Response (200 OK):
     * "Deleted teacher with ID: 3"
     *
     * Example Error Response (404 Not Found):
     * {
     *   "status": 404,
     *   "message": "Teacher ID not found - 999",
     *   "timestamp": 1699500000000
     * }
     *
     * Note: Some APIs return 204 No Content for successful deletes.
     * Here we return a confirmation message for user feedback.
     *
     * @param teacherId the unique identifier of the teacher to delete
     * @return confirmation message with the deleted teacher's ID
     * @throws TeacherNotFoundException if no teacher exists with the given ID
     */
    @DeleteMapping("/teachers/{teacherId}")
    public String deleteTeacher(@PathVariable int teacherId) {

        // First check if the teacher exists
        Teacher tempTeacher = teacherService.findById(teacherId);

        if (tempTeacher == null) {
            throw new TeacherNotFoundException("Teacher ID not found - " + teacherId);
        }

        // Delete the teacher
        teacherService.deleteById(teacherId);

        return "Deleted teacher with ID: " + teacherId;
    }
}
