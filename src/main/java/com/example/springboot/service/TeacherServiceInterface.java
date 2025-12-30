package com.example.springboot.service;

import com.example.springboot.entity.Teacher;

import java.util.List;

/**
 * TeacherServiceInterface - Service Layer Interface for Business Operations
 *
 * This interface defines the business operations available for Teacher entities.
 * It follows the Service Layer pattern, acting as a facade between the REST
 * controller and the data access layer (DAO/Repository).
 *
 * Service Layer Pattern:
 * The service layer provides a clear API for the business operations and serves
 * several important purposes:
 * 1. Business Logic - Contains business rules and validations
 * 2. Transaction Management - Methods can be annotated with @Transactional
 * 3. Abstraction - Controllers don't need to know about DAO implementation details
 * 4. Flexibility - Easy to swap DAO implementations (JPA EntityManager vs Spring Data JPA)
 *
 * Layered Architecture Flow:
 * REST Client -> Controller -> Service -> DAO/Repository -> Database
 *
 * Interface Benefits:
 * 1. Loose coupling between layers
 * 2. Easy to swap implementations (DAO vs Repository)
 * 3. Supports dependency injection
 * 4. Facilitates unit testing with mocks
 * 5. Follows "program to an interface" principle
 *
 * CRUD Operations:
 * - CREATE: save(Teacher teacher)
 * - READ:   findAll(), findById(int id)
 * - UPDATE: save(Teacher teacher)
 * - DELETE: deleteById(int id)
 *
 * Note: The same save() method handles both CREATE and UPDATE:
 * - If teacher.id == 0: INSERT (CREATE)
 * - If teacher.id > 0: UPDATE
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 * @see com.example.springboot.service.TeacherService
 */
public interface TeacherServiceInterface {

    // ===========================================
    // READ Operations
    // ===========================================

    /**
     * Retrieve all teachers from the database
     *
     * This method returns a list of all Teacher entities stored in the database.
     * If no teachers exist, it returns an empty list (not null).
     *
     * HTTP Mapping: GET /api/teachers
     *
     * @return List of all Teacher entities, or empty list if none exist
     */
    List<Teacher> findAll();

    /**
     * Find a specific teacher by their ID
     *
     * Retrieves a single Teacher entity by its primary key (ID).
     * If the teacher is not found, the implementation should throw
     * TeacherNotFoundException.
     *
     * HTTP Mapping: GET /api/teachers/{teacherId}
     *
     * @param theId the unique identifier of the teacher
     * @return the Teacher entity if found
     * @throws com.example.springboot.exceptions.TeacherNotFoundException
     *         if no teacher exists with the given ID
     */
    Teacher findById(int theId);

    // ===========================================
    // CREATE / UPDATE Operations
    // ===========================================

    /**
     * Save a teacher (create new or update existing)
     *
     * This method handles both INSERT and UPDATE operations:
     * - If teacher.id == 0 (or not set): Creates a new teacher (INSERT)
     * - If teacher.id > 0: Updates an existing teacher (UPDATE)
     *
     * For CREATE (POST), the client typically sets id=0 or omits the id field
     * in the JSON request body. The database will auto-generate the ID.
     *
     * For UPDATE (PUT), the client provides the existing teacher's ID along
     * with the updated field values.
     *
     * HTTP Mapping:
     * - POST /api/teachers (CREATE)
     * - PUT /api/teachers (UPDATE)
     *
     * @param theTeacher the Teacher entity to save
     * @return the saved Teacher entity (with generated ID for new teachers)
     */
    Teacher save(Teacher theTeacher);

    // ===========================================
    // DELETE Operations
    // ===========================================

    /**
     * Delete a teacher by their ID
     *
     * Removes the Teacher entity with the specified ID from the database.
     * If no teacher exists with the given ID, the implementation should
     * throw TeacherNotFoundException.
     *
     * HTTP Mapping: DELETE /api/teachers/{teacherId}
     *
     * @param theId the unique identifier of the teacher to delete
     * @throws com.example.springboot.exceptions.TeacherNotFoundException
     *         if no teacher exists with the given ID
     */
    void deleteById(int theId);
}
