package com.example.CRUDSpringBootDemo.validation;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.exceptions.ValidationException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * UserCreateValidation - validates the user create request (names and email).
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
     * Validates the create request and throws if any field is invalid.
     *
     * @param request the user create request to validate
     * @throws ValidationException if the request is null or any field fails validation
     */

    public void validate(UserCreateRequest request) {
        if (request == null) {
            throw new ValidationException(List.of("Request body is required"));
        }

        List<String> errors = new ArrayList<>();

        if (!validateFirstName(request.getFirstName())) {
            errors.add("First name is required (max " + MAX_NAME_LENGTH + " characters)");
        }
        if (!validateLastName(request.getLastName())) {
            errors.add("Last name is required (max " + MAX_NAME_LENGTH + " characters)");
        }
        if (!validateEmail(request.getEmail())) {
            errors.add("A valid email is required");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }

    /**
     * Validates the first name: not null, not blank, not too long.
     *
     * @param firstName the first name to check
     * @return true if valid, false otherwise
     */

    private boolean validateFirstName(String firstName) {
        return firstName != null
                && !firstName.isBlank()
                && firstName.trim().length() <= MAX_NAME_LENGTH;
    }

    /**
     * Validates the last name: not null, not blank, not too long.
     *
     * @param lastName the last name to check
     * @return true if valid, false otherwise
     */

    private boolean validateLastName(String lastName) {
        return lastName != null
                && !lastName.isBlank()
                && lastName.trim().length() <= MAX_NAME_LENGTH;
    }

    /**
     * Validates the email: not null, not blank, matches the email pattern.
     *
     * @param email the email to check
     * @return true if valid, false otherwise
     */

    private boolean validateEmail(String email) {
        return email != null
                && !email.isBlank()
                && EMAIL_PATTERN.matcher(email.trim()).matches();
    }
}