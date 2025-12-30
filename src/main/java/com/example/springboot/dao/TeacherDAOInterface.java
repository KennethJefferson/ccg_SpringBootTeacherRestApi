package com.example.springboot.dao;

import com.example.springboot.entity.Teacher;

import java.util.List;

/**
 * DAO Interface defining CRUD operations for Teacher entity.
 * This interface defines the contract for data access operations
 * using the standard JPA API pattern.
 */
public interface TeacherDAOInterface {

    /**
     * Find all teachers in the database.
     * @return List of all teachers
     */
    List<Teacher> findAll();

    /**
     * Find a teacher by their ID.
     * @param id the teacher's ID
     * @return the Teacher object, or null if not found
     */
    Teacher findById(int id);

    /**
     * Save or update a teacher.
     * If the teacher's ID is 0, a new teacher will be inserted.
     * If the teacher's ID is not 0, the existing teacher will be updated.
     * @param teacher the teacher to save or update
     * @return the saved/updated teacher with generated ID if new
     */
    Teacher save(Teacher teacher);

    /**
     * Delete a teacher by their ID.
     * @param id the teacher's ID to delete
     */
    void deleteById(int id);
}
