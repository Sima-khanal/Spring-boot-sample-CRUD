package com.example.CRUDSpringBootDemo.service;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse create(UserCreateRequest request);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse update(UUID id, UserCreateRequest request);

    void delete(UUID id);

}