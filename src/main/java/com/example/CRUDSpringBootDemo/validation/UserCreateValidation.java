package com.example.CRUDSpringBootDemo.validation;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.exceptions.ExceptionUtils;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * UserCreateValidation - second level (manual, server side) validation of the user create request.
 * <p>
 * Level 1 is Spring: the annotations on UserCreateRequest run before the controller method and
 * return every failed field together. This class is level 2: the service side does not trust the
 * caller, so it checks again before it queries or stores anything. It also protects the service when
 * it is called from somewhere that has no annotation validation (another controller, a job, a test).
 * <p>
 * Level 2 stops at the first failing rule and throws one specific {@link CRUDExceptions} code.
 * Checks that need the database (such as a unique email) are business validation and stay in the service.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@Component
public class UserCreateValidation {

    private static final int MAX_NAME_LENGTH = 50;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    /**
     * Validates the create request and throws on the first rule that fails.
     *
     * @param request the user create request to validate
     * @throws CRUDException with status 400 for the first failing rule
     */

    public void validate(UserCreateRequest request) {
        // Old logic (collect every error, then throw them together) is not needed any more:
        // Spring annotations on UserCreateRequest already return all failed fields (level 1).
//        if (request == null) {
//            throw ExceptionUtils.getException(CRUDExceptions.REQUEST_BODY_REQUIRED);
//        }
//
//        List<CRUDExceptions> errors = new ArrayList<>();
//
//        validateFirstName(request.getFirstName(), errors);
//        validateLastName(request.getLastName(), errors);
//        validateEmail(request.getEmail(), errors);
//
//        if (!errors.isEmpty()) {
//            List<String> details = errors.stream()
//                    .map(error -> error.getMessage() + " [" + error.getCode() + "]")
//                    .toList();
//            ExceptionUtils.throwExceptionWithData(details, CRUDExceptions.VALIDATION_FAILED);
//        }

        // Level 2: stops at the first failing rule and throws one specific error.
        if (request == null) {
            throw ExceptionUtils.getException(CRUDExceptions.REQUEST_BODY_REQUIRED);
        }

        validateFirstName(request.getFirstName());
        validateLastName(request.getLastName());
        validateEmail(request.getEmail());
    }

    /**
     * Validates the first name: not null, not blank, not too long.
     *
     * @param firstName the first name to check
     * @throws CRUDException FIRST_NAME_IS_NULL_OR_EMPTY or FIRST_NAME_TOO_LONG
     */

    private void validateFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw ExceptionUtils.getException(CRUDExceptions.FIRST_NAME_IS_NULL_OR_EMPTY);
        }
        if (firstName.trim().length() > MAX_NAME_LENGTH) {
            throw ExceptionUtils.getException(CRUDExceptions.FIRST_NAME_TOO_LONG);
        }
    }

    /**
     * Validates the last name: not null, not blank, not too long.
     *
     * @param lastName the last name to check
     * @throws CRUDException LAST_NAME_IS_NULL_OR_EMPTY or LAST_NAME_TOO_LONG
     */

    private void validateLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw ExceptionUtils.getException(CRUDExceptions.LAST_NAME_IS_NULL_OR_EMPTY);
        }
        if (lastName.trim().length() > MAX_NAME_LENGTH) {
            throw ExceptionUtils.getException(CRUDExceptions.LAST_NAME_TOO_LONG);
        }
    }

    /**
     * Validates the email: not null, not blank, matches the email pattern.
     *
     * @param email the email to check
     * @throws CRUDException EMAIL_IS_NULL_OR_EMPTY or INVALID_EMAIL_FORMAT
     */

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw ExceptionUtils.getException(CRUDExceptions.EMAIL_IS_NULL_OR_EMPTY);
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw ExceptionUtils.getException(CRUDExceptions.INVALID_EMAIL_FORMAT);
        }
    }
}
