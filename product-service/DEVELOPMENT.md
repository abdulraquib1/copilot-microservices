# Product Service - Development Guide

This document provides guidance for developers working on the Product Service microservice.

## Development Environment Setup

### Prerequisites

- Java 17 JDK (minimum)
- Maven 3.8.0 or higher
- IDE: IntelliJ IDEA, Eclipse, or VS Code with Spring Boot extensions
- MySQL 8.0 (for local MySQL testing)
- Docker and Docker Compose (optional, for containerized development)

### Installation

1. **Install Java 17**
   - Download from https://adoptopenjdk.net/ or use your system package manager
   - Verify: `java -version`

2. **Install Maven**
   - Download from https://maven.apache.org/
   - Verify: `mvn -version`

3. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd product-service
   ```

4. **Install IDE Extensions** (Optional)
   - For VS Code: Spring Boot Extension Pack, Lombok Annotations Support
   - For IntelliJ: Spring Boot, Lombok plugins

## Building the Project

### Maven Commands

**Clean build**
```bash
mvn clean install
```

**Build without tests**
```bash
mvn clean package -DskipTests
```

**Build specific module**
```bash
mvn clean install -am -pl product-service
```

**View dependency tree**
```bash
mvn dependency:tree
```

## Running the Application

### Local Development Mode

```bash
# Using Maven
mvn spring-boot:run

# Using compiled JAR
mvn clean package
java -jar target/product-service-1.0.0.jar

# With specific port
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

### Using Docker Compose

```bash
# Build and run
docker-compose up --build

# Run in background
docker-compose up -d

# View logs
docker-compose logs -f product-service

# Stop services
docker-compose down

# Stop and remove volumes
docker-compose down -v
```

### Database Access

**H2 Console (Development)**
- URL: `http://localhost:8080/h2-console`
- Driver: `org.h2.Driver`
- JDBC URL: `jdbc:h2:mem:productdb`
- Username: `sa`
- Password: (leave empty)

**MySQL (Docker Compose)**
- Host: `localhost`
- Port: `3306`
- Database: `productdb`
- Username: `product_user`
- Password: `product_password`

Connection command:
```bash
mysql -h localhost -u product_user -p productdb
```

## Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=ProductServiceTest
```

### Run Specific Test Method
```bash
mvn test -Dtest=ProductServiceTest#testCreateProduct_Success
```

### Run with Coverage Report
```bash
mvn test jacoco:report
# Report: target/site/jacoco/index.html
```

### Debug Tests
```bash
mvn -Dmaven.surefire.debug test
```

## Code Structure

### Layered Architecture

```
Controller (REST Endpoints)
    ↓
Service (Business Logic)
    ↓
Repository (Data Access)
    ↓
Database
```

### Key Classes

- **ProductServiceApplication**: Main entry point
- **ProductController**: REST API endpoints
- **ProductService**: Business logic and calculations
- **ProductRepository**: Database queries
- **Product**: JPA entity
- **ProductDTO/CreateProductRequest**: Data transfer objects

## Adding New Features

### Adding a New Endpoint

1. **Add method to ProductService**
   ```java
   @Transactional
   public void newFeature(Long id) {
       // Business logic here
   }
   ```

2. **Add endpoint to ProductController**
   ```java
   @PostMapping("/{id}/new-feature")
   public ResponseEntity<Void> newFeature(@PathVariable Long id) {
       productService.newFeature(id);
       return ResponseEntity.ok().build();
   }
   ```

3. **Add unit test to ProductServiceTest**
   ```java
   @Test
   public void testNewFeature_Success() {
       // Arrange
       when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));
       // Act
       productService.newFeature(1L);
       // Assert
       verify(productRepository, times(1)).save(any(Product.class));
   }
   ```

### Adding a New Database Query

1. **Add method to ProductRepository**
   ```java
   @Query("SELECT p FROM Product p WHERE p.price > :price")
   List<Product> findProductsAbovePrice(@Param("price") BigDecimal price);
   ```

2. **Add method to ProductService** using the new repository method

3. **Add endpoint to ProductController** for the new functionality

4. **Add unit test** for the service method

## Logging

### Log Levels

- **ERROR**: Errors that need attention
- **WARN**: Warning conditions
- **INFO**: Informational messages
- **DEBUG**: Debug-level messages
- **TRACE**: Detailed trace information

### Using Logger

```java
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MyService {
    public void someMethod() {
        log.debug("Debug message");
        log.info("Info message");
        log.warn("Warning message");
        log.error("Error message", exception);
    }
}
```

## Configuration Management

### Development Overrides

Create `application-dev.yml` to override development settings:
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
logging:
  level:
    com.microservice.product: TRACE
```

