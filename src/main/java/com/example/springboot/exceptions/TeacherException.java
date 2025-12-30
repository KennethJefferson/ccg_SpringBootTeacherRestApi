package com.example.springboot.exceptions;

/**
 * TeacherException - Custom Error Response Class for Exception Handling
 *
 * This class represents a custom error response that will be sent back to the
 * REST client when an exception occurs. Instead of showing a generic "white label"
 * error page or a 500 Internal Server Error, we return a well-structured JSON
 * response with meaningful information.
 *
 * JSON Response Structure:
 * {
 *     "status": 404,
 *     "message": "Teacher ID not found - 999",
 *     "timestamp": 1699500000000
 * }
 *
 * Jackson Integration:
 * - Jackson automatically converts this Java object to JSON using getter methods
 * - When returning a ResponseEntity<TeacherException>, Spring + Jackson handles
 *   the conversion from Java object to JSON format
 *
 * Fields:
 * - status: HTTP status code (e.g., 404, 400, 500)
 * - message: Descriptive error message explaining what went wrong
 * - timestamp: When the error occurred (milliseconds since epoch)
 *
 * Usage:
 * This class is used by the global exception handler (@ControllerAdvice) to
 * construct and return custom error responses to REST clients.
 *
 * Best Practices:
 * - You can extend this class to add more fields based on business requirements
 * - Consider adding fields like: errorCode, path, details, etc.
 *
 * @author Course Project - Spring Boot Teacher REST API
 * @version 1.0.0
 */
public class TeacherException {

    // ===========================================
    // Fields - Error Response Data
    // ===========================================

    /**
     * HTTP status code for the error
     * Examples: 404 (Not Found), 400 (Bad Request), 500 (Internal Server Error)
     */
    private int status;

    /**
     * Descriptive message explaining what went wrong
     * Example: "Teacher ID not found - 123"
     */
    private String message;

    /**
     * Timestamp when the error occurred
     * Stored as milliseconds since epoch (January 1, 1970)
     * Useful for debugging and logging purposes
     */
    private long timestamp;

    // ===========================================
    // Constructors
    // ===========================================

    /**
     * No-argument constructor
     *
     * Required for frameworks and can be useful when you want to create
     * an empty instance and set fields individually using setter methods.
     */
    public TeacherException() {
    }

    /**
     * Parameterized constructor - creates a complete error response
     *
     * @param status HTTP status code (e.g., 404, 400)
     * @param message Descriptive error message
     * @param timestamp When the error occurred (System.currentTimeMillis())
     */
    public TeacherException(int status, String message, long timestamp) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }

    // ===========================================
    // Getter and Setter Methods
    // ===========================================
    // Jackson uses getter methods to convert this object to JSON
    // When the response is sent back to the client, Jackson calls:
    // - getStatus() -> "status": 404
    // - getMessage() -> "message": "..."
    // - getTimestamp() -> "timestamp": 1699500000000

    /**
     * Get the HTTP status code
     * @return the status code (e.g., 404, 400, 500)
     */
    public int getStatus() {
        return status;
    }

    /**
     * Set the HTTP status code
     * @param status the status code to set
     */
    public void setStatus(int status) {
        this.status = status;
    }

    /**
     * Get the error message
     * @return the descriptive error message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Set the error message
     * @param message the error message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Get the timestamp
     * @return timestamp in milliseconds since epoch
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * Set the timestamp
     * @param timestamp the timestamp to set (use System.currentTimeMillis())
     */
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    // ===========================================
    // toString Method
    // ===========================================

    /**
     * String representation of the error response
     * Useful for debugging and logging
     *
     * @return formatted string with error details
     */
    @Override
    public String toString() {
        return "TeacherException{" +
                "status=" + status +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
