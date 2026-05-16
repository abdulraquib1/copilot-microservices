# Product Service - Spring Boot Microservice

A production-ready Spring Boot microservice for managing product information with REST API endpoints. This service provides complete CRUD operations for products with MySQL database integration.

## Overview

The Product Service is a lightweight, scalable microservice built with Spring Boot 3.2 that manages product catalog operations. It features a clean layered architecture, comprehensive error handling, and full containerization support.

### Key Features

- **Complete CRUD Operations**: Create, read, update, and delete products
- **REST API**: Well-documented REST endpoints with proper HTTP status codes
- **Data Validation**: Input validation with detailed error messages
- **Stock Management**: Check availability and update product stock levels
- **Category Filtering**: Retrieve products by category
- **Error Handling**: Global exception handler with consistent error responses
- **Database**: MySQL integration with JPA/Hibernate ORM
- **Logging**: Comprehensive logging at service and controller layers
- **Docker Support**: Fully containerized with docker-compose for local development
- **Unit Tests**: Comprehensive unit tests with Mockito and JUnit 5

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Data JPA**: ORM layer
- **Database**: MySQL 8.0 (production) / H2 (development)
- **Build Tool**: Maven 3.8+
- **Testing**: JUnit 5, Mockito
- **Additional Libraries**: Lombok, Validation API

## Project Structure

```
product-service/
├── src/
│   ├── main/
│   │   ├── java/com/microservice/product/
│   │   │   ├── ProductServiceApplication.java       # Main entry point
│   │   │   ├── config/
│   │   │   │   └── ApplicationConfig.java            # Spring configuration
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java            # REST endpoints
│   │   │   ├── service/
│   │   │   │   └── ProductService.java               # Business logic
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java            # Data access layer
│   │   │   ├── model/
│   │   │   │   └── Product.java                      # JPA entity
│   │   │   ├── dto/
│   │   │   │   ├── ProductDTO.java                   # Response DTO
│   │   │   │   └── CreateProductRequest.java         # Request DTO
│   │   │   └── exception/
│   │   │       ├── ResourceNotFoundException.java     # Custom exception
│   │   │       ├── GlobalExceptionHandler.java        # Exception handling
│   │   │       └── ErrorResponse.java                 # Error response model
│   │   └── resources/
│   │       ├── application.yml                        # Development config
│   │       └── application-prod.yml                   # Production config
│   └── test/
│       └── java/com/microservice/product/
│           └── ProductServiceTest.java                # Unit tests
├── pom.xml                                           # Maven configuration
├── Dockerfile                                        # Container image definition
├── docker-compose.yml                                # Multi-container setup
├── README.md                                         # This file
├── DEVELOPMENT.md                                    # Development guide
└── PROJECT_STRUCTURE.txt                             # Directory details
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8.0 or higher
- MySQL 8.0 (for production deployments)
- Docker and Docker Compose (for containerized deployment)

### Quick Start - Development Mode

1. **Clone or navigate to the project**
   ```bash
   cd product-service
   ```

2. **Build the project**
   ```bash
   mvn clean package -DskipTests
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   The application will start on `http://localhost:8080`

4. **Access the API**
   - API Base URL: `http://localhost:8080/api/v1/products`
   - H2 Console: `http://localhost:8080/h2-console`

### Quick Start - Docker Compose

1. **Build and run with Docker Compose**
   ```bash
   docker-compose up --build
   ```

   This will:
   - Create a MySQL 8.0 container
   - Build the Product Service Docker image
   - Start both services on the default network
   - Automatically wait for MySQL to be ready before starting the service

2. **Access the service**
   - API Base URL: `http://localhost:8080/api/v1/products`
   - MySQL: `localhost:3306` (username: `product_user`, password: `product_password`)

3. **Stop the services**
   ```bash
   docker-compose down
   ```

## API Documentation

### Base URL
```
http://localhost:8080/api/v1/products
```

### Endpoints

#### 1. Create Product
**POST** `/api/v1/products`

Create a new product.

**Request Body**:
```json
{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop with RTX 4090",
  "price": 1999.99,
  "quantity": 50,
  "sku": "LAPTOP-RTX-4090",
  "category": "Electronics"
}
```

**Response** (201 Created):
```json
{
  "id": 1,
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop with RTX 4090",
  "price": 1999.99,
  "quantity": 50,
  "sku": "LAPTOP-RTX-4090",
  "category": "Electronics",
  "isActive": true,
  "createdAt": "2026-05-15T10:30:00",
  "updatedAt": "2026-05-15T10:30:00"
}
```

#### 2. Get Product by ID
**GET** `/api/v1/products/{id}`

Retrieve a single product by its ID.

**Response** (200 OK):
```json
{
  "id": 1,
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop with RTX 4090",
  "price": 1999.99,
  "quantity": 50,
  "sku": "LAPTOP-RTX-4090",
  "category": "Electronics",
  "isActive": true,
  "createdAt": "2026-05-15T10:30:00",
  "updatedAt": "2026-05-15T10:30:00"
}
```

#### 3. Get All Products
**GET** `/api/v1/products`

