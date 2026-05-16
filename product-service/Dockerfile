FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copy the JAR file from the target directory
COPY target/product-service-1.0.0.jar app.jar

# Expose the port
EXPOSE 8080

# Run the application with production profile
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=prod", "app.jar"]
