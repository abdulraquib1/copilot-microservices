# Microservice Code Templates

This directory contains templates and scripts for scaffolding new Spring Boot microservices.

## Files

- `SKILL.md` - Skill documentation
- `generate-microservice.sh` - Bash script to generate project structure
- `generate-microservice.ps1` - PowerShell script for Windows
- `pom-template.xml` - Maven POM template
- `entity-template.java` - JPA Entity template
- `controller-template.java` - REST Controller template
- `service-template.java` - Service class template
- `repository-template.java` - Repository interface template
- `dto-template.java` - DTO template

## Quick Start

### On macOS/Linux
```bash
bash generate-microservice.sh user-service User mysql
```

### On Windows (PowerShell)
```powershell
.\generate-microservice.ps1 -ServiceName "user-service" -EntityName "User" -Database "mysql"
```

## Next Steps

1. Update `pom.xml` with service name and dependencies
2. Generate entity classes from templates
3. Create service layer
4. Generate REST controllers
5. Set up configuration
6. Add unit tests
7. Build and test the application

## Integration with Agent

Use the Microservice Builder agent to:
1. Gather detailed requirements
2. Generate all code files automatically
3. Create configuration and Docker files
4. Generate documentation
5. Verify the build

Simply ask: "Create a new microservice for [domain]"
