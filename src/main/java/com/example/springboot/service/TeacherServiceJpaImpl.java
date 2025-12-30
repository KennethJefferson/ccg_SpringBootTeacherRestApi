package com.example.springboot.service;

import com.example.springboot.entity.Teacher;
import com.example.springboot.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * TeacherServiceJpaImpl - Service Implementation using Spring Data JPA Repository
 *
 * This implementation uses Spring Data JPA (TeacherRepository) instead of the
 * traditional DAO pattern. Spring Data JPA provides all CRUD methods for free
 * by extending JpaRepository.
 *
 * Advantages of using Spring Data JPA over DAO pattern:
 * 1. No need to write DAO implementation classes
 * 2. CRUD operations are provided automatically
 * 3. Transaction management is handled by Spring Data JPA
 * 4. Reduces 70%+ of boilerplate code
 * 5. Supports custom query methods via method naming conventions
 *
 * Spring Data JPA automatically handles @Transactional for:
 * - save() methods (create/update)
 * - delete() methods
 * - Built-in repository methods
 *
 * So we don't need to add @Transactional annotations here!
 *
 * How to switch between DAO and Repository implementations:
 * - Use @Primary annotation on the preferred implementation
 * - Or use @Qualifier in the controller/consumer class
 * - Or configure via properties/profiles
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 * @see TeacherRepository
 * @see TeacherService (DAO-based implementation)
 */
@Service
@Primary  // This makes this implementation the default when both exist
public class TeacherServiceJpaImpl implements TeacherServiceInterface {

    // ===========================================
    // Dependencies
    // ===========================================

    /**
     * Spring Data JPA Repository for Teacher entity
     *
     * By extending JpaRepository, we get these methods for free:
     * - findAll() - returns List<Teacher>
     * - findById(Integer id) - returns Optional<Teacher>
     * - save(Teacher entity) - returns Teacher (create or update)
     * - deleteById(Integer id) - void (deletes by ID)
     * - count() - returns long
     * - existsById(Integer id) - returns boolean
     */
    private final TeacherRepository teacherRepository;

    // ===========================================
    // Constructor Injection
    // ===========================================

    /**
     * Constructor with dependency injection
     *
     * Spring automatically creates a proxy implementation of TeacherRepository
     * and injects it here. No manual implementation needed!
     *
     * @param theTeacherRepository the Spring Data JPA repository
     */
    @Autowired
    public TeacherServiceJpaImpl(TeacherRepository theTeacherRepository) {
        this.teacherRepository = theTeacherRepository;
    }

    // ===========================================
    // READ Operations
    // ===========================================

    /**
     * Find all teachers using Spring Data JPA
     *
     * JpaRepository.findAll() returns List<T> directly.
     * No need for JPQL queries or EntityManager - Spring handles it!
     *
     * @return List of all teachers
     */
    @Override
    public List<Teacher> findAll() {
        // Simply delegate to repository - one line of code!
        return teacherRepository.findAll();
    }

    /**
     * Find a teacher by ID using Spring Data JPA
     *
     * JpaRepository.findById() returns Optional<T>, not the entity directly.
     * This is safer than returning null - avoids NullPointerExceptions.
     *
     * Optional Pattern Usage:
     * - Optional.isPresent() - check if value exists
     * - Optional.get() - retrieve the value (throws if empty)
     * - Optional.orElse(default) - get value or default
     * - Optional.orElseThrow() - get value or throw exception
     *
     * @param theId the teacher's ID
     * @return the Teacher object, or null if not found
     */
    @Override
    public Teacher findById(int theId) {
        // findById returns Optional<Teacher>
        Optional<Teacher> result = teacherRepository.findById(theId);

        Teacher theTeacher = null;

        // Check if the teacher was found
        if (result.isPresent()) {
            // Get the teacher from Optional
            theTeacher = result.get();
        } else {
            // Teacher not found - throw exception with descriptive message
            throw new RuntimeException("Couldn't find teacher ID - " + theId);
        }

        return theTeacher;
    }

    // ===========================================
    // CREATE / UPDATE Operations
    // ===========================================

    /**
     * Save a teacher (create or update) using Spring Data JPA
     *
     * JpaRepository.save() handles both INSERT and UPDATE:
     * - If entity ID is null or 0: INSERT (new record)
     * - If entity ID exists: UPDATE (existing record)
     *
     * Spring Data JPA automatically manages transactions for save().
     * No @Transactional annotation needed here!
     *
     * The returned entity includes:
     * - Auto-generated ID (for new records)
     * - Any database-generated values
     * - Managed entity state
     *
     * @param theTeacher the teacher to save
     * @return the saved teacher with generated ID
     */
    @Override
    public Teacher save(Teacher theTeacher) {
        // save() returns the saved entity with generated ID
        // No @Transactional needed - Spring Data JPA handles it
        return teacherRepository.save(theTeacher);
    }

    // ===========================================
    // DELETE Operations
    // ===========================================

    /**
     * Delete a teacher by ID using Spring Data JPA
     *
     * JpaRepository.deleteById() removes the entity with the given ID.
     * It throws EmptyResultDataAccessException if ID doesn't exist.
     *
     * Spring Data JPA automatically manages transactions for delete().
     * No @Transactional annotation needed here!
     *
     * @param theId the teacher's ID to delete
     */
    @Override
    public void deleteById(int theId) {
        // deleteById() is void - no return value
        // No @Transactional needed - Spring Data JPA handles it
        teacherRepository.deleteById(theId);
    }
}
