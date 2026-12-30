package com.example.CRUDSpringBootDemo.core.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * CRUDExceptions - the one list of every error this application can return.
 * <p>
 * Each entry has a unique code ({@code CRUD:GNNNN}), the HTTP status to return and a readable
 * message for the client. QA / support quote the code when reporting an issue; search it in this
 * file, then use {@code Find usages} on the entry to see every place that throws it.
 * <p>
 * Never reuse or renumber a code once it has been released.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 17, 2026
 * @version 1.0.0
 */
@Getter
public enum CRUDExceptions {

    // Common error code(CRUD:0xxxxN) - can happen in any feature
    SOMETHING_WENT_WRONG("CRUD:00001", HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong"),
    REQUEST_BODY_REQUIRED("CRUD:00002", HttpStatus.BAD_REQUEST, "Request body is missing or malformed"),
    DATA_CONFLICT("CRUD:00003", HttpStatus.CONFLICT, "A record with the same unique value already exists"),
    VALIDATION_FAILED("CRUD:00004", HttpStatus.BAD_REQUEST, "Validation failed"),


    // User specific error code(CRUD:1xxxxN)
    FIRST_NAME_IS_NULL_OR_EMPTY("CRUD:10001", HttpStatus.BAD_REQUEST, "First name is required"),
    FIRST_NAME_TOO_LONG("CRUD:10002", HttpStatus.BAD_REQUEST, "First name is too long (max 50 characters)"),
    LAST_NAME_IS_NULL_OR_EMPTY("CRUD:10003", HttpStatus.BAD_REQUEST, "Last name is required"),
    LAST_NAME_TOO_LONG("CRUD:10004", HttpStatus.BAD_REQUEST, "Last name is too long (max 50 characters)"),
    EMAIL_IS_NULL_OR_EMPTY("CRUD:10005", HttpStatus.BAD_REQUEST, "Email is required"),
    INVALID_EMAIL_FORMAT("CRUD:10006", HttpStatus.BAD_REQUEST, "Invalid email format"),
    EMAIL_ALREADY_EXISTS("CRUD:10007", HttpStatus.CONFLICT, "Email already exists"),
    USER_NOT_FOUND("CRUD:10008", HttpStatus.NOT_FOUND, "User not found"),
    USER_ID_IS_NULL("CRUD:10009", HttpStatus.BAD_REQUEST, "User id is required"),
    EMAIL_CANNOT_BE_CHANGED("CRUD:10010", HttpStatus.BAD_REQUEST, "Email cannot be changed"),
    INVALID_PAGE_NUMBER("CRUD:10011", HttpStatus.BAD_REQUEST, "Page number must be 0 or more"),
    INVALID_PAGE_SIZE("CRUD:10012", HttpStatus.BAD_REQUEST, "Page size must be between 1 and 100");

    // Next feature (e.g. Book) specific error code(CRUD:2xxxxN)

    private final String code;
    private final HttpStatus status;
    private final String message;

    /**
     * Creates one error entry.
     *
     * @param code    unique error code, format {@code CRUD:GNNNN}
     * @param status  the HTTP status to return to the client
     * @param message the readable message to return to the client
     */
    CRUDExceptions(String code, HttpStatus status, String message) {
        this.code = code;
        this.status = status;
        this.message = message;
    }
}
