package com.example.CRUDSpringBootDemo.user.service.impl;

import com.example.CRUDSpringBootDemo.user.converter.UserConverter;
import com.example.CRUDSpringBootDemo.user.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.user.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.user.entity.User;
import com.example.CRUDSpringBootDemo.core.exceptions.CRUDException;
import com.example.CRUDSpringBootDemo.core.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.user.repository.UserRepository;
import com.example.CRUDSpringBootDemo.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.CRUDSpringBootDemo.core.exceptions.HelperUtils;

/**
 * UserServiceImpl - default implementation of UserService.
 * Validation happens in layers: level 1 is Spring (annotations on UserCreateRequest, before the controller
 * method runs); level 2 is the manual validation inside UserConverter, run before anything is queried
 * or stored; business validation that needs the repository (the unique email check) is done here.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserConverter userConverter;

    /**
     * Creates the service with its dependencies.
     *
     * @param userRepository repository for user persistence
     * @param userConverter  converter between entity and DTOs
     */

    public UserServiceImpl(UserRepository userRepository, UserConverter userConverter) {
        this.userRepository = userRepository;
        this.userConverter = userConverter;
    }

    /**
     * {@inheritDoc}
     */

    @Override
    @Transactional
    public UserResponse create(UserCreateRequest request) {
        // converting also runs the level 2 (manual) validation, see UserConverter
        User entity = userConverter.convertRequestToEntityForInsert(request);

        // business validation: needs the repository
        checkUniqueEmail(entity.getEmail());

        User saved = userRepository.save(entity);
        return userConverter.convertEntityToResponse(saved);
    }

    /**
     * Business validation (needs the repository): ensures no existing user already uses the given email.
     *
     * @param email the email to check
     * @throws CRUDException with status 409 if the email is already in use
     */

    private void checkUniqueEmail(String email) {
        if (userRepository.existsByEmailIgnoreCase(email)) {
            HelperUtils.throwException(CRUDExceptions.EMAIL_ALREADY_EXISTS);
        }
    }
}
