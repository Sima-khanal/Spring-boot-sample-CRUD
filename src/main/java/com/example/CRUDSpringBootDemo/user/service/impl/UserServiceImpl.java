package com.example.CRUDSpringBootDemo.user.service.impl;

import com.example.CRUDSpringBootDemo.core.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.core.exceptions.HelperUtils;
import com.example.CRUDSpringBootDemo.user.converter.UserConverter;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.request.UserUpdateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.entity.User;
import com.example.CRUDSpringBootDemo.user.repository.UserRepository;
import com.example.CRUDSpringBootDemo.user.service.UserService;
import com.example.CRUDSpringBootDemo.user.validation.UserCreateValidation;
import com.example.CRUDSpringBootDemo.user.validation.UserUpdateValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * UserServiceImpl - default implementation of UserService.
 * Validation happens in layers
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserConverter userConverter;
    private final UserCreateValidation userCreateValidation;
    private final UserUpdateValidation userUpdateValidation;

    /**
     * Creates the service with its dependencies.
     *
     * @param userRepository repository for user persistence
     * @param userConverter  converter between entity and DTOs
     * @param userCreateValidation second level (manual) validator for create requests
     * @param userUpdateValidation second level (manual) validator for update requests
     */

    public UserServiceImpl(UserRepository userRepository, UserConverter userConverter,
                           UserCreateValidation userCreateValidation,
                           UserUpdateValidation userUpdateValidation) {
        this.userRepository = userRepository;
        this.userConverter = userConverter;
        this.userCreateValidation = userCreateValidation;
        this.userUpdateValidation = userUpdateValidation;
    }

    /**
     * {@inheritDoc}
     */

    @Override
    @Transactional
    public UserResponse create(UserCreateRequest request) {
        log.info("Creating user");

        userCreateValidation.validate(request);

        // converting also runs the level 2 (manual) validation, see UserConverter
        User entity = userConverter.convertRequestToEntityForInsert(request);
        User saved = userRepository.save(entity);
        log.info("User saved with id {}", saved.getId());
        return userConverter.convertEntityToResponse(saved);
    }

    /**
     * {@inheritDoc}
     */

    @Override
    @Transactional
    public UserResponse update(UserUpdateRequest request) {
        log.info("Updating user {}", request.getId());

        userUpdateValidation.validate(request);

        User entity = userConverter.convertRequestToEntityForUpdate(request);
        User saved = userRepository.save(entity);
        log.info("User updated with id {}", saved.getId());
        return userConverter.convertEntityToResponse(saved);
    }
}
