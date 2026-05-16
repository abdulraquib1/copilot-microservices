# Order Service - Development Guide

## Prerequisites

- **Java**: JDK 17 or higher
- **Maven**: 3.8.0 or higher
- **Docker** (optional): For containerization
- **IDE**: VS Code, IntelliJ IDEA, or Eclipse

## Environment Setup

### 1. Install Java 17

**Windows**:
```powershell
# Using chocolatey
choco install openjdk17

# Or download from: https://www.oracle.com/java/technologies/downloads/
```

**macOS**:
```bash
brew install openjdk@17
```

**Linux**:
```bash
sudo apt-get install openjdk-17-jdk
```

### 2. Install Maven

**Windows**:
```powershell
choco install maven
```

**macOS**:
```bash
brew install maven
```

**Linux**:
```bash
sudo apt-get install maven
```

### 3. Verify Installation

```bash
java -version
mvn -version
```

## Development Workflow

### Build the Project

```bash
cd order-service
mvn clean package
```

### Run the Application

**Development (H2 Database)**:
```bash
mvn spring-boot:run
```

**With Specific Profile**:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

### Access the Application

- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **API Docs**: http://localhost:8081/v3/api-docs
- **Health Check**: http://localhost:8081/actuator/health
- **H2 Console**: http://localhost:8081/h2-console

### Run Tests

```bash
# All tests
mvn test

# Specific test class
mvn test -Dtest=OrderServiceTest

# With coverage
mvn clean test jacoco:report
```

### Create Docker Image

```bash
# Build JAR
mvn clean package

# Build Docker image
docker build -t order-service:1.0.0 .

# Run container
docker run -p 8081:8081 order-service:1.0.0
```

### Docker Compose

```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f order-service

# Stop services
docker-compose down
```

## Database

### H2 (Development)

- **URL**: jdbc:h2:mem:orderdb
- **Console**: http://localhost:8081/h2-console
- **Username**: sa
- **Password**: (empty)
- **Auto-init**: Yes (ddl-auto: update)

### MySQL (Production)

- **URL**: jdbc:mysql://localhost:3306/orderdb
- **Username**: root (default)
- **Password**: root (default)
- **Port**: 3306
- **DDL Mode**: validate (no auto-create in prod)

#### MySQL Setup

```bash
# Create database
mysql -u root -p
CREATE DATABASE orderdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'order_user'@'localhost' IDENTIFIED BY 'order_pass';
GRANT ALL PRIVILEGES ON orderdb.* TO 'order_user'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```

## API Endpoints

### Base URL
```
http://localhost:8081/api/v1/orders
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/` | Create new order |
| GET | `/{id}` | Get order by ID |
| GET | `/number/{orderNumber}` | Get order by order number |
| GET | `/` | Get all orders |
| GET | `/customer/{email}` | Get orders by customer email |
| PUT | `/{id}` | Update order |
| PATCH | `/{id}/status` | Update order status |
| DELETE | `/{id}` | Delete order |

### Example Requests

**Create Order**:
```bash
curl -X POST http://localhost:8081/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "customerEmail": "john@example.com",
    "totalAmount": 99.99,
    "notes": "Sample order"
  }'
```

**Get Order**:
```bash
curl http://localhost:8081/api/v1/orders/1
```

**Update Order Status**:
```bash
curl -X PATCH http://localhost:8081/api/v1/orders/1/status?status=CONFIRMED
```

## Project Dependencies

### Core Dependencies
- spring-boot-starter-web: REST API support
- spring-boot-starter-data-jpa: ORM support
- h2: In-memory database
- lombok: Code generation
- springdoc-openapi: Swagger/OpenAPI documentation

### Test Dependencies
- spring-boot-starter-test: Testing framework
- junit-jupiter: Unit testing
- mockito: Mocking framework

## IDE Configuration

### VS Code

1. Install extensions:
   - Extension Pack for Java
   - Spring Boot Extension Pack

2. Create `.vscode/launch.json`:
```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "Spring Boot App",
      "request": "launch",
      "cwd": "${workspaceFolder}",
      "mainClass": "com.microservice.order.OrderServiceApplication",
      "projectName": "order-service",
      "args": "",
      "console": "integratedTerminal"
    }
  ]
}
```

### IntelliJ IDEA

1. Open project
2. Mark `src/main/java` as Sources Root
3. Mark `src/test/java` as Test Sources Root
4. Configure Run Configuration:
   - Main class: com.microservice.order.OrderServiceApplication
   - VM options: -Dspring.profiles.active=dev

## Common Issues & Solutions

### Port Already in Use
```bash
# Windows
netstat -ano | findstr :8081
taskkill /PID <PID> /F

# macOS/Linux
lsof -i :8081
kill -9 <PID>
```

### Maven Build Fails
```bash
# Clear Maven cache
mvn clean install -U

# Skip tests
mvn clean package -DskipTests
```

### H2 Console Not Accessible
- Check: application.yml has `spring.h2.console.enabled: true`
- Restart application
- Clear browser cache

## Logging Configuration

Logging levels in `application.yml`:
```yaml
logging:
  level:
    root: INFO
    com.microservice.order: DEBUG
```

Log levels: TRACE < DEBUG < INFO < WARN < ERROR < FATAL

## Security Considerations

- [ ] Add Spring Security for authentication
- [ ] Implement JWT tokens
- [ ] Add request validation
- [ ] Implement rate limiting
- [ ] Use HTTPS in production
- [ ] Secure sensitive data in logs

## Performance Tips

1. **Database**: Add indexes on frequently queried columns
2. **Caching**: Implement Redis for frequently accessed data
3. **Async**: Use @Async for long-running operations
4. **Pagination**: Implement for large result sets
5. **Monitoring**: Enable actuator metrics

## Deployment

### Build for Production
```bash
mvn clean package -Pprod -DskipTests
```

### Deploy JAR
```bash
java -jar target/order-service-1.0.0.jar --spring.profiles.active=prod
```

### Deploy with Docker
```bash
docker push order-service:1.0.0
# Configure container orchestration (K8s, Docker Swarm, etc.)
```

## Useful Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [Lombok Documentation](https://projectlombok.org/)
- [Docker Documentation](https://docs.docker.com/)

## Next Steps

1. ✅ Basic project scaffolded
2. Add Spring Security & JWT authentication
3. Implement database migrations (Flyway/Liquibase)
4. Add caching layer (Redis)
5. Set up logging & monitoring (ELK, Splunk)
6. Implement inter-service communication
7. Add API rate limiting
8. Set up CI/CD pipeline
9. Containerize for production
10. Deploy to Kubernetes

## Support

For issues or questions:
1. Check the README.md
2. Review application logs
3. Verify configuration in application.yml
4. Check Spring Boot documentation
5. Review API documentation at `/swagger-ui.html`