Run with: `mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"`

### Production Deployment

Environment variables:
```bash
DB_HOST=prod-mysql.example.com
DB_PORT=3306
DB_NAME=product_production
DB_USERNAME=prod_user
DB_PASSWORD=***
SERVER_PORT=8080
```

## Debugging

### Enable Debug Logging

In `application.yml`:
```yaml
logging:
  level:
    com.microservice.product: DEBUG
```

### Using IDE Debugger

1. Set breakpoints in code
2. Run in debug mode: `mvn spring-boot:run -Drun.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=5005"`
3. Attach debugger to port 5005

### Remote Debugging

```bash
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005 -jar product-service-1.0.0.jar
```

Then attach remote debugger to port 5005.

## Dependency Management

### Add New Dependency

1. Add to `pom.xml`:
   ```xml
   <dependency>
       <groupId>org.springframework.boot</groupId>
       <artifactId>spring-boot-starter-data-redis</artifactId>
   </dependency>
   ```

2. Reload Maven: `mvn clean install`

### Check for Outdated Dependencies

```bash
mvn versions:display-dependency-updates
```

### Check for Security Issues

```bash
mvn dependency-check:check
```

## Code Quality

### Code Formatting

Using Lombok and Spring conventions:
- Class names: PascalCase
- Method/variable names: camelCase
- Constants: UPPER_SNAKE_CASE
- SQL/Hibernate: snake_case

### Static Analysis

```bash
mvn checkstyle:check
```

## Performance Optimization

### Database Query Optimization

1. Use custom `@Query` annotations for complex queries
2. Use `@Transactional(readOnly = true)` for read operations
3. Add proper indexing in production

### Caching Strategy

To add caching:
```java
@Cacheable("products")
public ProductDTO getProductById(Long id) {
    // ...
}
```

## Deployment Checklist

- [ ] All tests pass: `mvn test`
- [ ] Build successful: `mvn clean package`
- [ ] No compiler warnings
- [ ] Documentation updated
- [ ] Environment variables configured
- [ ] Database migrations completed
- [ ] Security review completed
- [ ] Performance testing done

## Troubleshooting

### Maven Build Issues

**Clean cache**
```bash
mvn clean
rm -rf ~/.m2/repository/com/microservice/product/
```

**Dependency conflicts**
```bash
mvn dependency:tree
```

### Spring Boot Issues

**Port already in use**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

**Database connection issues**
- Check MySQL is running
- Verify credentials in application.yml
- Check network connectivity
- Review logs for detailed error messages

### Docker Issues

**Container fails to start**
```bash
docker-compose logs product-service
```

**Database container not ready**
```bash
# Wait for MySQL to be ready
docker-compose logs mysql
```

## Version Control

### Commit Message Convention

```
[TYPE] Brief description

Detailed explanation if needed.

Types: FEATURE, BUGFIX, REFACTOR, DOCS, TEST, CHORE
```

Example:
```
[FEATURE] Add product stock update endpoint

Implements PATCH endpoint to update product inventory
and includes comprehensive unit tests.
```

## Useful Commands Reference

```bash
# Maven
mvn clean package                    # Build project
mvn test                            # Run tests
mvn spring-boot:run                 # Start application
mvn dependency:tree                 # View dependencies

# Docker
docker-compose up                   # Start services
docker-compose logs -f              # View logs
docker-compose down                 # Stop services

# MySQL
mysql -h localhost -u product_user -p productdb

# Java
java -jar target/product-service-1.0.0.jar
java -Dspring.profiles.active=prod -jar target/product-service-1.0.0.jar
```

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Maven Documentation](https://maven.apache.org/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## Contact & Support

For questions or issues, please reach out to the development team or create an issue in the repository.
