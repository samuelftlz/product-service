package br.edu.catolica.product_service.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,

        String name,

        String description,

        BigDecimal price,

        String skuCode,

        Integer quantity
    )
{}
