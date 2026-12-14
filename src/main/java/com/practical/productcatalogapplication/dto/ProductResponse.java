package com.practical.productcatalogapplication.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long productId,
        String productName,
        BigDecimal unitPrice,
        boolean active
) {}