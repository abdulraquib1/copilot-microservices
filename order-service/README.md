# Order Service - REST API Documentation

A Spring Boot microservice for managing orders with complete REST API, Swagger/OpenAPI documentation, and layered architecture.

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+

### Build & Run

```bash
# Navigate to service directory
cd order-service

# Build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

**Application starts on**: http://localhost:8081

### Access API Documentation

- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8081/v3/api-docs
- **H2 Console**: http://localhost:8081/h2-console

## API Endpoints

### Base URL
```
http://localhost:8081/api/v1/orders
```

### Create Order
**POST** `/`

Create a new order.

**Request**:
```json
{
  "customerName": "John Doe",
  "customerEmail": "john@example.com",
  "totalAmount": 99.99,
  "notes": "Special delivery instructions"
}
```

**Response** (201 Created):
```json
{
  "id": 1,
  "orderNumber": "ORD-ABC12345",
  "customerName": "John Doe",
  "customerEmail": "john@example.com",
  "totalAmount": 99.99,
  "status": "PENDING",
  "createdAt": "2026-05-16T12:00:00",
  "updatedAt": "2026-05-16T12:00:00",
  "notes": "Special delivery instructions"
}
```

---

### Get Order by ID
**GET** `/{id}`

Retrieve an order by its ID.

**Response** (200 OK):
```json
{
  "id": 1,
  "orderNumber": "ORD-ABC12345",
  "customerName": "John Doe",
  "customerEmail": "john@example.com",
  "totalAmount": 99.99,
  "status": "PENDING",
  "createdAt": "2026-05-16T12:00:00",
  "updatedAt": "2026-05-16T12:00:00",
  "notes": "Special delivery instructions"
}
```

---

### Get Order by Order Number
**GET** `/number/{orderNumber}`

Retrieve an order by its order number.

**Response** (200 OK):
```json
{
  "id": 1,
  "orderNumber": "ORD-ABC12345",
  ...
}
```

---

### Get All Orders
**GET** `/`

Retrieve all orders.

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "orderNumber": "ORD-ABC12345",
    "customerName": "John Doe",
    "customerEmail": "john@example.com",
    "totalAmount": 99.99,
    "status": "PENDING",
    "createdAt": "2026-05-16T12:00:00",
    "updatedAt": "2026-05-16T12:00:00",
    "notes": "Special delivery instructions"
  },
  {
    "id": 2,
    "orderNumber": "ORD-DEF67890",
    ...
  }
]
```

---

### Get Orders by Customer Email
**GET** `/customer/{email}`

Retrieve all orders for a specific customer.

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "orderNumber": "ORD-ABC12345",
    ...
  }
]
```

---

### Update Order
**PUT** `/{id}`

Update order details.

**Request**:
```json
{
  "customerName": "Jane Doe",
  "customerEmail": "jane@example.com",
  "totalAmount": 149.99,
  "notes": "Updated order notes"
}
```

**Response** (200 OK):
```json
{
  "id": 1,
  "orderNumber": "ORD-ABC12345",
  "customerName": "Jane Doe",
  "customerEmail": "jane@example.com",
  "totalAmount": 149.99,
  "status": "PENDING",
  "createdAt": "2026-05-16T12:00:00",
  "updatedAt": "2026-05-16T12:05:00",
  "notes": "Updated order notes"
}
```

---

### Update Order Status
**PATCH** `/{id}/status`

Update the status of an order.

**Query Parameters**:
- `status`: New status (PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED)

**Response** (200 OK):
```json
{
  "id": 1,
  "orderNumber": "ORD-ABC12345",
  "customerName": "John Doe",
  "customerEmail": "john@example.com",
  "totalAmount": 99.99,
  "status": "CONFIRMED",
  "createdAt": "2026-05-16T12:00:00",
  "updatedAt": "2026-05-16T12:05:00",
  "notes": "Special delivery instructions"
}
```

---

### Delete Order
**DELETE** `/{id}`

Delete an order.

**Response** (204 No Content)

---

## Order Status Values

- **PENDING**: Order created, awaiting confirmation
- **CONFIRMED**: Order confirmed by customer
- **SHIPPED**: Order shipped
- **DELIVERED**: Order delivered to customer
- **CANCELLED**: Order cancelled

## Error Responses

### 404 Not Found
```json
{
  "status": 404,
  "message": "Order not found with ID: 999",
  "error": "Not Found",
  "timestamp": "2026-05-16T12:00:00",
  "path": "/api/v1/orders/999"
}
```

### 400 Bad Request
```json
{
  "status": 400,
  "message": "Invalid order status: INVALID",
  "error": "Bad Request",
  "timestamp": "2026-05-16T12:00:00",
  "path": "/api/v1/orders/1/status"
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "error": "Internal Server Error",
  "timestamp": "2026-05-16T12:00:00",
  "path": "/api/v1/orders"
}
```

## Example Requests

### Using cURL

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

**Get All Orders**:
```bash
curl http://localhost:8081/api/v1/orders
```

**Get Order by ID**:
```bash
curl http://localhost:8081/api/v1/orders/1
```

**Update Order Status**:
```bash
curl -X PATCH http://localhost:8081/api/v1/orders/1/status?status=CONFIRMED
```

**Delete Order**:
```bash
curl -X DELETE http://localhost:8081/api/v1/orders/1
```

## Project Structure

```
order-service/
├── src/main/java/com/microservice/order/
│   ├── controller/      # REST API endpoints
│   ├── service/         # Business logic
│   ├── repository/      # Data access
│   ├── model/           # Domain entities
│   ├── dto/             # Data transfer objects
│   ├── config/          # Spring configuration
│   └── exception/       # Exception handling
├── src/main/resources/
│   ├── application.yml  # Development config
│   └── application-prod.yml  # Production config
├── pom.xml              # Maven dependencies
├── Dockerfile           # Container image
└── docker-compose.yml   # Orchestration
```

## Technology Stack

- **Framework**: Spring Boot 3.2
- **Language**: Java 17
- **Database**: H2 (dev) / MySQL (prod)
- **API Documentation**: SpringDoc-OpenAPI 2.0 (Swagger)
- **ORM**: Hibernate/JPA
- **Utilities**: Lombok
- **Testing**: JUnit 5, Mockito
- **Container**: Docker

## Configuration

### Development (H2 Database)
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:orderdb
  h2:
    console:
      enabled: true
      path: /h2-console
```

### Production (MySQL)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/orderdb
    username: root
    password: root
```

See [DEVELOPMENT.md](DEVELOPMENT.md) for detailed setup instructions.

## Docker

### Build Image
```bash
mvn clean package
docker build -t order-service:1.0.0 .
```

### Run Container
```bash
docker run -p 8081:8081 order-service:1.0.0
```

### Docker Compose
```bash
docker-compose up -d
```

## Next Steps

- [ ] Add Spring Security & authentication
- [ ] Implement API rate limiting
- [ ] Add database migrations (Flyway)
- [ ] Set up monitoring & logging
- [ ] Implement caching (Redis)
- [ ] Add inter-service communication
- [ ] Deploy to production

## Support

- Review API documentation at http://localhost:8081/swagger-ui.html
- Check [DEVELOPMENT.md](DEVELOPMENT.md) for setup guidance
- See [PROJECT_STRUCTURE.txt](PROJECT_STRUCTURE.txt) for codebase layout
