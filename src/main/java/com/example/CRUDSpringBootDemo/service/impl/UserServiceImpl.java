package com.example.CRUDSpringBootDemo.service.impl;

import com.example.CRUDSpringBootDemo.converter.UserConverter;
import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.entity.User;
import com.example.CRUDSpringBootDemo.exceptions.DuplicateEmailException;
import com.example.CRUDSpringBootDemo.repository.UserRepository;
import com.example.CRUDSpringBootDemo.service.UserService;
import com.example.CRUDSpringBootDemo.validation.UserCreateValidation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * UserServiceImpl - default implementation of UserService.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserCreateValidation userCreateValidation;
    private final UserConverter userConverter;

    /**
     * Creates the service with its dependencies.
     *
     * @param userRepository       repository for user persistence
     * @param userCreateValidation validator for create requests
     * @param userConverter        converter between entity and DTOs
     */

    public UserServiceImpl(UserRepository userRepository,
                           UserCreateValidation userCreateValidation,
                           UserConverter userConverter) {
        this.userRepository = userRepository;
        this.userCreateValidation = userCreateValidation;
        this.userConverter = userConverter;
    }

    /**
     * {@inheritDoc}
     */

    @Override
    @Transactional
    public UserResponse create(UserCreateRequest request) {

        userCreateValidation.validate(request);

        User entity = userConverter.convertRequestToEntityForInsert(request);

        checkUniqueEmail(entity.getEmail());

        User saved = userRepository.save(entity);
        return userConverter.convertEntityToResponse(saved);
    }

    /**
     * Ensures no existing user already uses the given email.
     *
     * @param email the email to check
     * @throws DuplicateEmailException if the email is already in use
     */

    private void checkUniqueEmail(String email) {
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
    }
}
