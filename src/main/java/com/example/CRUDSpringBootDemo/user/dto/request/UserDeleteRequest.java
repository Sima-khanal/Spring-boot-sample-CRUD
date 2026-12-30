package com.example.CRUDSpringBootDemo.user.dto.request;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/**
 * UserDeleteRequest - request payload for deleting a user. The id is sent in the request body,
 * the same way as for update. The validation rule is an annotation on the field (checked before
 * the controller method runs); the {@code message} is the NAME of an entry in {@code CRUDExceptions}.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 30, 2026
 * @version 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UserDeleteRequest {
    @NotNull(message = "USER_ID_IS_NULL")
    private UUID id;
}
