package com.acme.routestock.ordering.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "UpdateOrderStatusRequest", description = "Request payload for updating an order status")
public record UpdateOrderStatusResource(
        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "New status: PENDING, READY, DELIVERED or CANCELLED", example = "READY")
        String status
) {
}
