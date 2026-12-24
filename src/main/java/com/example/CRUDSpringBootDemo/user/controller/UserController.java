package com.example.CRUDSpringBootDemo.user.controller;

import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserUpdateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.ApiResponse;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.service.UserService;
import com.example.CRUDSpringBootDemo.core.validation.ValidationGroups;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

/**
 * UserController - REST endpoints for user operations (/api/users).
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /**
     * Creates the controller with its service dependency.
     *
     * @param userService the user service
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Creates a new user. The request body is validated first (see the annotations on
     * {@link UserCreateRequest}); if any rule fails, this method is not called.
     *
     * @param request the user create request body
     * @return API response containing the created user
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> createUser(@Validated(ValidationGroups.Create.class) @RequestBody UserCreateRequest request) {
        log.info("POST /api/users - create user request received");
        UserResponse response = userService.create(request);
        log.info("POST /api/users - user created with id {}", response.getId());
        return ApiResponse.success(response, "User created");
    }

    @PutMapping("/{id}")
    public ApiResponse<UserResponse> updateUser(@PathVariable UUID id,
                                                @Validated(ValidationGroups.Update.class) @RequestBody UserUpdateRequest request) {
        log.info("PUT /api/users/{} - update user request received", id);
        return ApiResponse.success(userService.update(id, request), "User updated");
    }
}
