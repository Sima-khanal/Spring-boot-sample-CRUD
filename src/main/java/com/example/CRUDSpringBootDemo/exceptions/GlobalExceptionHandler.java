package com.example.CRUDSpringBootDemo.exceptions;

import com.example.CRUDSpringBootDemo.dto.response.ApiResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;


/**
 * GlobalExceptionHandler - maps exceptions to consistent ApiResponse error payloads.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles every application error thrown as {@link CRUDException}. The HTTP status
     * comes from the exception itself (400 for validation, 409 for duplicate email).
     *
     * @param ex the application exception
     * @return response with the exception's status, message and error list
     */
    @ExceptionHandler(CRUDException.class)
    public ResponseEntity<ApiResponse<List<String>>> handleOther(CRUDException ex) {
        return ResponseEntity.status(ex.getStatus())
                .body(ApiResponse.failure(ex.getErrors(), ex.getMessage()));
    }

    /**
     * Backup for the DB unique constraint (409), e.g. two requests with the same
     * email arriving at the same time.
     *
     * @param ex the data integrity violation exception
     * @return 409 response with a generic conflict message
     */

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrity(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.failure(null, "Data conflict: a record with the same unique value already exists"));
    }

    /**
     * Handles a missing or malformed JSON request body (400).
     *
     * @param ex the message-not-readable exception
     * @return 400 response with a generic malformed-body message
     */

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleUnreadable(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.failure(null, "Request body is missing or malformed"));
    }

    /**
     * Fallback handler for any unexpected exception (500).
     *
     * @param ex the unexpected exception
     * @return 500 response with a generic error message
     */

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleOther(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.failure(null, "Something went wrong"));
    }
}