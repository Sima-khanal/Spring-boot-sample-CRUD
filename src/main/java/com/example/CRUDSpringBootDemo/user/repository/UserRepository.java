package com.example.CRUDSpringBootDemo.user.repository;

import com.example.CRUDSpringBootDemo.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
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

    /**
     * Finds one page of users that are not deleted.
     *
     * @param pageable the page number, page size and sort order
     * @return the requested page of users
     */

    Page<User> findAllByDeletedIsNull(Pageable pageable);

    /**
     * Finds a user by id, only if the user is not deleted.
     *
     * @param id the id of the user
     * @return the user, or empty if there is no user with this id or the user is deleted
     */

    Optional<User> findByIdAndDeletedIsNull(UUID id);
}
