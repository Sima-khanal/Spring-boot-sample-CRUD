package com.example.CRUDSpringBootDemo.service.impl;

import com.example.CRUDSpringBootDemo.converter.UserConverter;
import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.dto.response.UserResponse;
import com.example.CRUDSpringBootDemo.entity.User;
import com.example.CRUDSpringBootDemo.exceptions.DuplicateEmailException;
import com.example.CRUDSpringBootDemo.exceptions.UserNotFoundException;
import com.example.CRUDSpringBootDemo.repository.UserRepository;
import com.example.CRUDSpringBootDemo.service.UserService;
import com.example.CRUDSpringBootDemo.validation.UserCreateValidation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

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

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(UUID id) {
        return userConverter.convertEntityToResponse(findActiveUser(id));
    }

    @Override
    @Transactional
    public UserResponse update(UUID id, UserCreateRequest request) {
        // 1. validate
        userCreateValidation.validate(request);

        // 2. find existing (throws UserNotFoundException)
        User existing = findActiveUser(id);

        // 3. email must be unique, ignoring this same user
        String email = request.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new DuplicateEmailException(email);
        }

        // 4. copy values, save, convert
        userConverter.convertRequestToEntityForUpdate(existing, request);
        User saved = userRepository.save(existing);
        return userConverter.convertEntityToResponse(saved);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        User user = findActiveUser(id);
        user.setDeleted(LocalDateTime.now());   // soft delete
        userRepository.save(user);
    }

    // shared helper: find by id and not soft-deleted
    private User findActiveUser(UUID id) {
        return userRepository.findByIdAndDeletedIsNull(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    private void checkUniqueEmail(String email) {
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
    }
}