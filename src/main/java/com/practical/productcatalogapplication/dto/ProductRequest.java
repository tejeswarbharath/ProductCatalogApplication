package com.practical.productcatalogapplication.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(

        @NotBlank
        String productName,

        String description,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal unitPrice,

        @NotBlank
        String category,

        boolean active

) {}