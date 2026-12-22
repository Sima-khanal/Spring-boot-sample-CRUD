package com.example.CRUDSpringBootDemo.user.converter;

import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.entity.User;
import com.example.CRUDSpringBootDemo.user.validation.UserCreateValidation;
import org.springframework.stereotype.Component;

/**
 * UserConverter - converts between User entity and request/response DTOs.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */
@Component
public class UserConverter {

    private final UserCreateValidation userCreateValidation;

    /**
     * Creates the converter with its validation dependency.
     *
     * @param userCreateValidation second level (manual) validator for create requests
     */
    public UserConverter(UserCreateValidation userCreateValidation) {
        this.userCreateValidation = userCreateValidation;
    }

    /**
     * Validates the create request again (second level, manual validation, stops at the first
     * failing rule) and then converts it into a new User entity ready for insertion.
     * First name and last name are trimmed; email is trimmed and lower-cased.
     *
     * @param request the user create request payload
     * @return a new, unsaved User entity populated from the request
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 400 for the first failing rule
     */
    public User convertRequestToEntityForInsert(UserCreateRequest request) {
        userCreateValidation.validate(request);

        User entity = new User();
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(request.getEmail().trim().toLowerCase());
        return entity;
    }

    /**
     * Converts a persisted User entity into its response DTO.
     *
     * @param entity the user entity to convert
     * @return the user response DTO
     */
    public UserResponse convertEntityToResponse(User entity) {
        UserResponse response = new UserResponse();
        response.setId(entity.getId());
        response.setFirstName(entity.getFirstName());
        response.setLastName(entity.getLastName());
        response.setEmail(entity.getEmail());
        response.setCreated(entity.getCreated());
        response.setModified(entity.getModified());
        return response;
    }
}