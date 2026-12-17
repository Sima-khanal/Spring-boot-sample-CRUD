package com.example.CRUDSpringBootDemo.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

/**
 * CRUDException - single, centralized exception for the whole application.
 * Every validation or business problem is thrown as this exception together with the
 * HTTP status it should return; {@link GlobalExceptionHandler} turns it into the response.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */
@Getter
public class CRUDException extends RuntimeException {

    private final HttpStatus status;
    private final List<String> errors;

    /**
     * Creates the exception with a status and a single message.
     *
     * @param status  the HTTP status to return to the client
     * @param message a short message describing the problem
     */
    public CRUDException(HttpStatus status, String message) {
        this(status, message, null);
    }

    /**
     * Creates the exception with a status, a message and a list of detailed errors.
     *
     * @param status  the HTTP status to return to the client
     * @param message a short message describing the problem
     * @param errors  detailed error messages (for example every failed validation), or null
     */
    public CRUDException(HttpStatus status, String message, List<String> errors) {
        super(message);
        this.status = status;
        this.errors = errors == null ? null : List.copyOf(errors);
    }
}
