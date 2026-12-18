package com.example.CRUDSpringBootDemo.validation;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.exceptions.ExceptionUtils;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * UserCreateValidation - the one place that holds every in-memory (instant) validation of the
 * user create request: first name, last name and email. These checks need no database.
 * Checks that need the repository (such as a unique email) are business validation and stay in the service.
 * <p>
 * Every check is its own small method that throws its own specific {@link CRUDExceptions} code,
 * so each rule is easy to unit test and easy to trace from the code in the response.
 * The first failing rule is thrown.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 2.0.0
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
     * @throws CRUDException with status 400 if the request is null or any field fails validation
     */

    public void validate(UserCreateRequest request) {
        if (request == null) {
            ExceptionUtils.throwException(CRUDExceptions.REQUEST_BODY_REQUIRED);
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
            ExceptionUtils.throwException(CRUDExceptions.FIRST_NAME_IS_NULL_OR_EMPTY);
        }
        if (firstName.trim().length() > MAX_NAME_LENGTH) {
            ExceptionUtils.throwException(CRUDExceptions.FIRST_NAME_TOO_LONG);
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
            ExceptionUtils.throwException(CRUDExceptions.LAST_NAME_IS_NULL_OR_EMPTY);
        }
        if (lastName.trim().length() > MAX_NAME_LENGTH) {
            ExceptionUtils.throwException(CRUDExceptions.LAST_NAME_TOO_LONG);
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
            ExceptionUtils.throwException(CRUDExceptions.EMAIL_IS_NULL_OR_EMPTY);
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            ExceptionUtils.throwException(CRUDExceptions.INVALID_EMAIL_FORMAT);
        }
    }
}
