package com.practical.productcatalogapplication.controller;

import com.practical.productcatalogapplication.dto.ProductResponse;
import com.practical.productcatalogapplication.service.ProductService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{productId}")
    public ProductResponse getProduct(
            @PathVariable Long productId) {

        return productService.getProduct(productId);
    }
}