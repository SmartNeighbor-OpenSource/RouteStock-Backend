package com.acme.routestock.ordering.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Schema(name = "PlaceOrderRequest", description = "Request payload for confirming a cart and placing an order")
public record PlaceOrderResource(
        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Consumer (user) id", example = "2")
        Long consumerId,

        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Store id", example = "1")
        Long storeId,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "Delivery type: DELIVERY or PICKUP", example = "DELIVERY")
        String deliveryType,

        @Schema(description = "Street (required for DELIVERY)", example = "Av. Brasil 456")
        String street,

        @Schema(description = "District (required for DELIVERY)", example = "Jesus Maria")
        String district,

        @Schema(description = "Reference note", example = "Puerta azul")
        String reference,

        @NotEmpty(message = "{validation.not-blank}")
        @Valid
        @Schema(description = "Order items")
        List<PlaceOrderItemResource> items
) {
}
