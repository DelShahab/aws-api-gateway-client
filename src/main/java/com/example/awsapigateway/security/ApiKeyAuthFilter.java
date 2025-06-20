package com.example.awsapigateway.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.authentication.preauth.AbstractPreAuthenticatedProcessingFilter;

/**
 * Custom security filter for API Key authentication.
 * This filter extracts an API key from a specified HTTP header and uses it
 * for authentication. It integrates with Spring Security's pre-authentication
 * framework to validate the API key before allowing access to protected resources.
 */
public class ApiKeyAuthFilter extends AbstractPreAuthenticatedProcessingFilter {

    private final String headerName;

    /**
     * Creates a new API Key authentication filter.
     *
     * @param headerName The name of the HTTP header that contains the API key
     */
    public ApiKeyAuthFilter(String headerName) {
        this.headerName = headerName;
    }

    /**
     * Extracts the API key from the specified HTTP header.
     * This key will be used as the principal for authentication.
     *
     * @param request The HTTP request containing the API key header
     * @return The API key from the header, or null if not present
     */
    @Override
    protected Object getPreAuthenticatedPrincipal(HttpServletRequest request) {
        return request.getHeader(headerName);
    }

    /**
     * Returns a placeholder for credentials since API key authentication
     * doesn't use a separate credential.
     *
     * @param request The HTTP request
     * @return A fixed placeholder value
     */
    @Override
    protected Object getPreAuthenticatedCredentials(HttpServletRequest request) {
        return "N/A"; // No credentials needed for API key authentication
    }
}
