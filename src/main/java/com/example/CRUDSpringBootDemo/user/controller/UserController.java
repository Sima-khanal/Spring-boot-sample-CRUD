package com.example.CRUDSpringBootDemo.user.controller;

import com.example.CRUDSpringBootDemo.core.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.ApiResponse;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.service.UserService;
import com.example.CRUDSpringBootDemo.core.validation.ValidationGroups;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
        try {
            UserResponse response = userService.create(request);
            log.info("POST /api/users - user created with id {}", response.getId());
            return ApiResponse.success(response, "User created");
        } catch (CRUDException ex) {
            log.warn("POST /api/users - create user failed: {}", ex.getMessage());
            throw ex;
        }
    }
}
