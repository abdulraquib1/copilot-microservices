package com.microservice.product.repository;

import com.microservice.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

/**
 * Repository interface for Product entity.
 * 
 * Provides database operations for Product using Spring Data JPA.
 * Extends JpaRepository for standard CRUD operations and pagination support.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Find a product by its SKU.
     * 
     * @param sku the product SKU
     * @return Optional containing the product if found
     */
    Optional<Product> findBySku(String sku);

    /**
     * Find all active products by category.
     * 
     * @param category the product category
     * @return list of active products in the category
     */
    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.isActive = true")
    List<Product> findActiveProductsByCategory(@Param("category") String category);

    /**
     * Find all active products.
     * 
     * @return list of all active products
     */
    @Query("SELECT p FROM Product p WHERE p.isActive = true")
    List<Product> findAllActive();

    /**
     * Check if a product exists by SKU.
     * 
     * @param sku the product SKU
     * @return true if product exists, false otherwise
     */
    boolean existsBySku(String sku);

}
