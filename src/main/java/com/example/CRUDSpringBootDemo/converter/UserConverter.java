package com.example.CRUDSpringBootDemo.converter;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserConverter {

    // Request -> new entity for INSERT. id, created and modified are filled in by JPA/Hibernate.
    public User convertRequestToEntityForInsert(UserCreateRequest request) {
        User entity = new User();
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(request.getEmail().trim().toLowerCase());
        return entity;
    }

    // Request -> copy values onto an EXISTING entity for UPDATE
    public void convertRequestToEntityForUpdate(User entity, UserCreateRequest request) {
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(request.getEmail().trim().toLowerCase());
    }

    // Entity -> response sent back to the client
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

    public List<UserResponse> convertEntityListToResponseList(List<User> entities) {
        return entities.stream().map(this::convertEntityToResponse).toList();
    }
}