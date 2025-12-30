package com.example.springboot.service;

import com.example.springboot.dao.TeacherDAOInterface;
import com.example.springboot.entity.Teacher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * TeacherServiceDao - DAO-Based Service Implementation (Standard JPA API)
 *
 * This implementation uses the traditional DAO pattern with EntityManager.
 * It provides full control over JPA operations and transaction management.
 *
 * ============================================================
 * SERVICE LAYER PATTERN (Facade Pattern)
 * ============================================================
 *
 * The Service layer serves as a facade pattern, providing:
 * - A simple API for controllers to interact with the data layer
 * - An intermediate layer for custom business logic
 * - Integration point for data from multiple sources (multiple DAOs)
 * - Transaction boundary management
 *
 * Architecture Flow:
 * Controller -> Service -> DAO -> EntityManager -> Database
 *
 * ============================================================
 * TRANSACTION MANAGEMENT
 * ============================================================
 *
 * Best Practice: @Transactional should be applied at the Service layer,
 * NOT at the DAO layer. Here's why:
 *
 * 1. Service defines business transaction boundaries
 * 2. A business operation may involve multiple DAO calls
 * 3. All DAO calls should be in ONE transaction
 * 4. Service can rollback entire operation on failure
 *
 * Note on Read Operations (findAll, findById):
 * - No @Transactional needed - read-only, no database modification
 *
 * Note on Write Operations (save, deleteById):
 * - @Transactional REQUIRED - they modify the database
 *
 * ============================================================
 * ALTERNATIVE: Spring Data JPA Service
 * ============================================================
 *
 * This application also includes TeacherServiceJpaImpl which uses
 * Spring Data JPA (TeacherRepository) instead of the DAO pattern.
 *
 * Spring Data JPA advantages:
 * - Less boilerplate code (70%+ reduction)
 * - Automatic transaction management
 * - No EntityManager handling needed
 *
 * To switch implementations:
 * - TeacherServiceJpaImpl is marked @Primary (default)
 * - Use @Qualifier("teacherServiceDao") to use this implementation
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 * @see TeacherServiceJpaImpl (Spring Data JPA implementation - default)
 */
@Service("teacherServiceDao")  // Named bean - use @Qualifier to inject
public class TeacherServiceDao implements TeacherServiceInterface {

    // ===========================================
    // Dependencies
    // ===========================================

    /**
     * DAO interface for data access operations using EntityManager.
     * Uses TeacherDAO implementation with standard JPA API.
     */
    private final TeacherDAOInterface teacherDAO;

    // ===========================================
    // Constructor Injection
    // ===========================================

    /**
     * Constructor injection for TeacherDAOInterface.
     *
     * Spring will automatically inject the TeacherDAO implementation
     * due to component scanning and the @Repository annotation.
     *
     * @param teacherDAO the DAO implementation to use
     */
    @Autowired
    public TeacherServiceDao(TeacherDAOInterface teacherDAO) {
        this.teacherDAO = teacherDAO;
    }

    // ===========================================
    // READ Operations (No @Transactional Needed)
    // ===========================================

    /**
     * Find all teachers.
     *
     * Delegates the call to the DAO layer.
     * Read-only operation - no @Transactional annotation needed.
     *
     * @return List of all teachers
     */
    @Override
    public List<Teacher> findAll() {
        return teacherDAO.findAll();
    }

    /**
     * Find a teacher by their ID.
     *
     * Delegates the call to the DAO layer.
     * Read-only operation - no @Transactional annotation needed.
     *
     * @param theId the teacher's ID
     * @return the Teacher object, or null if not found
     */
    @Override
    public Teacher findById(int theId) {
        return teacherDAO.findById(theId);
    }

    // ===========================================
    // WRITE Operations (@Transactional Required)
    // ===========================================

    /**
     * Save or update a teacher.
     *
     * Delegates the call to the DAO layer which uses EntityManager.merge().
     *
     * How merge() works:
     * - If teacher.id == 0: Performs INSERT (creates new record)
     * - If teacher.id > 0: Performs UPDATE (modifies existing record)
     *
     * @Transactional annotation ensures:
     * - A transaction is started before the method executes
     * - The transaction is committed if the method completes successfully
     * - The transaction is rolled back if an exception occurs
     *
     * @param theTeacher the teacher to save or update
     * @return the saved/updated teacher with database-generated values
     */
    @Transactional
    @Override
    public Teacher save(Teacher theTeacher) {
        return teacherDAO.save(theTeacher);
    }

    /**
     * Delete a teacher by their ID.
     *
     * Delegates the call to the DAO layer which:
     * 1. First finds the teacher using EntityManager.find()
     * 2. Then removes them using EntityManager.remove()
     *
     * @Transactional annotation manages the transaction boundary
     * for this write operation.
     *
     * @param theId the teacher's ID to delete
     */
    @Transactional
    @Override
    public void deleteById(int theId) {
        teacherDAO.deleteById(theId);
    }
}
