package com.acme.routestock.ordering.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(name = "PlaceOrderItemRequest", description = "A single item line within an order")
public record PlaceOrderItemResource(
        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Product id", example = "1")
        Long productId,

        @Schema(description = "Product name snapshot", example = "Arroz Costeno 1kg")
        String productName,

        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Unit price at order time", example = "4.50")
        BigDecimal unitPrice,

        @Positive(message = "must be positive")
        @Schema(description = "Quantity", example = "2")
        int quantity
) {
}
