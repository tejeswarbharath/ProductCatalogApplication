package com.practical.productcatalogapplication.controller;

import com.practical.productcatalogapplication.dto.ProductRequest;
import com.practical.productcatalogapplication.dto.ProductResponse;

import com.practical.productcatalogapplication.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create Product
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request) {

        ProductResponse response =
                productService.createProduct(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get Product By ID
    @GetMapping("/{productId}")
    public ProductResponse getProduct(
            @PathVariable Long productId) {

        return productService.getProduct(productId);
    }

    // Get All Products
    @GetMapping
    public List<ProductResponse> getAllProducts() {

        return productService.getAllProducts();
    }
}