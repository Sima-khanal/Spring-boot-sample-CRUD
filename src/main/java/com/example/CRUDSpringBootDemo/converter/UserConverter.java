package com.example.CRUDSpringBootDemo.converter;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {

    public User convertRequestToEntityForInsert(UserCreateRequest request) {
        User entity = new User();
        entity.setFirstName(request.getFirstName().trim());
        entity.setLastName(request.getLastName().trim());
        entity.setEmail(request.getEmail().trim().toLowerCase());
        return entity;
    }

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
