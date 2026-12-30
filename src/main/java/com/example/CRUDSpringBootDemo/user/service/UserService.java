package com.example.CRUDSpringBootDemo.user.service;

import com.example.CRUDSpringBootDemo.core.dto.PageResponse;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserListRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserUpdateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserDto;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;

/**
 * UserService - business operations for users.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

public interface UserService {

    /**
     * Creates a new user after validating the request and checking email uniqueness.
     *
     * @param request the user create request
     * @return the created user as a response DTO
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 400 if the request is invalid, or 409 if the email already exists
     */

    UserResponse create(UserCreateRequest request);

    /**
     * Updates the first name and last name of an existing user. The id is taken from the request;
     * the email cannot be changed.
     *
     * @param request the user update request (contains the id)
     * @return the updated user as a response DTO
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 400 if the request is invalid
     *         or the email differs from the stored one, or 404 if the user does not exist
     */

    UserResponse update(UserUpdateRequest request);

    /**
     * Returns one page of users (not deleted), newest first.
     *
     * @param request the user list request (page, size and, later, filters)
     * @return the page of users with the paging details
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 400 if the request is invalid
     */

    PageResponse<UserDto> list(UserListRequest request);

}
