package com.example.CRUDSpringBootDemo.core.exceptions;

import lombok.Getter;

/**
 * CRUDException - the exception thrown for every known validation or business problem.
 * It carries one {@link CRUDExceptions} entry (code, HTTP status, readable message);
 * {@link GlobalExceptionHandler} turns it into the API response.
 * <p>
 * The Java exception message is {@code "code:NAME"} (e.g. {@code CRUD:10007:EMAIL_ALREADY_EXISTS}),
 * so logs are easy to search, while the client only gets the readable message.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@Getter
public class CRUDException extends ServerException {

    private final CRUDExceptions error;

    /**
     * Creates the exception for the given error.
     *
     * @param error the error from the central list
     */
    public CRUDException(CRUDExceptions error) {
        super(error.getCode() + ":" + error.name());
        this.error = error;
    }
}
