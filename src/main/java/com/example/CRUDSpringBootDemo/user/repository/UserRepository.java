package com.example.CRUDSpringBootDemo.user.repository;

import com.example.CRUDSpringBootDemo.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * UserRepository - data access for User entities.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */

public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Checks whether a user with the given email already exists (case-insensitive).
     *
     * @param email the email to look for
     * @return true if a user with this email exists, false otherwise
     */

    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, UUID id);
}
