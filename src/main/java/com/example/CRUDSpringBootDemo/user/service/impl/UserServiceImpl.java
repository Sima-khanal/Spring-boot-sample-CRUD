package com.example.CRUDSpringBootDemo.user.service.impl;

import com.example.CRUDSpringBootDemo.user.converter.UserConverter;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.entity.User;
import com.example.CRUDSpringBootDemo.core.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.user.repository.UserRepository;
import com.example.CRUDSpringBootDemo.user.validation.UserCreateValidation;
import lombok.extern.slf4j.Slf4j;
import com.example.CRUDSpringBootDemo.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    /**
     * Creates the service with its dependencies.
     *
     * @param userRepository repository for user persistence
     * @param userConverter  converter between entity and DTOs
     */

    public UserServiceImpl(UserRepository userRepository, UserConverter userConverter, UserCreateValidation userCreateValidation) {
        this.userRepository = userRepository;
        this.userConverter = userConverter;
        this.userCreateValidation = userCreateValidation;
    }

    /**
     * {@inheritDoc}
     */

    @Override
    @Transactional
    public UserResponse create(UserCreateRequest request) {
        log.info("Creating user");

        try {
            userCreateValidation.validate(request);
        } catch (CRUDException ex) {
            log.warn("Create user failed: validation error - {}", ex.getMessage());
            throw ex;
        }

        // converting also runs the level 2 (manual) validation, see UserConverter
        User entity = userConverter.convertRequestToEntityForInsert(request);
        User saved = userRepository.save(entity);
        log.info("User saved with id {}", saved.getId());
        return userConverter.convertEntityToResponse(saved);
    }
}
