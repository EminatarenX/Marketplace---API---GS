package com.elektra.marketplace.application.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.elektra.marketplace.domain.exception.ProductNotFoundException;
import com.elektra.marketplace.domain.model.Product;
import com.elektra.marketplace.domain.port.out.ProductRepositoryPort;

@ExtendWith(MockitoExtension.class)
class ProductServiceUseCaseTest {

    @Mock
    private ProductRepositoryPort productRepository;

    @InjectMocks
    private ProductServiceUseCase productService;

    private Product testProduct;
    private Product testProduct2;

    @BeforeEach
    void setUp() {
        testProduct = Product.builder()
                .id("1")
                .name("Test Product")
                .description("Test Description")
                .price(new BigDecimal("99.99"))
                .stock(10)
                .category("Electronics")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        testProduct2 = Product.builder()
                .id("2")
                .name("Test Product 2")
                .description("Test Description 2")
                .price(new BigDecimal("149.99"))
                .stock(5)
                .category("Books")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Should return all products successfully")
    void getAllProducts_ShouldReturnAllProducts() {
        // Given
        List<Product> expectedProducts = Arrays.asList(testProduct, testProduct2);
        when(productRepository.findAll()).thenReturn(expectedProducts);

        // When
        List<Product> actualProducts = productService.getAllProducts();

        // Then
        assertNotNull(actualProducts);
        assertEquals(2, actualProducts.size());
        assertEquals(expectedProducts, actualProducts);
        verify(productRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return product by id when product exists")
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        // Given
        String productId = "1";
        when(productRepository.existsById(productId)).thenReturn(true);
        when(productRepository.findById(productId)).thenReturn(Optional.of(testProduct));

        // When
        Optional<Product> result = productService.getProductById(productId);

        // Then
        assertTrue(result.isPresent());
        assertEquals(testProduct, result.get());
        verify(productRepository, times(1)).existsById(productId);
        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    @DisplayName("Should throw ProductNotFoundException when product does not exist")
    void getProductById_WhenProductDoesNotExist_ShouldThrowException() {
        // Given
        String productId = "999";
        when(productRepository.existsById(productId)).thenReturn(false);

        // When & Then
        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class,
                () -> productService.getProductById(productId));
        
        assertEquals("Product not found with id: " + productId, exception.getMessage());
        verify(productRepository, times(1)).existsById(productId);
        verify(productRepository, never()).findById(anyString());
    }

    @Test
    @DisplayName("Should create product successfully")
    void createProduct_ShouldCreateProduct() {
        // Given
        Product newProduct = Product.builder()
                .name("New Product")
                .description("New Description")
                .price(new BigDecimal("199.99"))
                .stock(20)
                .category("Clothing")
                .build();
        
        when(productRepository.save(any(Product.class))).thenReturn(newProduct);

        // When
        Product result = productService.createProduct(newProduct);

        // Then
        assertNotNull(result);
        assertEquals(newProduct.getName(), result.getName());
        assertEquals(newProduct.getDescription(), result.getDescription());
        verify(productRepository, times(1)).save(newProduct);
    }

    @Test
    @DisplayName("Should update product successfully when product exists")
    void updateProduct_WhenProductExists_ShouldUpdateProduct() {
        // Given
        Product updatedProduct = Product.builder()
                .id("1")
                .name("Updated Product")
                .description("Updated Description")
                .price(new BigDecimal("299.99"))
                .stock(15)
                .category("Electronics")
                .build();
        
        when(productRepository.existsById("1")).thenReturn(true);
        when(productRepository.update(updatedProduct)).thenReturn(updatedProduct);

        // When
        Product result = productService.updateProduct("1", updatedProduct);

        // Then
        assertNotNull(result);
        assertEquals(updatedProduct.getName(), result.getName());
        assertEquals(updatedProduct.getDescription(), result.getDescription());
        verify(productRepository, times(1)).existsById("1");
        verify(productRepository, times(1)).update(updatedProduct);
    }

    @Test
    @DisplayName("Should throw ProductNotFoundException when updating non-existent product")
    void updateProduct_WhenProductDoesNotExist_ShouldThrowException() {
        // Given
        Product updatedProduct = Product.builder()
                .id("999")
                .name("Updated Product")
                .description("Updated Description")
                .price(new BigDecimal("299.99"))
                .stock(15)
                .category("Electronics")
                .build();
        
        when(productRepository.existsById("999")).thenReturn(false);

        // When & Then
        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class,
                () -> productService.updateProduct("999", updatedProduct));
        
        assertEquals("Product not found with id: 999", exception.getMessage());
        verify(productRepository, times(1)).existsById("999");
        verify(productRepository, never()).update(any(Product.class));
    }

    @Test
    @DisplayName("Should delete product successfully when product exists")
    void deleteProduct_WhenProductExists_ShouldDeleteProduct() {
        // Given
        String productId = "1";
        when(productRepository.existsById(productId)).thenReturn(true);
        doNothing().when(productRepository).deleteById(productId);

        // When
        productService.deleteProduct(productId);

        // Then
        verify(productRepository, times(1)).existsById(productId);
        verify(productRepository, times(1)).deleteById(productId);
    }

    @Test
    @DisplayName("Should throw ProductNotFoundException when deleting non-existent product")
    void deleteProduct_WhenProductDoesNotExist_ShouldThrowException() {
        // Given
        String productId = "999";
        when(productRepository.existsById(productId)).thenReturn(false);

        // When & Then
        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class,
                () -> productService.deleteProduct(productId));
        
        assertEquals("Product not found with id: " + productId, exception.getMessage());
        verify(productRepository, times(1)).existsById(productId);
        verify(productRepository, never()).deleteById(anyString());
    }

    @Test
    @DisplayName("Should handle empty product list")
    void getAllProducts_WhenNoProducts_ShouldReturnEmptyList() {
        // Given
        when(productRepository.findAll()).thenReturn(Arrays.asList());

        // When
        List<Product> result = productService.getAllProducts();

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productRepository, times(1)).findAll();
    }
} 