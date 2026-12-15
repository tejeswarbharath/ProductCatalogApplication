package com.practical.productcatalogapplication.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long productId,
        String productName,
        String description,
        BigDecimal unitPrice,
        String category,
        boolean active
) {}