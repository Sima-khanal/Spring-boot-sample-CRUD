package com.example.CRUDSpringBootDemo.core.exceptions;

import com.example.CRUDSpringBootDemo.user.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Comparator;
import java.util.List;


/**
 * GlobalExceptionHandler - maps exceptions to consistent ApiResponse error payloads
 * ({@code status = FAILURE}, optional {@code data}, readable {@code message}).
 * Java exception text and stack traces are never sent to the client; they are only logged.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles every known application error thrown as {@link CRUDException}. The HTTP status and
     * message come from the {@link CRUDExceptions} entry; the message is prefixed with its code
     * (for example {@code Email already exists [CRUD:10007]}) so QA can quote it and developers can find it.
     * If the exception carries data (see {@link CRUDExceptionWithData}) it is returned in {@code data}.
     *
     * @param ex the application exception
     * @return response with the error's status, message and optional data
     */
    @ExceptionHandler(CRUDException.class)
    public ResponseEntity<ApiResponse<Object>> handleCrudException(CRUDException ex) {
        CRUDExceptions error = ex.getError();
        Object data = ex instanceof CRUDExceptionWithData withData ? withData.getData() : null;
        log.warn("Request failed: {}", ex.getMessage());
        return build(error, data);
    }

    /**
     * Handles request validation failures (400): the annotations on the request DTO
     * (for example {@code @NotBlank} on UserCreateRequest) failed. Every failed rule is returned
     * in {@code data}, so the client sees all invalid fields at once.
     *
     * @param ex the exception holding every failed field rule
     * @return 400 response with {@code VALIDATION_FAILED} and the list of failed rules in data
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleBeanValidation(MethodArgumentNotValidException ex) {
        List<String> details = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .sorted(Comparator.nullsLast(Comparator.naturalOrder()))
                .map(this::toDetail)
                .toList();
        log.warn("Request validation failed: {}", details);
        return build(CRUDExceptions.VALIDATION_FAILED, details);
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
        log.warn("Data integrity violation", ex);
        return build(CRUDExceptions.DATA_CONFLICT, null);
    }

    /**
     * Handles a missing or malformed JSON request body (400).
     *
     * @param ex the message-not-readable exception
     * @return 400 response with a generic malformed-body message
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleUnreadable(HttpMessageNotReadableException ex) {
        log.warn("Unreadable request body: {}", ex.getMessage());
        return build(CRUDExceptions.REQUEST_BODY_REQUIRED, null);
    }

    /**
     * Fallback handler for any unexpected exception (500). The real cause is logged, not returned.
     *
     * @param ex the unexpected exception
     * @return 500 response with a generic error message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleOther(Exception ex) {
        log.error("Unexpected error", ex);
        return build(CRUDExceptions.SOMETHING_WENT_WRONG, null);
    }

    /**
     * Turns the message of a failed rule into the readable text with its code. The message on the
     * DTO annotation is the NAME of a {@link CRUDExceptions} entry (for example FIRST_NAME_IS_NULL_OR_EMPTY).
     *
     * @param key the annotation message, normally the name of a CRUDExceptions entry
     * @return for example {@code First name is required [CRUD:10001]}; the key itself if it is not an entry name
     */
    private String toDetail(String key) {
        if (key == null) {
            return "Invalid value";
        }
        try {
            CRUDExceptions error = CRUDExceptions.valueOf(key);
            return error.getMessage() + " [" + error.getCode() + "]";
        } catch (IllegalArgumentException ex) {
            return key;
        }
    }

    /**
     * Builds the failure response for an error: its HTTP status, plus the readable message
     * followed by its code (for example {@code Invalid email format [CRUD:10006]}).
     *
     * @param error the error from the central list
     * @param data  optional data for the client, may be null
     * @return the response entity with an {@code ApiResponse} failure body
     */
    private ResponseEntity<ApiResponse<Object>> build(CRUDExceptions error, Object data) {
        String message = error.getMessage() + " [" + error.getCode() + "]";
        return ResponseEntity.status(error.getStatus()).body(ApiResponse.failure(data, message));
    }
}
