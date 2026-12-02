package com.example.CRUDSpringBootDemo.service.impl;

import com.example.CRUDSpringBootDemo.converter.UserConverter;
import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.entity.User;
import com.example.CRUDSpringBootDemo.exception.DuplicateEmailException;
import com.example.CRUDSpringBootDemo.repository.UserRepository;
import com.example.CRUDSpringBootDemo.service.UserService;
import com.example.CRUDSpringBootDemo.validation.UserCreateValidation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserCreateValidation userCreateValidation;
    private final UserConverter userConverter;

    public UserServiceImpl(UserRepository userRepository,
                           UserCreateValidation userCreateValidation,
                           UserConverter userConverter) {
        this.userRepository = userRepository;
        this.userCreateValidation = userCreateValidation;
        this.userConverter = userConverter;
    }

    @Override
    @Transactional
    public UserResponse create(UserCreateRequest request) {
        // 1. Validate fields (throws ValidationException if anything is wrong)
        userCreateValidation.validate(request);

        // 2. Convert request -> entity
        User entity = userConverter.convertRequestToEntityForInsert(request);

        // 3. Email must not already exist (throws DuplicateEmailException)
        checkUniqueEmail(entity.getEmail());

        // 4. Save and convert entity -> response
        User saved = userRepository.save(entity);
        return userConverter.convertEntityToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAll() {
        return userConverter.convertEntityListToResponseList(userRepository.findAllByDeletedIsNull());
    }

    private void checkUniqueEmail(String email) {
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
    }
}