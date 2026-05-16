# Microservice Agent Guide

## 🚀 Quick Start

To create a new microservice using the agent, simply ask:

```
Create a new microservice for [your domain]
```

### Examples

```
Create a new microservice for managing orders
Create a product catalog microservice
Build a notification service
Scaffold an authentication microservice
```

---

## 📋 What the Agent Will Ask

The Microservice Builder Agent will ask you to provide:

1. **Service Name**
   - Example: `order-service`, `notification-service`
   
2. **Primary Entity**
   - Example: `Order`, `Product`, `Notification`
   
3. **Database**
   - Options: MySQL, PostgreSQL, H2, etc.
   
4. **Additional Features** (optional)
   - Caching (Redis)
   - Async processing
   - Message queues
   - Security
   
5. **Package Structure**
   - Confirmation of Java package naming

---

## ✅ What Gets Generated

The agent creates a complete, production-ready microservice with:

### Code Files
- ✅ Spring Boot main application class
- ✅ JPA Entity with annotations
- ✅ Repository interface
- ✅ Service class with business logic
- ✅ REST Controller with CRUD endpoints
- ✅ DTOs for API requests/responses
- ✅ Global exception handler
- ✅ Spring configuration classes

### Configuration Files
- ✅ `pom.xml` - Maven build configuration
- ✅ `application.yml` - Development settings
- ✅ `application-prod.yml` - Production settings
- ✅ `Dockerfile` - Container image
- ✅ `docker-compose.yml` - Local environment

### Documentation
- ✅ `README.md` - Complete API documentation
- ✅ `DEVELOPMENT.md` - Development guide
- ✅ `PROJECT_STRUCTURE.txt` - Directory layout

### Testing
- ✅ Unit tests with JUnit 5
- ✅ Mock testing with Mockito

---

## 🏗️ Project Structure Created

```
my-new-service/
├── pom.xml
├── README.md
├── DEVELOPMENT.md
├── Dockerfile
├── docker-compose.yml
├── .gitignore
│
├── src/main/java/com/microservice/mynewservice/
│   ├── MyNewServiceApplication.java      # Main class
│   ├── controller/
│   │   └── YourEntityController.java
│   ├── service/
│   │   └── YourEntityService.java
│   ├── repository/
│   │   └── YourEntityRepository.java
│   ├── model/
│   │   └── YourEntity.java
│   ├── dto/
│   │   ├── YourEntityDTO.java
│   │   └── CreateYourEntityRequest.java
│   ├── config/
│   │   └── ApplicationConfig.java
│   └── exception/
│       ├── ResourceNotFoundException.java
│       └── GlobalExceptionHandler.java
│
├── src/main/resources/
│   ├── application.yml
│   └── application-prod.yml
│
└── src/test/java/com/microservice/mynewservice/
    └── YourEntityServiceTest.java
```

---

## 🔨 Building & Running

### Build
```bash
mvn clean package
```

### Run with Maven
```bash
mvn spring-boot:run
```

### Run with Docker
```bash
docker-compose up -d
```

---

## 📡 API Endpoints Created

The agent generates standard REST endpoints:

```
GET    /api/v1/your-entities       - Get all
POST   /api/v1/your-entities       - Create new
GET    /api/v1/your-entities/{id}  - Get by ID
PUT    /api/v1/your-entities/{id}  - Update
DELETE /api/v1/your-entities/{id}  - Delete
```

Health & Monitoring:
```
GET /actuator/health   - Health check
GET /actuator/metrics  - Metrics
GET /actuator/info     - Application info
```

---

## 🔍 Technology Stack

- **Spring Boot**: 3.2 (Latest)
- **Java**: 17
- **Build Tool**: Maven
- **ORM**: JPA/Hibernate
- **Database**: H2 (dev), MySQL/PostgreSQL (prod)
- **Testing**: JUnit 5, Mockito
- **Utilities**: Lombok
- **Container**: Docker

---

## 🎯 Next Steps After Generation

### Immediate
1. Review generated code
2. Build: `mvn clean package`
3. Run: `mvn spring-boot:run` or `docker-compose up`
4. Test endpoints

### Development
1. Add business logic to service classes
2. Customize entity properties
3. Add validation annotations
4. Implement custom repository queries

### Production Ready
1. Add Spring Security for authentication
2. Implement API documentation (Swagger)
3. Configure logging
4. Add database migrations (Flyway/Liquibase)
5. Set up monitoring and alerts
6. Configure CI/CD pipeline

---

## 💡 Tips & Best Practices

### Naming Conventions
```
Package: com.microservice.orderservice
Entity:  Order (PascalCase)
DTO:     OrderDTO
Table:   orders (snake_case)
API:     /api/v1/orders (kebab-case)
```

### When Creating the Service
- Think about the primary entity/domain model
- List key properties needed
- Consider relationships with other services
- Plan for scalability

### Testing
- Always write unit tests for services
- Use Mockito for repository mocking
- Follow AAA pattern (Arrange-Act-Assert)

### Documentation
- Keep README.md updated
- Document API changes
- Include setup/configuration instructions

---

## ❓ Common Questions

**Q: Can I have multiple entities in one service?**
A: Yes! You can ask the agent to expand or create multiple endpoints.

**Q: Can I change the database later?**
A: Yes! Update pom.xml dependencies and application-prod.yml configuration.

**Q: How do I add Spring Security?**
A: The agent can help! Ask: "Add Spring Security to this microservice"

**Q: Can I integrate with other services?**
A: Yes! The agent can help with service-to-service communication setup.

**Q: What about caching?**
A: Ask: "Add Redis caching to this microservice"

---

## 🚦 Getting Help

If the generation doesn't work as expected:

1. **Check the error message** - Most issues are self-explanatory
2. **Verify requirements** - Ensure all inputs were clear
3. **Review generated code** - Check if files were created
4. **Build the project** - Run `mvn clean package` to validate
5. **Ask for clarification** - Ask the agent to regenerate with specific details

---

## 📞 Support

For detailed information:
- See `.github/AGENTS.md` for agent documentation
- Check `.github/skills/microservice-scaffold/` for templates
- Read generated README.md in each microservice
- Consult Spring Boot documentation

---

Ready to build? Ask: **"Create a new microservice for [your domain]"** 🚀
