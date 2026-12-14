package com.practical.productcatalogapplication.service;

import com.practical.productcatalogapplication.dto.ProductResponse;
import com.practical.productcatalogapplication.entity.Product;
import com.practical.productcatalogapplication.repository.ProductRepository;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponse getProduct(Long productId) {

        Product product = repository.findById(productId)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found: " + productId
                ));

        return new ProductResponse(
                product.getProductId(),
                product.getProductName(),
                product.getUnitPrice(),
                product.isActive()
        );
    }
}