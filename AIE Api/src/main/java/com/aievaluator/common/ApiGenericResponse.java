package com.aievaluator.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A generic API response wrapper that can be used for both success and failure scenarios.
 * 
 * @param <T> the type of the response data
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiGenericResponse<T> {
    
    /**
     * Indicates whether the API call was successful or not.
     */
    private boolean success;
    
    /**
     * The response data of the API call.
     */
    private T data;
    
    /**
     * The message associated with the API response.
     */
    private String message;
    
    /**
     * Creates a successful API response.
     * 
     * @param <T>     the type of the response data
     * @param data    the response data
     * @param message the success message
     * @return an {@link ApiGenericResponse} representing a successful response
     */
    public static <T> ApiGenericResponse<T> success(T data, String message) {
        return ApiGenericResponse.<T>builder()
                .success(true)
                .data(data)
                .message(message)
                .build();
    }
    
    /**
     * Creates a failed API response.
     * 
     * @param <T>     the type of the response data
     * @param message the failure message
     * @return an {@link ApiGenericResponse} representing a failed response
     */
    public static <T> ApiGenericResponse<T> failure(String message) {
        return ApiGenericResponse.<T>builder()
                .success(false)
                .data(null)
                .message(message)
                .build();
    }
}
