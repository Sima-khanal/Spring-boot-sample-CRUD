package com.example.CRUDSpringBootDemo.repository;

import com.example.CRUDSpringBootDemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, UUID id);

    List<User> findAllByDeletedIsNull();

    Optional<User> findByIdAndDeletedIsNull(UUID id);

}