package com.example.CRUDSpringBootDemo.user.converter;

import com.example.CRUDSpringBootDemo.core.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.core.exceptions.HelperUtils;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserUpdateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.entity.User;
import com.example.CRUDSpringBootDemo.user.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * UserConverter - converts between User entity and request/response DTOs.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */
@Slf4j
@Component
public class UserConverter {

    private final UserRepository userRepository;

    /**
     * Creates the converter with its validation dependency.
     *
     * @param userRepository second level (manual) validator for create requests
     */
    public UserConverter(UserRepository userRepository) {
        this.userRepository = userRepository;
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
        User entity = new User();
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(request.getEmail().trim().toLowerCase());

        if (userRepository.existsByEmailIgnoreCase(entity.getEmail())) {
            log.warn("Create user failed: email already exists ({})", entity.getEmail());
            HelperUtils.throwException(CRUDExceptions.EMAIL_ALREADY_EXISTS);
        }
        return entity;
    }

    /**
     * Applies the update request to an existing User entity.
     * First name and last name are trimmed; email is trimmed and lower-cased.
     * The request must already be validated (done in the service layer). This method also checks
     * that the email is not used by another user.
     *
     * @param entity  the existing user entity to update
     * @param request the user update request payload
     * @return the same User entity with the new values applied, not yet saved
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 409 if another user already uses the email
     */

    public User convertRequestToEntityForUpdate(User entity, UserUpdateRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCaseAndIdNot(email, entity.getId())) {
            log.warn("Update user failed: email already exists ({})", email);
            HelperUtils.throwException(CRUDExceptions.EMAIL_ALREADY_EXISTS);
        }

        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(email);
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