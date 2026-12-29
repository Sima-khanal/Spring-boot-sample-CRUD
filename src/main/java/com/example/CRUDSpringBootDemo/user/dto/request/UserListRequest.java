package com.example.CRUDSpringBootDemo.user.dto.request;

import com.example.CRUDSpringBootDemo.core.validation.ValidationGroups;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * UserListRequest - request payload for the user list API.
 * <p>
 * Holds the paging details today; filters and conditions (for example a name or email filter)
 * can be added here later without changing the method signatures. Missing fields use the defaults
 * (page 0, size 10). The validation rules are annotations on the fields; each {@code message} is
 * the NAME of an entry in {@code CRUDExceptions}.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 29, 2026
 * @version 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserListRequest {

    @Min(value = 0, message = "INVALID_PAGE_NUMBER", groups = ValidationGroups.List.class)
    private int page = 0;

    @Min(value = 1, message = "INVALID_PAGE_SIZE", groups = ValidationGroups.List.class)
    @Max(value = 100, message = "INVALID_PAGE_SIZE", groups = ValidationGroups.List.class)
    private int size = 10;
}
