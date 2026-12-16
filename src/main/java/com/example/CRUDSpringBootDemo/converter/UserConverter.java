package com.example.CRUDSpringBootDemo.converter;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.entity.User;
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

    /**
     * Converts a create request into a new User entity ready for insertion.
     * First name and last name are trimmed; email is trimmed and lower-cased.
     *
     * @param request the user create request payload
     * @return a new, unsaved User entity populated from the request
     */
    public User convertRequestToEntityForInsert(UserCreateRequest request) {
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