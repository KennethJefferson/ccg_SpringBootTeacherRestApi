package com.example.springboot.exceptions;

/**
 * TeacherNotFoundException - Custom Exception for Teacher Not Found Scenarios
 *
 * This custom exception is thrown when a requested teacher does not exist
 * in the database. It extends RuntimeException, making it an unchecked exception
 * that doesn't require explicit handling in method signatures.
 *
 * Design Pattern:
 * This follows a very common Java pattern for creating custom exceptions:
 * 1. Extend RuntimeException (or Exception for checked exceptions)
 * 2. Create a constructor that accepts a message
 * 3. Pass the message to the superclass constructor using super()
 *
 * Why RuntimeException?
 * - RuntimeException is an unchecked exception
 * - Methods don't need to declare it with "throws" keyword
 * - Cleaner code in REST controllers and service layers
 * - Spring's @ExceptionHandler works seamlessly with it
 *
 * Usage Example:
 * <pre>
 * // In Service or Controller layer:
 * Teacher teacher = teacherDAO.findById(teacherId);
 * if (teacher == null) {
 *     throw new TeacherNotFoundException("Teacher ID not found - " + teacherId);
 * }
 * </pre>
 *
 * Exception Flow:
 * 1. Controller/Service throws TeacherNotFoundException
 * 2. @ControllerAdvice catches it with @ExceptionHandler
 * 3. Custom error response (TeacherException) is created
 * 4. ResponseEntity with JSON is returned to client
 *
 * HTTP Response when thrown:
 * - Status: 404 (Not Found)
 * - Body: JSON with status, message, and timestamp
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 * @see TeacherException
 * @see TeacherRestExceptions
 */
public class TeacherNotFoundException extends RuntimeException {

    /**
     * Constructor with custom message
     *
     * Creates a new TeacherNotFoundException with the specified detail message.
     * The message is passed to the RuntimeException superclass and can be
     * retrieved later using getMessage().
     *
     * Since we're using inheritance and delegating to the superclass constructor,
     * we don't need any additional code in this class - this is a common pattern
     * in Java for creating custom exceptions.
     *
     * @param message the detail message explaining why the teacher was not found
     *                Example: "Teacher ID not found - 123"
     */
    public TeacherNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause
     *
     * Creates a new TeacherNotFoundException with the specified detail message
     * and cause. This is useful when you want to wrap another exception.
     *
     * @param message the detail message
     * @param cause the cause (another exception that triggered this one)
     */
    public TeacherNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructor with cause only
     *
     * Creates a new TeacherNotFoundException with the specified cause.
     * The message will be derived from the cause.
     *
     * @param cause the cause of this exception
     */
    public TeacherNotFoundException(Throwable cause) {
        super(cause);
    }
}
