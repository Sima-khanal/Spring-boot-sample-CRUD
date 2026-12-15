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

        userCreateValidation.validate(request);

        User entity = userConverter.convertRequestToEntityForInsert(request);

        checkUniqueEmail(entity.getEmail());

        User saved = userRepository.save(entity);
        return userConverter.convertEntityToResponse(saved);
    }

    private void checkUniqueEmail(String email) {
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
    }
}
