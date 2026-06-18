package com.acme.routestock.inventory.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Schema(name = "AddProductRequest", description = "Request payload for adding a product to a store's inventory")
public record AddProductResource(
        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Owning store id", example = "1")
        Long storeId,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "Product name", example = "Arroz Costeno 1kg")
        String name,

        @Schema(description = "Product description", example = "Arroz extra de grano largo")
        String description,

        @NotNull(message = "{validation.not-blank}")
        @PositiveOrZero(message = "must be zero or positive")
        @Schema(description = "Price amount", example = "4.50")
        BigDecimal price,

        @Schema(description = "ISO currency code", example = "PEN")
        String currency,

        @PositiveOrZero(message = "must be zero or positive")
        @Schema(description = "Initial stock", example = "20")
        int stock
) {
}
