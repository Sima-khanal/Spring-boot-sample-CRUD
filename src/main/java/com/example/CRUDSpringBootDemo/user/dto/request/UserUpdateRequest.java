package com.example.CRUDSpringBootDemo.user.dto.request;

import com.example.CRUDSpringBootDemo.core.validation.ValidationGroups;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/**
 * UserUpdateRequest - request payload for updating a user.
 * <p>
 * The validation rules are written as annotations on the fields and run before the controller
 * method (see {@code @Validated} in UserController). Each {@code message} is the NAME of an entry
 * in {@code CRUDExceptions}; GlobalExceptionHandler turns it into the readable message and code,
 * so the messages and codes stay in one place.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 24, 2026
 * @version 1.0.0
 */


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRequest {

    @NotNull(message = "USER_ID_IS_NULL", groups = ValidationGroups.Update.class)
    private UUID id;

    @NotBlank(message = "FIRST_NAME_IS_NULL_OR_EMPTY", groups = ValidationGroups.Update.class)
    @Size(max = 50, message = "FIRST_NAME_TOO_LONG", groups = ValidationGroups.Update.class)
    private String firstName;

    @NotBlank(message = "LAST_NAME_IS_NULL_OR_EMPTY", groups = ValidationGroups.Update.class)
    @Size(max = 50, message = "LAST_NAME_TOO_LONG", groups = ValidationGroups.Update.class)
    private String lastName;

    @NotBlank(message = "EMAIL_IS_NULL_OR_EMPTY", groups = ValidationGroups.Update.class)
    @Pattern(regexp = "^\\s*(|[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})\\s*$",
            message = "INVALID_EMAIL_FORMAT", groups = ValidationGroups.Update.class)
    private String email;
}
