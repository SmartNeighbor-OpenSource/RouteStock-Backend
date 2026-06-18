package com.acme.routestock.inventory.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Schema(name = "UpdateProductStockRequest", description = "Request payload for updating a product's stock")
public record UpdateProductStockResource(
        @NotNull(message = "{validation.not-blank}")
        @PositiveOrZero(message = "must be zero or positive")
        @Schema(description = "New stock value", example = "0")
        Integer stock
) {
}
