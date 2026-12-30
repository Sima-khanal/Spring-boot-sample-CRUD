package com.example.CRUDSpringBootDemo.user.controller;

import com.example.CRUDSpringBootDemo.core.dto.PageResponse;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserDeleteRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserListRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserUpdateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.ApiResponse;
import com.example.CRUDSpringBootDemo.user.dto.response.UserDto;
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
        UserResponse response = userService.create(request);
        log.info("POST /api/users - user created with id {}", response.getId());
        return ApiResponse.success(response, "User created");
    }

    /**
     * Updates an existing user. The id is sent in the request body. The request body is validated
     * first (see the annotations on {@link UserUpdateRequest}); if any rule fails, this method is not called.
     *
     * @param request the user update request body
     * @return API response containing the updated user
     */
    @PutMapping
    public ApiResponse<UserResponse> updateUser(
            @Validated(ValidationGroups.Update.class) @RequestBody UserUpdateRequest request) {
        log.info("PUT /api/users - update user request received");
        return ApiResponse.success(userService.update(request), "User updated");
    }

    /**
     * Returns one page of users, newest first. The page number, page size (and later filters) are
     * sent in the request body. The body is validated first (see the annotations on
     * {@link UserListRequest}); if any rule fails, this method is not called.
     * Example body: {@code {"page": 0, "size": 10}}.
     *
     * @param request the user list request body
     * @return API response containing the page of users
     */
    @PostMapping("/list")
    public ApiResponse<PageResponse<UserDto>> listUsers(@Validated @RequestBody UserListRequest request) {
        log.info("POST /api/users/list - list users request received");
        return ApiResponse.success(userService.list(request), "Users fetched");
    }

    /**
     * Deletes a user (soft delete). The id is sent in the request body. The body is validated
     * first (see the annotations on {@link UserDeleteRequest}); if any rule fails, this method is not called.
     * Example body: {@code {"id": "<user id>"}}.
     *
     * @param request the user delete request body
     * @return API response with a success message and no data
     */
    @DeleteMapping
    public ApiResponse<Void> deleteUser(@Validated @RequestBody UserDeleteRequest request) {
        log.info("DELETE /api/users - delete user request received");
        userService.delete(request);
        return ApiResponse.success(null, "User deleted");
    }
}
