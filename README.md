![GitHub Workflow Status](https://img.shields.io/github/workflow/status/yourusername/aws-api-gateway-client/Build%20and%20Test)
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.0-green)
![AWS SDK](https://img.shields.io/badge/AWS%20SDK-2.x-blue)
![License](https://img.shields.io/badge/license-MIT-brightgreen)
![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg)

<div align="center">
  <h1>AWS API Gateway Client</h1>
  <p><strong>Secure Java application to interact with AWS API Gateway</strong></p>
  <p>A robust Spring Boot application with API key authentication and AWS SDK integration</p>
  
  <p>
    <a href="#-features">Features</a> •
    <a href="#-setup-instructions">Setup</a> •
    <a href="#-api-documentation">API</a> •
    <a href="#-examples">Examples</a> •
    <a href="#-contributing">Contributing</a>
  </p>
</div>

## 🌟 Overview

This project demonstrates how to build a secure API for interacting with AWS API Gateway using Java and Spring Boot. It provides endpoints to check gateway information, list deployments, and perform API health checks, all protected by API key authentication.
- [Project Architecture](#-project-architecture)
- [Setup Instructions](#-setup-instructions)
- [Configuration](#-configuration)
- [API Documentation](#-api-documentation)
- [Authentication](#-authentication)
- [Examples](#-examples)
- [Building and Testing](#-building-and-testing)
- [Contributing](#-contributing)
- [License](#-license)

## ✨ Features

- API key-based authentication
- Integration with AWS SDK for Java (v2)
- Health check endpoint
- API Gateway information retrieval
- Deployment listing capability
- Spring Security integration
- Proper error handling

## 🔧 System Requirements

- Java 17 or higher
- Maven 3.6+
- AWS Account with API Gateway setup
- AWS CLI configured with appropriate permissions

## 🏗️ Project Architecture

The project follows a standard Spring Boot application structure:

```
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/awsapigateway/
│   │   │       ├── config/          # Configuration classes
│   │   │       ├── controller/      # API endpoints
│   │   │       ├── model/           # Data models
│   │   │       ├── security/        # Security components
│   │   │       └── Application.java # Main application class
│   │   └── resources/
│   │       └── application.properties # Application settings
│   └── test/
├── pom.xml        # Maven configuration
├── .gitignore     # Git ignore file
└── README.md      # This file
```

## 🚀 Setup Instructions

1. **Clone the repository**

   ```bash
   git clone https://github.com/yourusername/aws-api-gateway-client.git
   cd aws-api-gateway-client
   ```

2. **Configure environment variables**

   Create a `.env` file in the project root (or set these in your environment):

   ```
   API_KEY=your_api_key_here
   API_GATEWAY_ID=your_api_gateway_id_here
   AWS_REGION=us-east-1
   ```

3. **Build the project**

   ```bash
   mvn clean install
   ```

4. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

## ⚙️ Configuration

The application can be configured through the `application.properties` file or environment variables:

| Property | Environment Variable | Default | Description |
|----------|----------------------|---------|-------------|
| `api.key.header` | - | `x-api-key` | HTTP header name for API key |
| `api.key.value` | `API_KEY` | - | API key value for authentication |
| `aws.region` | `AWS_REGION` | `us-east-1` | AWS region for API Gateway |
| `aws.api.gateway.id` | `API_GATEWAY_ID` | - | AWS API Gateway REST API ID |
| `server.port` | - | `8080` | Server port number |

## 📚 API Documentation

### Endpoints

| Method | Endpoint | Authentication | Description |
|--------|----------|----------------|-------------|
| `GET` | `/health` | None | Health check endpoint |
| `GET` | `/api/api-gateway-info` | API Key | Get information about API Gateway |
| `GET` | `/api/deployments` | API Key | List deployments for your API Gateway |

### Response Format

All endpoints return responses in this format:

```json
{
  "message": "Status message",
  "data": { ... } // Optional data object
}
```

## 🔐 Authentication

Protected endpoints require an API key in the request header:

```
x-api-key: your-api-key-here
```

The API key is defined through the `API_KEY` environment variable or `api.key.value` property.

## 📝 Examples

### Health Check

```bash
curl http://localhost:8080/health
```

Response:
```json
{
  "message": "API is healthy",
  "data": null
}
```

### Get API Gateway Info

```bash
curl http://localhost:8080/api/api-gateway-info \
  -H "x-api-key: your-api-key-here"
```

Response:
```json
{
  "message": "Successfully retrieved API Gateway information",
  "data": {
    "restApis": [
      {
        "id": "abc123def456",
        "name": "MyApiGateway",
        "description": "Sample API Gateway",
        "createdDate": "2023-01-15T10:30:00Z",
        "version": "1.0.0"
      }
    ]
  }
}
```

### List Deployments

```bash
curl http://localhost:8080/api/deployments \
  -H "x-api-key: your-api-key-here"
```

Response:
```json
{
  "message": "Successfully retrieved deployments",
  "data": {
    "deployments": [
      {
        "id": "abc123",
        "description": "Production deployment",
        "createdDate": "2023-01-20T14:15:00Z"
      },
      {
        "id": "def456",
        "description": "Staging deployment",
        "createdDate": "2023-01-19T09:45:00Z"
      }
    ]
  }
}
```

## 🛠️ Building and Testing

Build the project:

```bash
mvn clean package
```

Run tests:

```bash
mvn test
```

Run the application from the built JAR:

```bash
java -jar target/aws-api-gateway-client-0.0.1-SNAPSHOT.jar
```

## 👥 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.
