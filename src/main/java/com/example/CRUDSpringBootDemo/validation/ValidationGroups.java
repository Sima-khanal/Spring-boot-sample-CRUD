package com.example.CRUDSpringBootDemo.validation;

/**
 * ValidationGroups - marker interfaces that say which validation rules apply to which operation.
 * A rule written with {@code groups = ValidationGroups.Create.class} runs only when the controller
 * uses {@code @Validated(ValidationGroups.Create.class)}.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 21, 2026
 * @version 1.0.0
 */
public interface ValidationGroups {

    /**
     * Rules that apply when creating a record.
     */
    interface Create {
    }
}
