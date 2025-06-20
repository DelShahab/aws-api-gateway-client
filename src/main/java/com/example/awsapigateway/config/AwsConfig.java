package com.example.awsapigateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.apigateway.ApiGatewayClient;

/**
 * AWS configuration for the application.
 * This class is responsible for configuring and providing AWS service clients
 * that are used throughout the application.
 */
@Configuration
public class AwsConfig {

    @Value("${aws.region:us-east-1}")
    private String region;

    /**
     * Creates and configures an AWS API Gateway client.
     * The client uses the DefaultCredentialsProvider, which looks for AWS credentials
     * in the following order:
     * 1. Java system properties
     * 2. Environment variables
     * 3. Web Identity Token credentials from the environment or container
     * 4. Credential profiles in ~/.aws/credentials (or other location specified by AWS_CREDENTIAL_PROFILES_FILE environment variable)
     *
     * @return A configured API Gateway client
     */
    @Bean
    public ApiGatewayClient apiGatewayClient() {
        return ApiGatewayClient.builder()
                .credentialsProvider(DefaultCredentialsProvider.create())
                .region(Region.of(region))
                .build();
    }
}
