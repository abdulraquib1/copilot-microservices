package com.microservice.product.controller;

import com.microservice.product.dto.CreateProductRequest;
import com.microservice.product.dto.ProductDTO;
import com.microservice.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Product API endpoints.
 * 
 * Provides HTTP endpoints for managing products including CRUD operations.
 * All requests are mapped to /api/v1/products endpoint.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * Create a new product.
     * 
     * POST /api/v1/products
     * 
     * @param request the product creation request
     * @return ResponseEntity with created product and HTTP 201
     */
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody CreateProductRequest request) {
        log.info("Received request to create product");
        ProductDTO product = productService.createProduct(request);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    /**
     * Retrieve a product by ID.
     * 
     * GET /api/v1/products/{id}
     * 
     * @param id the product ID
     * @return ResponseEntity with product and HTTP 200
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long id) {
        log.info("Received request to get product with ID: {}", id);
        ProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    /**
     * Retrieve all active products or products by category.
     * 
     * GET /api/v1/products
     * GET /api/v1/products?category=Electronics
     * 
     * @param category optional category filter
     * @return ResponseEntity with list of products and HTTP 200
     */
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getProducts(@RequestParam(required = false) String category) {
        log.info("Received request to get products. Category filter: {}", category);
        List<ProductDTO> products;
        
        if (category != null && !category.isBlank()) {
            products = productService.getProductsByCategory(category);
        } else {
            products = productService.getAllProducts();
        }
        
        return ResponseEntity.ok(products);
    }

    /**
     * Update an existing product.
     * 
     * PUT /api/v1/products/{id}
     * 
     * @param id the product ID
     * @param request the product update request
     * @return ResponseEntity with updated product and HTTP 200
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody CreateProductRequest request) {
        log.info("Received request to update product with ID: {}", id);
        ProductDTO product = productService.updateProduct(id, request);
        return ResponseEntity.ok(product);
    }

    /**
     * Delete a product by ID.
     * 
     * DELETE /api/v1/products/{id}
     * 
     * @param id the product ID
     * @return ResponseEntity with HTTP 204 (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        log.info("Received request to delete product with ID: {}", id);
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Check stock availability for a product.
     * 
     * GET /api/v1/products/{id}/stock-available?quantity=5
     * 
     * @param id the product ID
     * @param quantity the quantity to check
     * @return ResponseEntity with boolean result and HTTP 200
     */
    @GetMapping("/{id}/stock-available")
    public ResponseEntity<Boolean> checkStockAvailability(
            @PathVariable Long id,
            @RequestParam Integer quantity) {
        log.info("Received request to check stock availability for product ID: {} with quantity: {}", id, quantity);
        boolean available = productService.isStockAvailable(id, quantity);
        return ResponseEntity.ok(available);
    }

    /**
     * Update product stock.
     * 
     * PATCH /api/v1/products/{id}/stock?quantity=5
     * 
     * @param id the product ID
     * @param quantity the quantity to deduct
     * @return ResponseEntity with HTTP 204 (No Content)
     */
    @PatchMapping("/{id}/stock")
    public ResponseEntity<Void> updateStock(
            @PathVariable Long id,
            @RequestParam Integer quantity) {
        log.info("Received request to update stock for product ID: {} with quantity: {}", id, quantity);
        productService.updateStock(id, quantity);
        return ResponseEntity.noContent().build();
    }

}
