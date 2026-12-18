package com.example.CRUDSpringBootDemo.validation;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.exceptions.ExceptionUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * UserCreateValidation - the one place that holds every in-memory (instant) validation of the
 * user create request: first name, last name and email. These checks need no database.
 * Checks that need the repository (such as a unique email) are business validation and stay in the service.
 * <p>
 * Every check is its own small method that records its own specific {@link CRUDExceptions} code,
 * so each rule is easy to unit test and easy to trace from the code in the response.
 * All failing rules are collected first and then thrown together, so the client sees every
 * invalid field at once instead of fixing them one by one.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 3.0.0
 */

@Component
public class UserCreateValidation {

    private static final int MAX_NAME_LENGTH = 50;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    /**
     * Validates the create request. Every rule is checked; if any fail, one exception is thrown
     * with {@link CRUDExceptions#VALIDATION_FAILED} and the full list of failures in its data.
     *
     * @param request the user create request to validate
     * @throws CRUDException with status 400 if the request is null or any field fails validation
     */

    public void validate(UserCreateRequest request) {
        if (request == null) {
            throw ExceptionUtils.getException(CRUDExceptions.REQUEST_BODY_REQUIRED);
        }

        List<CRUDExceptions> errors = new ArrayList<>();

        validateFirstName(request.getFirstName(), errors);
        validateLastName(request.getLastName(), errors);
        validateEmail(request.getEmail(), errors);

        if (!errors.isEmpty()) {
            List<String> details = errors.stream()
                    .map(error -> error.getMessage() + " [" + error.getCode() + "]")
                    .toList();
            ExceptionUtils.throwExceptionWithData(details, CRUDExceptions.VALIDATION_FAILED);
        }
    }

    /**
     * Validates the first name: not null, not blank, not too long.
     *
     * @param firstName the first name to check
     * @param errors    the list the failed rule (FIRST_NAME_IS_NULL_OR_EMPTY or FIRST_NAME_TOO_LONG) is added to
     */

    private void validateFirstName(String firstName, List<CRUDExceptions> errors) {
        if (firstName == null || firstName.isBlank()) {
            errors.add(CRUDExceptions.FIRST_NAME_IS_NULL_OR_EMPTY);
        } else if (firstName.trim().length() > MAX_NAME_LENGTH) {
            errors.add(CRUDExceptions.FIRST_NAME_TOO_LONG);
        }
    }

    /**
     * Validates the last name: not null, not blank, not too long.
     *
     * @param lastName the last name to check
     * @param errors   the list the failed rule (LAST_NAME_IS_NULL_OR_EMPTY or LAST_NAME_TOO_LONG) is added to
     */

    private void validateLastName(String lastName, List<CRUDExceptions> errors) {
        if (lastName == null || lastName.isBlank()) {
            errors.add(CRUDExceptions.LAST_NAME_IS_NULL_OR_EMPTY);
        } else if (lastName.trim().length() > MAX_NAME_LENGTH) {
            errors.add(CRUDExceptions.LAST_NAME_TOO_LONG);
        }
    }

    /**
     * Validates the email: not null, not blank, matches the email pattern.
     *
     * @param email  the email to check
     * @param errors the list the failed rule (EMAIL_IS_NULL_OR_EMPTY or INVALID_EMAIL_FORMAT) is added to
     */

    private void validateEmail(String email, List<CRUDExceptions> errors) {
        if (email == null || email.isBlank()) {
            errors.add(CRUDExceptions.EMAIL_IS_NULL_OR_EMPTY);
        } else if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            errors.add(CRUDExceptions.INVALID_EMAIL_FORMAT);
        }
    }
}
