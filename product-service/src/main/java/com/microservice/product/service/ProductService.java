package com.microservice.product.service;

import com.microservice.product.dto.CreateProductRequest;
import com.microservice.product.dto.ProductDTO;
import com.microservice.product.exception.ResourceNotFoundException;
import com.microservice.product.model.Product;
import com.microservice.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Product business logic.
 * 
 * Handles all product-related operations including CRUD operations
 * and business logic. Uses dependency injection for repository.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Create a new product.
     * 
     * @param request the product creation request containing product details
     * @return the created product as a DTO
     */
    public ProductDTO createProduct(CreateProductRequest request) {
        log.info("Creating new product with SKU: {}", request.getSku());
        
        if (productRepository.existsBySku(request.getSku())) {
            log.warn("Product with SKU {} already exists", request.getSku());
            throw new RuntimeException("Product with SKU " + request.getSku() + " already exists");
        }
        
        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .category(request.getCategory())
                .isActive(true)
                .build();
        
        Product savedProduct = productRepository.save(product);
        log.info("Product created successfully with ID: {}", savedProduct.getId());
        
        return convertToDTO(savedProduct);
    }

    /**
     * Retrieve a product by ID.
     * 
     * @param id the product ID
     * @return the product as a DTO
     * @throws ResourceNotFoundException if product not found
     */
    @Transactional(readOnly = true)
    public ProductDTO getProductById(Long id) {
        log.info("Fetching product with ID: {}", id);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with ID: {}", id);
                    return new ResourceNotFoundException("Product not found with ID: " + id);
                });
        
        return convertToDTO(product);
    }

    /**
     * Retrieve all active products.
     * 
     * @return list of all active products as DTOs
     */
    @Transactional(readOnly = true)
    public List<ProductDTO> getAllProducts() {
        log.info("Fetching all active products");
        
        List<Product> products = productRepository.findAllActive();
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieve all products in a specific category.
     * 
     * @param category the product category
     * @return list of products in the category as DTOs
     */
    @Transactional(readOnly = true)
    public List<ProductDTO> getProductsByCategory(String category) {
        log.info("Fetching products for category: {}", category);
        
        List<Product> products = productRepository.findActiveProductsByCategory(category);
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Update an existing product.
     * 
     * @param id the product ID
     * @param request the product update request
     * @return the updated product as a DTO
     * @throws ResourceNotFoundException if product not found
     */
    public ProductDTO updateProduct(Long id, CreateProductRequest request) {
        log.info("Updating product with ID: {}", id);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with ID: {}", id);
                    return new ResourceNotFoundException("Product not found with ID: " + id);
                });
        
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(request.getCategory());
        
        Product updatedProduct = productRepository.save(product);
        log.info("Product updated successfully with ID: {}", updatedProduct.getId());
        
        return convertToDTO(updatedProduct);
    }

    /**
     * Delete a product by ID (soft delete - marks as inactive).
     * 
     * @param id the product ID
     * @throws ResourceNotFoundException if product not found
     */
    public void deleteProduct(Long id) {
        log.info("Deleting product with ID: {}", id);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with ID: {}", id);
                    return new ResourceNotFoundException("Product not found with ID: " + id);
                });
        
        product.setIsActive(false);
        productRepository.save(product);
        log.info("Product deleted successfully with ID: {}", id);
    }

    /**
     * Check stock availability for a product.
     * 
     * @param id the product ID
     * @param quantity the quantity to check
     * @return true if sufficient stock available
     * @throws ResourceNotFoundException if product not found
     */
    @Transactional(readOnly = true)
    public boolean isStockAvailable(Long id, Integer quantity) {
        log.info("Checking stock availability for product ID: {} with quantity: {}", id, quantity);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with ID: {}", id);
                    return new ResourceNotFoundException("Product not found with ID: " + id);
                });
        
        return product.getQuantity() >= quantity;
    }

    /**
     * Update product stock.
     * 
     * @param id the product ID
     * @param quantity the quantity to subtract
     * @throws ResourceNotFoundException if product not found
     */
    public void updateStock(Long id, Integer quantity) {
        log.info("Updating stock for product ID: {} by quantity: {}", id, quantity);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with ID: {}", id);
                    return new ResourceNotFoundException("Product not found with ID: " + id);
                });
        
        Integer currentQuantity = product.getQuantity();
        if (currentQuantity < quantity) {
            log.error("Insufficient stock for product ID: {}", id);
            throw new RuntimeException("Insufficient stock for product ID: " + id);
        }
        
        product.setQuantity(currentQuantity - quantity);
        productRepository.save(product);
        log.info("Stock updated successfully for product ID: {}", id);
    }

    /**
     * Convert Product entity to ProductDTO.
     * 
     * @param product the product entity
     * @return the product DTO
     */
    private ProductDTO convertToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .sku(product.getSku())
                .category(product.getCategory())
                .isActive(product.getIsActive())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }

}
