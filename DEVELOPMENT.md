# Microservices Development Guide

## Quick Start

### 1. Build a Service
```bash
cd product-service
mvn clean package
```

### 2. Run Service Locally
```bash
cd product-service
mvn spring-boot:run
```

The service will start on `http://localhost:8080`

### 3. Access Database Console (Development)
```
http://localhost:8080/h2-console
```

## Project Architecture

### Layered Architecture

```
┌─────────────────────────────────────┐
│     REST API Layer (Controller)     │
├─────────────────────────────────────┤
│     Business Logic (Service)        │
├─────────────────────────────────────┤
│     Data Access (Repository)        │
├─────────────────────────────────────┤
│     Database (JPA/Hibernate)        │
└─────────────────────────────────────┘
```

### Key Components

- **Controller**: Handles HTTP requests and responses
- **Service**: Implements business logic and orchestrates operations
- **Repository**: Abstracts database access using Spring Data JPA
- **Model/Entity**: Represents database tables
- **DTO**: Data Transfer Object for API responses
- **Exception Handler**: Centralized error handling

## Adding a New Feature

### 1. Create Entity
```java
@Entity
@Table(name = "products")
public class Product {
    // fields...
}
```

### 2. Create Repository
```java
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // custom queries...
}
```

### 3. Create Service
```java
@Service
public class ProductService {
    // business logic...
}
```

### 4. Create Controller
```java
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    // endpoints...
}
```

## Common Commands

| Command | Purpose |
|---------|---------|
| `mvn clean` | Remove build artifacts |
| `mvn compile` | Compile source code |
| `mvn test` | Run unit tests |
| `mvn package` | Create JAR file |
| `mvn spring-boot:run` | Run application |
| `docker-compose up -d` | Start services |
| `docker-compose down` | Stop services |

## Troubleshooting

### Port Already in Use
```bash
# Kill process on port 8080
lsof -ti:8080 | xargs kill -9
```

### Database Connection Error
- Check MySQL is running
- Verify credentials in application-prod.yml
- Check database exists

### Build Failure
```bash
mvn clean install -U
```

## References

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Maven Documentation](https://maven.apache.org/)
- [Docker Documentation](https://docs.docker.com/)
