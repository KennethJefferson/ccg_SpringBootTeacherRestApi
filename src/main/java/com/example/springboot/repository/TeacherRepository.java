package com.example.springboot.repository;

import com.example.springboot.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Spring Data JPA Repository interface for Teacher entity.
 *
 * By extending JpaRepository, we get all CRUD operations for free:
 * - findAll() - get all teachers
 * - findById(id) - get a single teacher
 * - save(entity) - create or update a teacher
 * - deleteById(id) - delete a teacher
 * - count() - count all teachers
 * - existsById(id) - check if teacher exists
 *
 * Spring Data JPA automatically provides the implementation at runtime
 * through proxy classes. No need to write any implementation code!
 *
 * This is an alternative to the DAO pattern. You can use either:
 * - TeacherDAO (standard JPA API with EntityManager) - more control
 * - TeacherRepository (Spring Data JPA) - less boilerplate code
 *
 * The @RepositoryRestResource annotation (optional) exposes this
 * repository as a REST endpoint automatically via Spring Data REST.
 * Endpoint: /teachers (customizable via path attribute)
 */
@RepositoryRestResource(path = "teachers")
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    // Spring Data JPA provides all basic CRUD operations automatically!
    // No implementation needed - Spring creates it at runtime.

    // Custom query methods can be added using method naming conventions:
    // Examples:
    // List<Teacher> findByFirstName(String firstName);
    // List<Teacher> findByLastName(String lastName);
    // List<Teacher> findByEmail(String email);
    // List<Teacher> findByFirstNameAndLastName(String firstName, String lastName);
    // List<Teacher> findByLastNameOrderByFirstNameAsc(String lastName);

    // For complex queries, use @Query annotation:
    // @Query("SELECT t FROM Teacher t WHERE t.email LIKE %:domain%")
    // List<Teacher> findByEmailDomain(@Param("domain") String domain);
}