Retrieve all active products.

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "name": "Gaming Laptop",
    "description": "High-performance gaming laptop with RTX 4090",
    "price": 1999.99,
    "quantity": 50,
    "sku": "LAPTOP-RTX-4090",
    "category": "Electronics",
    "isActive": true,
    "createdAt": "2026-05-15T10:30:00",
    "updatedAt": "2026-05-15T10:30:00"
  }
]
```

#### 4. Get Products by Category
**GET** `/api/v1/products?category=Electronics`

Retrieve all active products in a specific category.

**Query Parameters**:
- `category` (optional): Filter by product category

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "name": "Gaming Laptop",
    "category": "Electronics",
    ...
  }
]
```

#### 5. Update Product
**PUT** `/api/v1/products/{id}`

Update an existing product.

**Request Body**:
```json
{
  "name": "Gaming Laptop Pro",
  "description": "Updated description",
  "price": 2099.99,
  "quantity": 45,
  "sku": "LAPTOP-RTX-4090",
  "category": "Electronics"
}
```

**Response** (200 OK):
```json
{
  "id": 1,
  "name": "Gaming Laptop Pro",
  "description": "Updated description",
  "price": 2099.99,
  "quantity": 45,
  "sku": "LAPTOP-RTX-4090",
  "category": "Electronics",
  "isActive": true,
  "createdAt": "2026-05-15T10:30:00",
  "updatedAt": "2026-05-15T11:00:00"
}
```

#### 6. Delete Product
**DELETE** `/api/v1/products/{id}`

Soft delete a product (marks as inactive).

**Response** (204 No Content)

#### 7. Check Stock Availability
**GET** `/api/v1/products/{id}/stock-available?quantity=5`

Check if sufficient stock is available.

**Query Parameters**:
- `quantity` (required): Quantity to check

**Response** (200 OK):
```json
true
```

#### 8. Update Product Stock
**PATCH** `/api/v1/products/{id}/stock?quantity=5`

Deduct quantity from product stock.

**Query Parameters**:
- `quantity` (required): Quantity to deduct

**Response** (204 No Content)

### Error Responses

#### 400 Bad Request
```json
{
  "timestamp": "2026-05-15T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Input validation failed",
  "validationErrors": {
    "name": "Product name is required",
    "price": "Price must be greater than 0"
  },
  "path": "/api/v1/products"
}
```

#### 404 Not Found
```json
{
  "timestamp": "2026-05-15T10:30:00",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Product not found with ID: 999",
  "path": "/api/v1/products/999"
}
```

#### 500 Internal Server Error
```json
{
  "timestamp": "2026-05-15T10:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "An unexpected error occurred",
  "path": "/api/v1/products"
}
```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run with coverage
```bash
mvn test jacoco:report
```

### Run specific test class
```bash
mvn test -Dtest=ProductServiceTest
```

### Test Coverage

Current unit tests cover:
- Create product (success and duplicate SKU scenarios)
- Get product by ID (success and not found scenarios)
- Get all products
- Get products by category
- Update product
- Delete product (soft delete)
- Stock availability checking
- Stock update

## Configuration

### Development Configuration (application.yml)
- Database: H2 (in-memory)
- JPA: Auto-updates schema
- Logging: DEBUG level for product package
- H2 Console: Enabled at /h2-console

### Production Configuration (application-prod.yml)
- Database: MySQL with connection pooling
- JPA: Validates existing schema
- Logging: INFO level with production format
- Environment variables: DB_HOST, DB_PORT, DB_NAME, DB_USERNAME, DB_PASSWORD, SERVER_PORT

## Deployment

### Build JAR
```bash
mvn clean package
```

### Run with Production Profile
```bash
java -Dspring.profiles.active=prod -jar product-service-1.0.0.jar
```

### Environment Variables (Production)
```bash
export DB_HOST=your-mysql-host
export DB_PORT=3306
export DB_NAME=productdb
export DB_USERNAME=product_user
export DB_PASSWORD=your-password
export SERVER_PORT=8080
```

## Troubleshooting

### Connection refused to MySQL
- Ensure MySQL is running and accessible
- Check DB_HOST, DB_PORT, DB_USERNAME, DB_PASSWORD environment variables
- Verify network connectivity if using Docker

### H2 console not accessible
- H2 console is only available in development mode
- Access at `http://localhost:8080/h2-console` with default credentials

### Port already in use
- Change SERVER_PORT environment variable or modify application.yml
- Or stop the service using the port: `netstat -ano | findstr :8080` (Windows)

## Performance Considerations

- **Connection Pooling**: HikariCP configured for production (10 max, 5 min)
- **Database Queries**: Custom queries with proper indexing on SKU and category
- **Caching**: Ready for Spring Cache integration if needed
- **Pagination**: Can be added to getAllProducts endpoint for large datasets

## Security Notes

- Password encryption (BCrypt) placeholder in service layer
- Validation on all input endpoints
- SQL injection prevention via parameterized queries (JPA)
- CORS configuration can be added in ApplicationConfig

## Contributing

1. Follow the existing code structure and naming conventions
2. Add tests for new features
3. Update documentation when making changes
4. Ensure all tests pass before committing

## License

This project is part of the Microservice Scaffolding Demo.

## Support

For issues or questions, refer to [DEVELOPMENT.md](DEVELOPMENT.md) for detailed development information.
