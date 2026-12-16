package com.example.CRUDSpringBootDemo.exceptions;

import java.util.List;

/**
 * ValidationException - thrown when request validation fails; carries the list of errors.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

public class ValidationException extends RuntimeException {

    private final List<String> errors;

    /**
     * Creates a validation exception.
     *
     * @param errors the validation error messages (copied defensively)
     */

    public ValidationException(List<String> errors) {
        super("Validation failed");
        this.errors = List.copyOf(errors);
    }

    public List<String> getErrors() {
        return errors;
    }
}