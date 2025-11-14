package br.edu.catolica.product_service.dto;

public record ErrorResponse(
        String message,

        int statusCode
    )
{}