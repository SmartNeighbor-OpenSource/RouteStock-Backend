package com.acme.routestock.inventory.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Schema(name = "UpdateProductPriceRequest", description = "Request payload for updating a product's price")
public record UpdateProductPriceResource(
        @NotNull(message = "{validation.not-blank}")
        @PositiveOrZero(message = "must be zero or positive")
        @Schema(description = "New price amount", example = "5.00")
        BigDecimal price,

        @Schema(description = "ISO currency code", example = "PEN")
        String currency
) {
}
