package com.example.awsapigateway.controller;

import com.example.awsapigateway.model.ApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import software.amazon.awssdk.services.apigateway.ApiGatewayClient;
import software.amazon.awssdk.services.apigateway.model.GetDeploymentsRequest;
import software.amazon.awssdk.services.apigateway.model.GetRestApisRequest;

import java.util.HashMap;
import java.util.Map;

/**
 * REST controller for AWS API Gateway operations.
 * This controller provides endpoints for checking the health of the API,
 * retrieving information about AWS API Gateway resources, and listing deployments.
 */
@RestController
public class ApiGatewayController {

    private final ApiGatewayClient apiGatewayClient;
    
    @Value("${aws.api.gateway.id}")
    private String apiGatewayId;

    /**
     * Constructor for ApiGatewayController.
     * 
     * @param apiGatewayClient The AWS API Gateway client used to interact with the AWS API Gateway service.
     */
    public ApiGatewayController(ApiGatewayClient apiGatewayClient) {
        this.apiGatewayClient = apiGatewayClient;
    }

    /**
     * Simple health check endpoint that does not require authentication.
     * Used to verify that the service is up and running.
     *
     * @return ResponseEntity containing a success message
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse> healthCheck() {
        return ResponseEntity.ok(new ApiResponse("API is healthy"));
    }

    /**
     * Retrieves information about all API Gateways available to the authenticated user.
     * This endpoint requires API key authentication.
     *
     * @return ResponseEntity containing API Gateway information or an error message
     */
    @GetMapping("/api/api-gateway-info")
    public ResponseEntity<ApiResponse> getApiGatewayInfo() {
        try {
            var result = apiGatewayClient.getRestApis(GetRestApisRequest.builder().build());
            
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("restApis", result.items());
            
            return ResponseEntity.ok(
                new ApiResponse("Successfully retrieved API Gateway information", responseData)
            );
        } catch (Exception e) {
            return ResponseEntity
                .internalServerError()
                .body(new ApiResponse("Error retrieving API Gateway information: " + e.getMessage()));
        }
    }

    /**
     * Lists all deployments for a specific API Gateway identified by the configured API_GATEWAY_ID.
     * This endpoint requires API key authentication.
     *
     * @return ResponseEntity containing deployment information or an error message
     */
    @GetMapping("/api/deployments")
    public ResponseEntity<ApiResponse> listDeployments() {
        try {
            var request = GetDeploymentsRequest.builder()
                .restApiId(apiGatewayId)
                .build();
                
            var result = apiGatewayClient.getDeployments(request);
            
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("deployments", result.items());
            
            return ResponseEntity.ok(
                new ApiResponse("Successfully retrieved deployments", responseData)
            );
        } catch (Exception e) {
            return ResponseEntity
                .internalServerError()
                .body(new ApiResponse("Error retrieving deployments: " + e.getMessage()));
        }
    }
}
