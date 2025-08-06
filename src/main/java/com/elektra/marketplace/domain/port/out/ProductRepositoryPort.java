package com.elektra.marketplace.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.elektra.marketplace.domain.model.Product;

public interface ProductRepositoryPort {
    List<Product> findAll();
    Optional<Product> findById(String productId);
    Product save(Product product);
    Product update(Product product);
    void deleteById(String productId);
    boolean existsById(String productId);
}
