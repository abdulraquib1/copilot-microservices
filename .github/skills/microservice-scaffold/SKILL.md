---
name: Microservice Scaffold
description: "Scaffold a new Spring Boot microservice with all boilerplate code. Use when: I want to create a new microservice, I need to generate a Spring Boot project skeleton, I want to set up a new domain service."
---

# Microservice Scaffold Skill

Generate a complete, production-ready Spring Boot microservice with proper structure, dependencies, and boilerplate code.

## What This Skill Does

- Gathers service requirements (name, entity, database, features)
- Creates complete project structure following Maven conventions
- Generates all boilerplate code (controllers, services, repositories, DTOs, models)
- Creates configuration files for development and production
- Adds Docker and docker-compose support
- Generates comprehensive documentation
- Creates unit tests
- Validates the build

## Usage

### Basic Usage
```
Create a new microservice for managing products
```

### With Details
```
Create a microservice named 'OrderService' with OrderEntity and OrderDTO, using MySQL, needs caching and async email notifications
```

## Workflow

1. **Gather Requirements**
   - Service name (PascalCase)
   - Primary entity name
   - Database choice
   - Additional features
   - Package structure preferences

2. **Create Directory Structure**
   - Generate Maven project layout
   - Create all necessary packages
   - Set up test directories

3. **Generate Code**
   - pom.xml with dependencies
   - Main application class
   - Entity models
   - Repository interfaces
   - Service classes
   - REST controllers
   - DTOs
   - Exception handlers

4. **Configure Application**
   - application.yml (development)
   - application-prod.yml (production)
   - Spring Configuration classes

5. **Add Docker Support**
   - Dockerfile
   - docker-compose.yml

6. **Documentation**
   - README.md with API docs
   - DEVELOPMENT.md with setup guide
   - PROJECT_STRUCTURE.txt

7. **Testing**
   - Unit tests for service layer
   - Test setup with Mockito

8. **Validation**
   - Build verification
   - Error checking
   - Dependencies validation

## Output Files

### Source Code
- Spring Boot main application class
- Entity class with JPA annotations
- Repository interface
- Service class with business logic
- REST controller with CRUD endpoints
- DTOs (request/response)
- Exception classes
- Global exception handler
- Configuration classes

### Configuration
- pom.xml (Maven)
- application.yml (development)
- application-prod.yml (production)
- Dockerfile
- docker-compose.yml
- .gitignore

### Documentation
- README.md
- DEVELOPMENT.md
- PROJECT_STRUCTURE.txt

### Tests
- Service unit tests
- Repository tests (optional)
- Integration tests (optional)

## Customization

You can customize:
- Service name and package
- Entity names and properties
- Database type (MySQL, PostgreSQL, H2, etc.)
- Features (caching, async, security)
- API path and versioning
- Logging levels
- Port configuration

## Technology Stack

- **Spring Boot**: 3.2
- **Java**: 17
- **Build Tool**: Maven
- **ORM**: JPA/Hibernate
- **Testing**: JUnit 5, Mockito
- **Utilities**: Lombok
- **Containerization**: Docker

## Next Steps After Scaffolding

1. Add Spring Security for authentication
2. Implement API documentation (Swagger/Springdoc)
3. Add database migrations (Flyway/Liquibase)
4. Configure logging (ELK, Splunk)
5. Add caching layer (Redis)
6. Implement service-to-service communication
7. Add monitoring and alerts
8. Set up CI/CD pipeline

## Example

```
Skill: Microservice Scaffold

Q: Create a microservice for managing orders with Order entity

Agent:
1. ✅ Scaffold "order-service" with Order entity
2. ✅ Generate REST API for CRUD operations
3. ✅ Create service layer with business logic
4. ✅ Set up repository with custom queries
5. ✅ Generate DTOs for API responses
6. ✅ Add exception handling
7. ✅ Create Docker configuration
8. ✅ Generate comprehensive documentation
9. ✅ Verify build with 'mvn clean package'

Result: New microservice ready to use!
```
