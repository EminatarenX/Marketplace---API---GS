package com.elektra.marketplace.application.mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.elektra.marketplace.application.dto.ProductRequest;
import com.elektra.marketplace.application.dto.ProductResponse;
import com.elektra.marketplace.domain.model.Product;

@Component
public class ProductMapper {
    public Product toDomain(ProductRequest request ) {
        return Product.builder()
            .id(UUID.randomUUID().toString())
            .name(request.name())
            .description(request.description())
            .price(request.price())
            .stock(request.stock())
            .category(request.category())
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .deletedAt(null)
            .build();
    }

    public Product toDomain(String id, ProductRequest request) {
        return Product.builder()
            .id(id)
            .name(request.name())
            .description(request.description())
            .price(request.price())
            .stock(request.stock())
            .category(request.category())
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .deletedAt(null)
            .build();
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getDescription(),
            product.getPrice(),
            product.getStock(),
            product.getCategory(),
            product.getCreatedAt(),
            product.getUpdatedAt(),
            product.getDeletedAt()
        );
    }

    public List<ProductResponse> toResponseList(List<Product> products) {
        return products.stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }
}
