package com.example.CRUDSpringBootDemo.service;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;

public interface UserService {

    UserResponse create(UserCreateRequest request);

}
