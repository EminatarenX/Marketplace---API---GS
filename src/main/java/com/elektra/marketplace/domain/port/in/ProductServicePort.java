package com.elektra.marketplace.domain.port.in;

import java.util.List;
import java.util.Optional;

import com.elektra.marketplace.domain.model.Product;

public interface ProductServicePort {
    List<Product> getAllProducts();
    Optional<Product> getProductById(String productId);
    Product createProduct (Product createProduct);
    Product updateProduct(String productId, Product updateProduct);
    void deleteProduct(String productId);
}
