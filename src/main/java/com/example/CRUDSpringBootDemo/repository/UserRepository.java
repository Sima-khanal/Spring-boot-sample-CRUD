package com.example.CRUDSpringBootDemo.repository;

import com.example.CRUDSpringBootDemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByEmailIgnoreCase(String email);

}
