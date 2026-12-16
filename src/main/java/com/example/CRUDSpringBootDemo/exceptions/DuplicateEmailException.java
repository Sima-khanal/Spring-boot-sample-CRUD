package com.example.CRUDSpringBootDemo.exceptions;

/**
 * DuplicateEmailException - thrown when a user with the same email already exists.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

public class DuplicateEmailException extends RuntimeException {

    /**
     * Creates a duplicate email exception.
     *
     * @param email the email that already exists
     */

    public DuplicateEmailException(String email) {
        super("Email already exists: " + email);
    }
}