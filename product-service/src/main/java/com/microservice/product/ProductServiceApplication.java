package com.microservice.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Product Microservice application.
 * 
 * This Spring Boot application provides REST API endpoints for managing products.
 * It uses MySQL for data persistence and implements a layered architecture
 * with controllers, services, and repositories.
 */
@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

}
