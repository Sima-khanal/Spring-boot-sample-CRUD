package com.example.CRUDSpringBootDemo.user.converter;

import com.example.CRUDSpringBootDemo.core.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.core.exceptions.HelperUtils;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserDeleteRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserUpdateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserDto;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.entity.User;
import com.example.CRUDSpringBootDemo.user.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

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
     * Loads the user with the id from the request and applies the update.
     * Only first name and last name change (trimmed); the email cannot be changed, so the
     * email in the request must match the stored one.
     * The request must already be validated (done in the service layer).
     *
     * @param request the user update request payload (contains the id)
     * @return the existing User entity with the new values applied, not yet saved
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 404 if the user does not exist,
     *                                                                      or 400 if the email differs from the stored one
     */

    public User convertRequestToEntityForUpdate(UserUpdateRequest request) {
        User entity = userRepository.findById(request.getId())
                .orElseThrow(() -> HelperUtils.getException(CRUDExceptions.USER_NOT_FOUND));

        if (!entity.getEmail().equalsIgnoreCase(request.getEmail().trim())) {
            log.warn("Update user failed: email cannot be changed (id {})", request.getId());
            HelperUtils.throwException(CRUDExceptions.EMAIL_CANNOT_BE_CHANGED);
        }

        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        return entity;
    }

    /**
     * Loads the user with the id from the request (not already deleted) and marks it as deleted (soft delete).
     * The row stays in the database; only the {@code deleted} time is set.
     *
     * @param request the user delete request (contains the id)
     * @return the user entity with the deleted time set, not yet saved
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 404 if the user does not exist
     *         or is already deleted
     */
    public User convertRequestToEntityForDelete(UserDeleteRequest request) {
        User entity = userRepository.findByIdAndDeletedIsNull(request.getId())
                .orElseThrow(() -> HelperUtils.getException(CRUDExceptions.USER_NOT_FOUND));

        entity.setDeleted(LocalDateTime.now());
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

    /**
     * Converts a User entity into a UserDto, so the entity itself is never exposed through the API.
     *
     * @param entity the user entity to convert
     * @return the user DTO
     */
    public UserDto convertEntityToDto(User entity) {
        UserDto dto = new UserDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setEmail(entity.getEmail());
        dto.setCreated(entity.getCreated());
        dto.setModified(entity.getModified());
        return dto;
    }
}
