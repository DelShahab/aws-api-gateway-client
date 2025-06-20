package com.example.awsapigateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for AWS API Gateway Client application.
 * 
 * This Spring Boot application provides a secure API interface with AWS API Gateway using
 * the AWS SDK for Java v2. It demonstrates best practices for:
 * <ul>
 *   <li>API key-based authentication with Spring Security</li>
 *   <li>AWS API Gateway service integration</li>
 *   <li>Structured API responses</li>
 *   <li>Proper error handling</li>
 *   <li>Configuration via environment variables</li>
 * </ul>
 * 
 * The application exposes both secured and unsecured endpoints:
 * <ul>
 *   <li>/health - Unsecured health check endpoint</li>
 *   <li>/api/api-gateway-info - Secured endpoint for API Gateway information</li>
 *   <li>/api/deployments - Secured endpoint for listing deployments</li>
 * </ul>
 * 
 * @see com.example.awsapigateway.controller.ApiGatewayController
 * @see com.example.awsapigateway.config.SecurityConfig
 * @see com.example.awsapigateway.config.AwsConfig
 */
@SpringBootApplication
public class AwsApiGatewayClientApplication {
    private static final Logger logger = LoggerFactory.getLogger(AwsApiGatewayClientApplication.class);
    
    /**
     * Main method that starts the Spring Boot application.
     * 
     * @param args Command line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(AwsApiGatewayClientApplication.class, args);
        logger.info("AWS API Gateway Client is running!");
    }
}
