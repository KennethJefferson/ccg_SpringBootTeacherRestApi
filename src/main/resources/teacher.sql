-- ===========================================
-- Teacher Directory Database Setup Script
-- ===========================================
-- This script creates the database and teacher table
-- with sample data for the Spring Boot REST API project
-- ===========================================

-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS `teacher_directory`;

-- Use the teacher_directory database
USE `teacher_directory`;

-- ===========================================
-- Drop existing table if it exists (for clean setup)
-- ===========================================
DROP TABLE IF EXISTS `teacher`;

-- ===========================================
-- Create Teacher Table
-- ===========================================
CREATE TABLE `teacher` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `first_name` VARCHAR(50) NOT NULL,
    `last_name` VARCHAR(50) NOT NULL,
    `email` VARCHAR(100) NOT NULL,
    `department` VARCHAR(100) DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `email_UNIQUE` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ===========================================
-- Insert Sample Teacher Data
-- ===========================================
INSERT INTO `teacher` (`first_name`, `last_name`, `email`, `department`) VALUES
    ('Maya', 'Holmes', 'maya.holmes@school.edu', 'Mathematics'),
    ('Travis', 'Fisher', 'travis.fisher@school.edu', 'Science'),
    ('Maddie', 'Collins', 'maddie.collins@school.edu', 'English'),
    ('John', 'Smith', 'john.smith@school.edu', 'History'),
    ('Sarah', 'Johnson', 'sarah.johnson@school.edu', 'Computer Science');

-- ===========================================
-- Verify the data
-- ===========================================
SELECT * FROM `teacher`;

-- ===========================================
-- Useful queries for testing
-- ===========================================

-- Count all teachers
-- SELECT COUNT(*) AS total_teachers FROM teacher;

-- Find teachers by department
-- SELECT * FROM teacher WHERE department = 'Mathematics';

-- Find teacher by email
-- SELECT * FROM teacher WHERE email = 'maya.holmes@school.edu';

-- Update teacher email
-- UPDATE teacher SET email = 'new.email@school.edu' WHERE id = 1;

-- Delete teacher by id
-- DELETE FROM teacher WHERE id = 1;
