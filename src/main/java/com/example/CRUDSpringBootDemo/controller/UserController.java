package com.example.CRUDSpringBootDemo.controller;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.ApiResponse;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> createUser(@RequestBody UserCreateRequest request) {
        return ApiResponse.success(userService.create(request), "User created");
    }

    @GetMapping
    public ApiResponse<List<UserResponse>> getAllUsers() {
        return ApiResponse.success(userService.getAll(), "Users fetched");
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUserById(@PathVariable UUID id) {
        return ApiResponse.success(userService.getById(id), "User fetched");
    }

    @PutMapping("/{id}")
    public ApiResponse<UserResponse> updateUser(@PathVariable UUID id,
                                                @RequestBody UserCreateRequest request) {
        return ApiResponse.success(userService.update(id, request), "User updated");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable UUID id) {
        userService.delete(id);
    }
}
