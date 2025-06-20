package com.example.awsapigateway.config;

import com.example.awsapigateway.security.ApiKeyAuthFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security configuration for the application.
 * Configures API key authentication for protected endpoints and allows public access to health endpoint.
 * Uses Spring Security 6.x style configuration with security matchers and lambda expressions.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${api.key.header:x-api-key}")
    private String apiKeyHeader;

    @Value("${api.key.value}")
    private String apiKeyValue;

    /**
     * Configures security for API endpoints that require authentication.
     * This filter chain applies to all URLs starting with "/api/" and requires a valid API key.
     *
     * @param http The HttpSecurity to configure
     * @return The built SecurityFilterChain
     * @throws Exception if there's an error configuring security
     */
    @Bean
    @Order(1)
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        ApiKeyAuthFilter filter = new ApiKeyAuthFilter(apiKeyHeader);
        
        filter.setAuthenticationManager(authentication -> {
            String principal = (String) authentication.getPrincipal();
            if (!apiKeyValue.equals(principal)) {
                throw new BadCredentialsException("Invalid API Key");
            }
            authentication.setAuthenticated(true);
            return authentication;
        });

        http
            .securityMatcher("/api/**")
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
            .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated());
            
        return http.build();
    }
    
    /**
     * Configures security for public endpoints that don't require authentication.
     * This filter chain applies to the health check endpoint which is publicly accessible.
     *
     * @param http The HttpSecurity to configure
     * @return The built SecurityFilterChain
     * @throws Exception if there's an error configuring security
     */
    @Bean
    public SecurityFilterChain webFilterChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/health")
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll());
            
        return http.build();
    }
}
