package com.example.CRUDSpringBootDemo.user.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * UserDto - the user data returned by the list API. The User entity is converted into this class
 * (see UserConverter), so the entity itself is never exposed through the API.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 29, 2026
 * @version 1.0.0
 */
@Getter
@Setter
public class UserDto {

    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDateTime created;
    private LocalDateTime modified;
}
