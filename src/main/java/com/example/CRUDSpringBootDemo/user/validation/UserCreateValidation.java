package com.example.CRUDSpringBootDemo.user.validation;

import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.core.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.core.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.core.exceptions.HelperUtils;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * UserCreateValidation - second level (manual) validation for user create requests.
 * Stops at the first failing rule and throws one specific CRUDException.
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
     * Validates the create request: first name, then last name, then email.
     *
     * @param request the user create request
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException for the first failing rule
     */

    public void validate(UserCreateRequest request) {
        validateFirstName(request.getFirstName());
        validateLastName(request.getLastName());
        validateEmail(request.getEmail());
    }

    /**
     * Checks the first name, throws on the first failing rule.
     *
     * @param firstName the first name to check
     */

    private void validateFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw HelperUtils.getException(CRUDExceptions.FIRST_NAME_IS_NULL_OR_EMPTY);
        }
        if (firstName.trim().length() > MAX_NAME_LENGTH) {
            throw HelperUtils.getException(CRUDExceptions.FIRST_NAME_TOO_LONG);
        }
    }

    /**
     * Checks the last name, throws on the first failing rule.
     *
     * @param lastName the last name to check
     */

    private void validateLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw HelperUtils.getException(CRUDExceptions.LAST_NAME_IS_NULL_OR_EMPTY);
        }
        if (lastName.trim().length() > MAX_NAME_LENGTH) {
            throw HelperUtils.getException(CRUDExceptions.LAST_NAME_TOO_LONG);
        }
    }

    /**
     * Checks the email, throws on the first failing rule.
     *
     * @param email the email to check
     */
    
    private void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw HelperUtils.getException(CRUDExceptions.EMAIL_IS_NULL_OR_EMPTY);
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw HelperUtils.getException(CRUDExceptions.INVALID_EMAIL_FORMAT);
        }
    }
}