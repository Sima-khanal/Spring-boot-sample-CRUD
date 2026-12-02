package com.example.CRUDSpringBootDemo.controller;

import com.example.CRUDSpringBootDemo.dto.request.UserCreateRequest;
import com.example.CRUDSpringBootDemo.entity.User;
import com.example.CRUDSpringBootDemo.repository.UserRepository;
import com.example.CRUDSpringBootDemo.validation.UserCreateValidation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final UserCreateValidation userCreateValidation;

    public UserController(UserRepository userRepository, UserCreateValidation userCreateValidation) {
        this.userRepository = userRepository;
        this.userCreateValidation = userCreateValidation;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@RequestBody User user) {
        validate(user);

        if (userRepository.existsByEmailIgnoreCase(user.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists"
            );
        }

        User newUser = new User();
        newUser.setFirstName(user.getFirstName().trim());
        newUser.setLastName(user.getLastName().trim());
        newUser.setEmail(user.getEmail().trim().toLowerCase());
        return userRepository.save(newUser);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAllByDeletedIsNull();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable UUID id) {
        return userRepository.findById(id)
                .filter(user -> user.getDeleted() == null)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with id " + id
                ));
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable UUID id, @RequestBody User request) {
        validate(request);

        User existingUser = userRepository.findById(id)
                .filter(user -> user.getDeleted() == null)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with id " + id
                ));

        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists"
            );
        }

        existingUser.setFirstName(request.getFirstName().trim());
        existingUser.setLastName(request.getLastName().trim());
        existingUser.setEmail(email);

        return userRepository.save(existingUser);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable UUID id) {
        User user = userRepository.findById(id)
                .filter(existingUser -> existingUser.getDeleted() == null)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with id " + id
                ));

        user.setDeleted(LocalDateTime.now());
        userRepository.save(user);
    }

    private void validate(User user) {
        userCreateValidation.validate(user == null ? null : new UserCreateRequest(
                user.getFirstName(), user.getLastName(), user.getEmail()
        ));
    }
}