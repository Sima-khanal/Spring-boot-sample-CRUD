package com.example.CRUDSpringBootDemo.user.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * ApiResponse - generic wrapper for every API response (status, data, message).
 *
 * @param <T> the type of the response data
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    public static final String SUCCESS = "SUCCESS";
    public static final String FAILURE = "FAILURE";

    private String status;
    private T data;
    private String message;

    /**
     * Creates a successful response.
     * Shortcut so you can write {@code ApiResponse.success(user, "Created")}.
     *
     * @param data    the response data
     * @param message a human-readable message
     * @param <T>     the type of the response data
     * @return an ApiResponse with status {@link #SUCCESS}
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(SUCCESS, data, message);
    }

    /**
     * Creates a failure response.
     *
     * @param data    optional data describing the failure (e.g. a list of errors), may be null
     * @param message a human-readable message
     * @param <T>     the type of the response data
     * @return an ApiResponse with status {@link #FAILURE}
     */
    public static <T> ApiResponse<T> failure(T data, String message) {
        return new ApiResponse<>(FAILURE, data, message);
    }
}
