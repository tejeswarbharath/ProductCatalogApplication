package com.practical.productcatalogapplication.service;

import com.practical.productcatalogapplication.dto.ProductRequest;
import com.practical.productcatalogapplication.dto.ProductResponse;
import com.practical.productcatalogapplication.entity.Product;
import com.practical.productcatalogapplication.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Create Product
    public ProductResponse createProduct(ProductRequest request) {

        Product product = new Product();

        product.setProductName(request.productName());
        product.setDescription(request.description());
        product.setUnitPrice(request.unitPrice());
        product.setCategory(request.category());
        product.setActive(request.active());

        Product savedProduct = repository.save(product);

        return mapToResponse(savedProduct);
    }

    // Get Product By ID
    public ProductResponse getProduct(Long productId) {

        Product product = repository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found: " + productId
                ));

        return mapToResponse(product);
    }

    // Get All Products
    public List<ProductResponse> getAllProducts() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ProductResponse mapToResponse(Product product) {

        return new ProductResponse(
                product.getProductId(),
                product.getProductName(),
                product.getDescription(),
                product.getUnitPrice(),
                product.getCategory(),
                product.isActive()
        );
    }
}