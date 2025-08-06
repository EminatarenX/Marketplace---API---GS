package com.elektra.marketplace.infrastructure.adapter.persistence;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.elektra.marketplace.domain.model.Product;
import com.elektra.marketplace.domain.port.out.ProductRepositoryPort;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class InMemoryProductRepositoryAdapter implements ProductRepositoryPort {

    private final Map<String, Product> products = new HashMap<>();

    @Override
    public List<Product> findAll() {
        log.info("Finding all products from in-memory storage");
        return products.values().stream()
                .filter(p -> p.getDeletedAt() == null)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findById(String id) {
        log.info("Finding product by id: {}", id);
        Product product = products.get(id);
        if (product != null && product.getDeletedAt() == null) {
            return Optional.of(product);
        }
        return Optional.empty();
    }

    @Override
    public Product save(Product product) {
        log.info("Saving new product: {}", product.getName());
        products.put(product.getId(), product);
        return product;
    }

    @Override
    public Product update(Product product) {
        log.info("Updating product: {}", product.getId());
        products.put(product.getId(), product);
        return product;
    }

    @Override
    public void deleteById(String id) {
        log.info("Deleting product: {}", id);
        Product product = products.get(id);
        if (product != null) {
            product.setDeletedAt(LocalDateTime.now());
            product.setUpdatedAt(java.time.LocalDateTime.now());
            products.put(id, product);
        }
    }

    @Override
    public boolean existsById(String id) {
        Product product = products.get(id);
        return product != null && product.getDeletedAt() == null;
    }
} 