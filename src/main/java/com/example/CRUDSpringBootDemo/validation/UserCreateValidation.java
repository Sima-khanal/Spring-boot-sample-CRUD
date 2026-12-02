package com.example.CRUDSpringBootDemo.validation;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.exception.ValidationException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Component
public class UserCreateValidation {

    private static final int MAX_NAME_LENGTH = 50;
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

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

    // true = valid: not null, not blank, not too long
    private boolean validateFirstName(String firstName) {
        return firstName != null
                && !firstName.isBlank()
                && firstName.trim().length() <= MAX_NAME_LENGTH;
    }

    private boolean validateLastName(String lastName) {
        return lastName != null
                && !lastName.isBlank()
                && lastName.trim().length() <= MAX_NAME_LENGTH;
    }

    // Format check only. Uniqueness is checked in the service (checkUniqueEmail).
    private boolean validateEmail(String email) {
        return email != null
                && !email.isBlank()
                && EMAIL_PATTERN.matcher(email.trim()).matches();
    }
}