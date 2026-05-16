package com.microservice.product;

import com.microservice.product.dto.CreateProductRequest;
import com.microservice.product.dto.ProductDTO;
import com.microservice.product.exception.ResourceNotFoundException;
import com.microservice.product.model.Product;
import com.microservice.product.repository.ProductRepository;
import com.microservice.product.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ProductService class.
 * 
 * Tests all business logic and service layer operations.
 */
@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product testProduct;
    private CreateProductRequest createRequest;
    private ProductDTO expectedDTO;

    @BeforeEach
    public void setUp() {
        // Initialize test data
        testProduct = new Product();
        testProduct.setId(1L);
        testProduct.setName("Test Product");
        testProduct.setDescription("A test product");
        testProduct.setPrice(new BigDecimal("99.99"));
        testProduct.setQuantity(100);
        testProduct.setSku("TEST-SKU-001");
        testProduct.setCategory("Electronics");
        testProduct.setIsActive(true);
        testProduct.setCreatedAt(LocalDateTime.now());
        testProduct.setUpdatedAt(LocalDateTime.now());

        createRequest = CreateProductRequest.builder()
                .name("Test Product")
                .description("A test product")
                .price(new BigDecimal("99.99"))
                .quantity(100)
                .sku("TEST-SKU-001")
                .category("Electronics")
                .build();

        expectedDTO = ProductDTO.builder()
                .id(1L)
                .name("Test Product")
                .description("A test product")
                .price(new BigDecimal("99.99"))
                .quantity(100)
                .sku("TEST-SKU-001")
                .category("Electronics")
                .isActive(true)
                .build();
    }

    @Test
    public void testCreateProduct_Success() {
        // Arrange
        when(productRepository.existsBySku("TEST-SKU-001")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);

        // Act
        ProductDTO result = productService.createProduct(createRequest);

        // Assert
        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        assertEquals("TEST-SKU-001", result.getSku());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testCreateProduct_SKUAlreadyExists() {
        // Arrange
        when(productRepository.existsBySku("TEST-SKU-001")).thenReturn(true);

        // Act & Assert
        assertThrows(RuntimeException.class, () -> productService.createProduct(createRequest));
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    public void testGetProductById_Success() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act
        ProductDTO result = productService.getProductById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        assertEquals(1L, result.getId());
    }

    @Test
    public void testGetProductById_NotFound() {
        // Arrange
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> productService.getProductById(999L));
    }

    @Test
    public void testGetAllProducts_Success() {
        // Arrange
        List<Product> products = Arrays.asList(testProduct);
        when(productRepository.findAllActive()).thenReturn(products);

        // Act
        List<ProductDTO> result = productService.getAllProducts();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Product", result.get(0).getName());
    }

    @Test
    public void testGetAllProducts_Empty() {
        // Arrange
        when(productRepository.findAllActive()).thenReturn(Arrays.asList());

        // Act
        List<ProductDTO> result = productService.getAllProducts();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testGetProductsByCategory_Success() {
        // Arrange
        List<Product> products = Arrays.asList(testProduct);
        when(productRepository.findActiveProductsByCategory("Electronics")).thenReturn(products);

        // Act
        List<ProductDTO> result = productService.getProductsByCategory("Electronics");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Electronics", result.get(0).getCategory());
    }

    @Test
    public void testUpdateProduct_Success() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);

        // Act
        ProductDTO result = productService.updateProduct(1L, createRequest);

        // Assert
        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testUpdateProduct_NotFound() {
        // Arrange
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> productService.updateProduct(999L, createRequest));
    }

    @Test
    public void testDeleteProduct_Success() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);

        // Act
        productService.deleteProduct(1L);

        // Assert
        assertFalse(testProduct.getIsActive());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testIsStockAvailable_True() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act
        boolean result = productService.isStockAvailable(1L, 50);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testIsStockAvailable_False() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act
        boolean result = productService.isStockAvailable(1L, 150);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testUpdateStock_Success() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);

        // Act
        productService.updateStock(1L, 50);

        // Assert
        assertEquals(50, testProduct.getQuantity());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    public void testUpdateStock_InsufficientStock() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> productService.updateStock(1L, 150));
        verify(productRepository, never()).save(any(Product.class));
    }

}
