package com.elektra.marketplace.application.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.elektra.marketplace.application.dto.ProductRequest;
import com.elektra.marketplace.application.dto.ProductResponse;
import com.elektra.marketplace.domain.model.Product;

class ProductMapperTest {

    private ProductMapper productMapper;
    private Product testProduct;
    private ProductRequest testProductRequest;

    @BeforeEach
    void setUp() {
        productMapper = new ProductMapper();
        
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

        testProductRequest = new ProductRequest(
                "Test Product",
                "Test Description",
                new BigDecimal("99.99"),
                10,
                "Electronics"
        );
    }

    @Test
    @DisplayName("Should map Product to ProductResponse")
    void shouldMapProductToProductResponse() {
        // When
        ProductResponse response = productMapper.toResponse(testProduct);

        // Then
        assertNotNull(response);
        assertEquals(testProduct.getId(), response.id());
        assertEquals(testProduct.getName(), response.name());
        assertEquals(testProduct.getDescription(), response.description());
        assertEquals(testProduct.getPrice(), response.price());
        assertEquals(testProduct.getStock(), response.stock());
        assertEquals(testProduct.getCategory(), response.category());
    }

    @Test
    @DisplayName("Should map ProductRequest to Product")
    void shouldMapProductRequestToProduct() {
        // When
        Product product = productMapper.toDomain(testProductRequest);

        // Then
        assertNotNull(product);
        assertNotNull(product.getId()); // ID is auto-generated
        assertEquals(testProductRequest.name(), product.getName());
        assertEquals(testProductRequest.description(), product.getDescription());
        assertEquals(testProductRequest.price(), product.getPrice());
        assertEquals(testProductRequest.stock(), product.getStock());
        assertEquals(testProductRequest.category(), product.getCategory());
        assertNotNull(product.getCreatedAt());
    }

    @Test
    @DisplayName("Should map ProductRequest to Product with ID")
    void shouldMapProductRequestToProductWithId() {
        // Given
        String productId = "123";

        // When
        Product product = productMapper.toDomain(productId, testProductRequest);

        // Then
        assertNotNull(product);
        assertEquals(productId, product.getId());
        assertEquals(testProductRequest.name(), product.getName());
        assertEquals(testProductRequest.description(), product.getDescription());
        assertEquals(testProductRequest.price(), product.getPrice());
        assertEquals(testProductRequest.stock(), product.getStock());
        assertEquals(testProductRequest.category(), product.getCategory());
        assertNotNull(product.getUpdatedAt());
    }

    @Test
    @DisplayName("Should map list of Products to list of ProductResponses")
    void shouldMapProductListToProductResponseList() {
        // Given
        List<Product> products = Arrays.asList(testProduct);

        // When
        List<ProductResponse> responses = productMapper.toResponseList(products);

        // Then
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(testProduct.getId(), responses.get(0).id());
        assertEquals(testProduct.getName(), responses.get(0).name());
    }
} 