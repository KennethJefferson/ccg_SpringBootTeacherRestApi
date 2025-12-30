package com.example.springboot.dao;

import com.example.springboot.entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * DAO implementation using standard JPA API with EntityManager.
 * This class implements the TeacherDAOInterface and provides
 * concrete implementations for all CRUD operations.
 *
 * Note: Transaction management is handled at the Service layer,
 * not in the DAO layer. This is the best practice when using
 * a service layer together with DAOs.
 */
@Repository
public class TeacherDAO implements TeacherDAOInterface {

    // Entity manager for JPA operations - automatically created by Spring Boot
    private EntityManager entityManager;

    /**
     * Constructor injection for EntityManager.
     * Spring Boot automatically creates the EntityManager bean
     * and injects it here.
     * @param entityManager the JPA EntityManager
     */
    @Autowired
    public TeacherDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Find all teachers using JPQL query.
     * Uses standard JPA API to create and execute a query.
     * @return List of all teachers
     */
    @Override
    public List<Teacher> findAll() {
        // Create a query using JPQL (Java Persistence Query Language)
        TypedQuery<Teacher> query = entityManager.createQuery(
                "FROM Teacher", Teacher.class);

        // Execute the query and get the result list
        List<Teacher> teachers = query.getResultList();

        // Return the list of teachers
        return teachers;
    }

    /**
     * Find a teacher by their ID.
     * Uses EntityManager.find() method which is the standard JPA way
     * to retrieve an entity by its primary key.
     * @param id the teacher's ID
     * @return the Teacher object, or null if not found
     */
    @Override
    public Teacher findById(int id) {
        // Use entityManager.find() to get teacher by primary key
        Teacher teacher = entityManager.find(Teacher.class, id);
        return teacher;
    }

    /**
     * Save or update a teacher using EntityManager.merge().
     *
     * The merge() method works as follows:
     * - If the entity's ID is 0, it performs an INSERT (new entry)
     * - If the entity's ID is not 0, it performs an UPDATE
     *
     * Note: No @Transactional annotation here - transaction management
     * is handled at the Service layer.
     *
     * @param teacher the teacher to save or update
     * @return the saved/updated teacher with database-generated values
     */
    @Override
    public Teacher save(Teacher teacher) {
        // merge() performs save or update based on ID
        // If ID is 0 -> INSERT new teacher
        // If ID is not 0 -> UPDATE existing teacher
        Teacher dbTeacher = entityManager.merge(teacher);

        // Return the teacher from database with updated ID (for new inserts)
        return dbTeacher;
    }

    /**
     * Delete a teacher by their ID.
     * First finds the teacher, then removes them from the database.
     *
     * Note: No @Transactional annotation here - transaction management
     * is handled at the Service layer.
     *
     * @param id the teacher's ID to delete
     */
    @Override
    public void deleteById(int id) {
        // First, find the teacher by ID
        Teacher teacher = entityManager.find(Teacher.class, id);

        // Then remove the teacher from the database
        if (teacher != null) {
            entityManager.remove(teacher);
        }
    }
}
