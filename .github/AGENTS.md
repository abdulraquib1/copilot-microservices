---
name: Custom Agents and Skills
description: "Configure custom agents and skills for microservice development"
---

# Microservice Development Agents

## Available Agents

### 1. Microservice Builder Agent
**Location**: `.github/agents/microservice-builder.agent.md`

**Use when**: 
- Creating a new Spring Boot microservice
- Need complete project scaffolding
- Want layered architecture setup
- Need configuration and Docker support

**What it does**:
- Gathers microservice requirements
- Creates complete project structure
- Generates boilerplate code
- Sets up configuration for dev/prod
- Creates Docker files
- Generates documentation

**Trigger phrases**:
- "Create a new microservice"
- "Build a microservice for [domain]"
- "Scaffold a Spring Boot application"
- "Generate a new service"

---

## Available Skills

### 1. Microservice Scaffold Skill
**Location**: `.github/skills/microservice-scaffold/SKILL.md`

**Use when**:
- Want to quickly scaffold a microservice
- Need code templates and generators
- Want PowerShell/Bash automation

**What it provides**:
- SKILL.md - Workflow documentation
- generate-microservice.sh - Bash script
- generate-microservice.ps1 - PowerShell script
- Code templates for:
  - pom.xml
  - Entity classes
  - Controllers
  - Services
  - Repositories
  - DTOs

**Scripts**:
- `generate-microservice.sh` - Create structure on macOS/Linux
- `generate-microservice.ps1` - Create structure on Windows

**Templates**:
- Entity template
- Controller template
- Service template
- POM template

---

## Quick Start

### Option 1: Using the Agent (Recommended)
```
Ask: "Create a new microservice for managing orders"

The agent will:
1. Ask clarifying questions
2. Generate complete project
3. Create all necessary files
4. Set up configuration
5. Validate the build
```

### Option 2: Using the Skill
```
Ask: "Use the microservice scaffold to create a new service"

Then follow the interactive prompts.
```

### Option 3: Manual with Scripts
**Windows (PowerShell)**:
```powershell
.\generate-microservice.ps1 -ServiceName "order-service" -EntityName "Order" -Database "mysql"
```

**macOS/Linux (Bash)**:
```bash
bash generate-microservice.sh order-service Order mysql
```

---

## Microservice Template Structure

```
my-service/
├── pom.xml                              # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/com/microservice/myservice/
│   │   │   ├── controller/              # REST API
│   │   │   ├── service/                 # Business logic
│   │   │   ├── repository/              # Data access
│   │   │   ├── model/                   # Entities
│   │   │   ├── dto/                     # Data transfer objects
│   │   │   ├── config/                  # Configuration
│   │   │   ├── exception/               # Error handling
│   │   │   └── MyServiceApplication.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── application-prod.yml
│   └── test/java/com/microservice/myservice/
├── Dockerfile
├── docker-compose.yml
├── README.md
├── DEVELOPMENT.md
└── .gitignore
```

---

## Technology Stack

- **Spring Boot**: 3.2
- **Java**: 17
- **Build**: Maven
- **Database**: MySQL/PostgreSQL/H2
- **ORM**: JPA/Hibernate
- **Testing**: JUnit 5, Mockito
- **Utilities**: Lombok
- **Container**: Docker

---

## Best Practices

1. **Layered Architecture**: Controller → Service → Repository
2. **DTOs**: Always use DTOs for API responses
3. **Exception Handling**: Implement global exception handler
4. **Configuration**: Environment-specific configs (dev/prod)
5. **Documentation**: README with complete API docs
6. **Testing**: Unit tests for service layer
7. **Docker**: Always provide containerization
8. **Security**: Use BCrypt for passwords

---

## Next Steps After Creation

1. ✅ Project scaffolded and builds successfully
2. **Implement Business Logic**: Add domain-specific logic
3. **Add Spring Security**: Implement authentication/authorization
4. **API Documentation**: Add Swagger/OpenAPI documentation
5. **Database Migrations**: Set up Flyway or Liquibase
6. **Logging**: Configure ELK or similar logging
7. **Monitoring**: Add metrics and alerts
8. **CI/CD**: Set up GitHub Actions or Jenkins pipeline

---

## Troubleshooting

### Build Fails
```bash
mvn clean install -U
```

### Dependencies Not Found
- Update pom.xml with correct versions
- Clear Maven cache: `mvn clean`

### Port Already in Use
```bash
# Find and kill process on port 8080
lsof -ti:8080 | xargs kill -9
```

### Docker Issues
- Ensure Docker daemon is running
- Check docker-compose.yml syntax
- Verify MySQL is accessible

---

## Support

For issues or questions:
1. Check the DEVELOPMENT.md in the generated project
2. Review Spring Boot documentation
3. Check Docker/docker-compose documentation
4. See Maven troubleshooting guide
