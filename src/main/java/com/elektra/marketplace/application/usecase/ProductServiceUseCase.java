package com.elektra.marketplace.application.usecase;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.elektra.marketplace.domain.exception.ProductNotFoundException;
import com.elektra.marketplace.domain.model.Product;
import com.elektra.marketplace.domain.port.in.ProductServicePort;
import com.elektra.marketplace.domain.port.out.ProductRepositoryPort;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceUseCase implements ProductServicePort {
    private final ProductRepositoryPort productRepository;

    @Override
    public List<Product> getAllProducts() {
        log.info("Getting all products");
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(String productId) {
        log.info("Getting product by id: {}", productId);
        if (!productRepository.existsById(productId)) {
            throw new ProductNotFoundException(productId);
        }

        return productRepository.findById(productId);
    }
    @Override
    public Product createProduct(Product product) {
        log.info("Creating product: {}", product);
        return productRepository.save(product);
    }
    @Override
    public Product updateProduct(String productId,Product product) {
        log.info("Updating product: {}", product);
        if (!productRepository.existsById(product.getId())) {
            throw new ProductNotFoundException(product.getId());
        }

        return productRepository.update(product);
    }

    @Override
    public void deleteProduct(String productId) {
        log.info("Deleting product by id: {}", productId);
        if (!productRepository.existsById(productId)) {
            throw new ProductNotFoundException(productId);
        }
        productRepository.deleteById(productId);
    }

}
