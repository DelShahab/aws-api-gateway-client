package com.example.awsapigateway.model;

import java.util.Map;

/**
 * Standard response model for all API endpoints.
 * Provides a consistent structure for API responses with a message and optional data payload.
 */
public class ApiResponse {
    private String message;
    private Map<String, Object> data;
    
    /**
     * Default constructor for ApiResponse.
     * Used for deserialization or when creating a response object without parameters.
     */
    public ApiResponse() {
    }
    
    /**
     * Creates an ApiResponse with both a message and data payload.
     *
     * @param message A descriptive message about the response status or result
     * @param data A map containing response data to be returned to the client
     */
    public ApiResponse(String message, Map<String, Object> data) {
        this.message = message;
        this.data = data;
    }
    
    /**
     * Creates an ApiResponse with only a message and no data payload.
     * Typically used for simple status responses or error messages.
     *
     * @param message A descriptive message about the response status or result
     */
    public ApiResponse(String message) {
        this.message = message;
        this.data = null;
    }

    /**
     * Gets the response message.
     *
     * @return The message describing the status or result
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the response message.
     *
     * @param message The message describing the status or result
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Gets the response data payload.
     *
     * @return A map containing the response data, or null if there is no data
     */
    public Map<String, Object> getData() {
        return data;
    }

    /**
     * Sets the response data payload.
     *
     * @param data A map containing the response data
     */
    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}
