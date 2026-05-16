# Microservices Platform

A collection of production-ready Spring Boot microservices with layered architecture, REST APIs, database integration, and containerization.

## Project Structure

```
copilot-microservices/
├── product-service/                # Product microservice
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/microservice/product/
│   │   │   │   ├── controller/     # REST Controllers
│   │   │   │   ├── service/        # Business Logic
│   │   │   │   ├── repository/     # Data Access
│   │   │   │   ├── model/          # JPA Entities
│   │   │   │   ├── dto/            # Data Transfer Objects
│   │   │   │   ├── config/         # Spring Configuration
│   │   │   │   ├── exception/      # Custom Exceptions & Handlers
│   │   │   │   └── ProductServiceApplication.java
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml                     # Maven configuration
│   ├── Dockerfile                  # Docker image
│   └── docker-compose.yml          # Docker services
└── README.md

```

## Features

- **Spring Boot 3.2** - Latest stable version
- **Spring Data JPA** - ORM and database access
- **REST API** - Complete CRUD operations
- **Exception Handling** - Global exception handler
- **Layered Architecture** - Controller → Service → Repository
- **Data Transfer Objects** - Separation of entities and API responses
- **Configuration Management** - YAML-based configuration
- **Docker Support** - Containerization with Docker & Docker Compose
- **Testing** - Unit tests with JUnit 5 and Mockito
- **Actuator** - Health checks and metrics

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker & Docker Compose (optional)
- MySQL 8.0 (for production)

## Build & Run

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Docker & Docker Compose (optional)

### Option 1: Build the Project

```bash
mvn clean package
```

This creates `target/spring-microservice-1.0.0.jar`

### Option 2: Run with Maven (Development)

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Option 3: Run the JAR Directly

```bash
java -jar target/spring-microservice-1.0.0.jar
```

### Option 4: Run with Docker Compose (Production)

```bash
docker-compose up -d
```

This will start:
- Spring application on `http://localhost:8080`
- MySQL database on `localhost:3306`

To stop:
```bash
docker-compose down
```

### Run Tests

```bash
mvn test
```

### Access the Service

Once running, access the service at:

- **API Base URL**: `http://localhost:8080/api/v1/users`
- **Health Check**: `http://localhost:8080/actuator/health`
- **Metrics**: `http://localhost:8080/actuator/metrics`
- **H2 Console** (development only): `http://localhost:8080/h2-console`

### Stop the Service

- **Maven/JAR**: Press `Ctrl+C` in terminal
- **Docker**: `docker-compose down`

## API Endpoints

### User Management

- **GET** `/api/v1/users` - Get all users
- **GET** `/api/v1/users/{id}` - Get user by ID
- **GET** `/api/v1/users/email/{email}` - Get user by email
- **POST** `/api/v1/users` - Create new user
- **PUT** `/api/v1/users/{id}` - Update user
- **DELETE** `/api/v1/users/{id}` - Delete user
- **GET** `/api/v1/users/health` - Health check

### Health & Monitoring

- **GET** `/actuator/health` - Application health
- **GET** `/actuator/metrics` - Application metrics
- **GET** `/actuator/info` - Application info

## Configuration

### application.yml (Development)
- Uses H2 in-memory database
- Hibernate DDL auto-update enabled
- Debug logging

### application-prod.yml (Production)
- Uses MySQL database
- Hibernate DDL validate
- Reduced logging

### Environment Variables

```bash
SPRING_PROFILES_ACTIVE=prod
DB_PASSWORD=your_password
```

## Example API Usage

### Create User

**bash:**
```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "password": "secure_password"
  }'
```

**PowerShell:**
```powershell
$body = @{
    email = "john@example.com"
    firstName = "John"
    lastName = "Doe"
    password = "secure_password"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8080/api/v1/users" `
  -Method POST `
  -Headers @{"Content-Type"="application/json"} `
  -Body $body
```

### Get All Users
```bash
curl http://localhost:8080/api/v1/users
```

### Get User by ID
```bash
curl http://localhost:8080/api/v1/users/1
```

### Get User by Email
```bash
curl http://localhost:8080/api/v1/users/email/john@example.com
```

### Update User

**bash:**
```bash
curl -X PUT http://localhost:8080/api/v1/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Smith",
    "password": "new_password"
  }'
```

**PowerShell:**
```powershell
$body = @{
    firstName = "Jane"
    lastName = "Smith"
    password = "new_password"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8080/api/v1/users/1" `
  -Method PUT `
  -Headers @{"Content-Type"="application/json"} `
  -Body $body
```

### Delete User
```bash
curl -X DELETE http://localhost:8080/api/v1/users/1
```

### Check Application Health
```bash
curl http://localhost:8080/actuator/health
```

## Testing

The project includes unit tests for the service layer.

```bash
mvn test
```

## Security Considerations

- **Password Encryption**: Currently passwords are stored as-is. Implement BCrypt or similar in production.
- **Input Validation**: Add @Valid annotations and validation rules.
- **CORS Configuration**: Configure CORS for your frontend domain.
- **Authentication**: Implement Spring Security with JWT or OAuth2.
- **Database**: Use connection pooling (HikariCP) in production.

## Next Steps

1. Add Spring Security for authentication/authorization
2. Implement API documentation with Springdoc OpenAPI (Swagger)
3. Add database migration using Flyway or Liquibase
4. Configure logging with ELK Stack or similar
5. Add caching with Redis
6. Implement service-to-service communication
7. Add monitoring and alerts
8. Set up CI/CD pipeline

## License

MIT License

## Contact

For questions or issues, please create an issue in the repository.
