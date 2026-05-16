FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY target/order-service-*.jar order-service.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "order-service.jar"]
