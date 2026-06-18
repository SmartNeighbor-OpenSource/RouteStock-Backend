package com.acme.routestock.inventory.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "ProductResponse", description = "Product information response")
public record ProductResource(
        @Schema(description = "Product unique identifier", example = "1")
        Long id,

        @Schema(description = "Owning store id", example = "1")
        Long storeId,

        @Schema(description = "Product name", example = "Arroz Costeno 1kg")
        String name,

        @Schema(description = "Product description", example = "Arroz extra de grano largo")
        String description,

        @Schema(description = "Price amount", example = "4.50")
        BigDecimal price,

        @Schema(description = "Currency", example = "PEN")
        String currency,

        @Schema(description = "Available stock", example = "20")
        int stock,

        @Schema(description = "Availability status", example = "AVAILABLE")
        String availability
) {
}
