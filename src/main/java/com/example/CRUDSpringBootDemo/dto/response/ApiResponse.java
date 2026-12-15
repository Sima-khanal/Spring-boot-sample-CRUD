package com.example.CRUDSpringBootDemo.dto.response;
public class ApiResponse<T> {

    public static final String SUCCESS = "SUCCESS";
    public static final String FAILURE = "FAILURE";

    private String status;
    private T data;
    private String message;

    public ApiResponse() {
    }

    public ApiResponse(String status, T data, String message) {
        this.status = status;
        this.data = data;
        this.message = message;
    }

    // Shortcuts so you can write ApiResponse.success(user, "Created")
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(SUCCESS, data, message);
    }

    public static <T> ApiResponse<T> failure(T data, String message) {
        return new ApiResponse<>(FAILURE, data, message);
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}