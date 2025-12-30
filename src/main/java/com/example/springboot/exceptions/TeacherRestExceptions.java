package com.example.springboot.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * TeacherRestExceptions - Global Exception Handler using @ControllerAdvice
 *
 * This class provides centralized exception handling for all REST controllers
 * in the application. Instead of handling exceptions in each controller separately,
 * we use @ControllerAdvice to create a single point of exception handling.
 *
 * @ControllerAdvice Annotation:
 * - Acts as an interceptor/filter for all controller requests
 * - Can pre-process requests before they reach controllers
 * - Can post-process responses to handle exceptions
 * - Part of Spring's AOP (Aspect-Oriented Programming) features
 *
 * Benefits of Global Exception Handling:
 * 1. DRY (Don't Repeat Yourself) - write exception handling code once
 * 2. Consistent error responses across all endpoints
 * 3. Cleaner controller code - no exception handling logic in controllers
 * 4. Easy to maintain and modify error response format
 * 5. Reusable across multiple REST controllers
 *
 * Exception Handling Flow:
 * 1. REST Client sends request
 * 2. Request goes through ControllerAdvice (pre-processing if needed)
 * 3. Controller processes request
 * 4. If exception is thrown, ControllerAdvice catches it
 * 5. Appropriate @ExceptionHandler method processes the exception
 * 6. Custom error response (TeacherException) is created
 * 7. ResponseEntity with JSON is returned to client
 *
 * ResponseEntity Benefits:
 * - Full control over HTTP response (status code, headers, body)
 * - Can set custom status codes (404, 400, 500, etc.)
 * - Body is automatically converted to JSON by Jackson
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 * @see TeacherException
 * @see TeacherNotFoundException
 */
@ControllerAdvice
public class TeacherRestExceptions {

    // ===========================================
    // Exception Handler: TeacherNotFoundException
    // ===========================================

    /**
     * Handle TeacherNotFoundException - returns 404 Not Found
     *
     * This method catches TeacherNotFoundException thrown anywhere in the
     * application (controllers, services, etc.) and converts it to a
     * well-structured JSON error response.
     *
     * @ExceptionHandler annotation specifies which exception type(s) this
     * method should handle. You can specify multiple exception types if needed.
     *
     * Response Format:
     * {
     *     "status": 404,
     *     "message": "Teacher ID not found - 123",
     *     "timestamp": 1699500000000
     * }
     *
     * @param exc the TeacherNotFoundException that was thrown
     * @return ResponseEntity containing TeacherException (converted to JSON)
     *         with HTTP status 404 (Not Found)
     */
    @ExceptionHandler
    public ResponseEntity<TeacherException> handleException(TeacherNotFoundException exc) {

        // Create a TeacherException object to hold our error response data
        TeacherException error = new TeacherException();

        // Set the HTTP status code - 404 means "Not Found"
        // HttpStatus.NOT_FOUND.value() returns the integer 404
        error.setStatus(HttpStatus.NOT_FOUND.value());

        // Set the error message from the exception
        // This is the message we passed when throwing the exception:
        // throw new TeacherNotFoundException("Teacher ID not found - " + teacherId)
        error.setMessage(exc.getMessage());

        // Set the timestamp to the current time in milliseconds
        // Useful for debugging and logging when the error occurred
        error.setTimestamp(System.currentTimeMillis());

        // Return ResponseEntity with:
        // - Body: TeacherException object (Jackson converts to JSON)
        // - Status: 404 Not Found
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // ===========================================
    // Exception Handler: Generic Exception (Catch-All)
    // ===========================================

    /**
     * Handle all other exceptions - returns 400 Bad Request
     *
     * This is a catch-all exception handler that catches any Exception
     * not handled by more specific handlers. This ensures that even
     * unexpected exceptions return a proper JSON response instead of
     * the default "white label error page".
     *
     * Common scenarios this handles:
     * - Invalid data type in path variable (e.g., "abc" instead of numeric ID)
     * - MethodArgumentTypeMismatchException
     * - NumberFormatException
     * - Any other unexpected runtime exceptions
     *
     * Response Format:
     * {
     *     "status": 400,
     *     "message": "Failed to convert value of type 'String' to required type 'int'",
     *     "timestamp": 1699500000000
     * }
     *
     * Note: You can customize the message to be more user-friendly:
     * error.setMessage("Invalid request. Please check the teacher ID format.");
     *
     * @param exc the generic Exception that was thrown
     * @return ResponseEntity containing TeacherException (converted to JSON)
     *         with HTTP status 400 (Bad Request)
     */
    @ExceptionHandler
    public ResponseEntity<TeacherException> handleException(Exception exc) {

        // Create a TeacherException object to hold our error response data
        TeacherException error = new TeacherException();

        // Set the HTTP status code - 400 means "Bad Request"
        // This indicates the client sent invalid data
        error.setStatus(HttpStatus.BAD_REQUEST.value());

        // Set the error message from the exception
        // For production, you might want to use a more user-friendly message:
        // error.setMessage("Invalid request. Please verify your input.");
        error.setMessage(exc.getMessage());

        // Set the timestamp to the current time
        error.setTimestamp(System.currentTimeMillis());

        // Return ResponseEntity with:
        // - Body: TeacherException object (Jackson converts to JSON)
        // - Status: 400 Bad Request
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
