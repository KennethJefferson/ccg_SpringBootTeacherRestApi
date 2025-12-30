package com.example.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Entry Point
 *
 * This is the main class that bootstraps the Spring Boot application.
 * The @SpringBootApplication annotation is a convenience annotation that includes:
 * - @Configuration: Tags the class as a source of bean definitions
 * - @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings
 * - @ComponentScan: Tells Spring to scan for components, configurations, and services in this package
 *
 * This REST API application provides CRUD operations for Teacher entities
 * using a layered architecture:
 * - Controller Layer: REST endpoints for HTTP requests
 * - Service Layer: Business logic and transaction management
 * - DAO/Repository Layer: Data access operations
 * - Entity Layer: JPA entities mapped to database tables
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 */
@SpringBootApplication
public class RestApiApplication {

    /**
     * Main method - entry point for the Spring Boot application
     *
     * This method bootstraps the application by:
     * 1. Creating the Spring ApplicationContext
     * 2. Registering all annotated beans
     * 3. Starting the embedded Tomcat server
     * 4. Making the REST endpoints available
     *
     * @param args Command line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(RestApiApplication.class, args);
        System.out.println("===========================================");
        System.out.println("Teacher REST API Application Started!");
        System.out.println("Access the API at: http://localhost:8080/api/teachers");
        System.out.println("===========================================");
    }
}
