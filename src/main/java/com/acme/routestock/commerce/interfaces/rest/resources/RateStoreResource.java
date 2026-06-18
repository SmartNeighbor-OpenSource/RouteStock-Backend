package com.acme.routestock.commerce.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(name = "RateStoreRequest", description = "Request payload for rating a store (1..5 stars)")
public record RateStoreResource(
        @NotNull(message = "{validation.not-blank}")
        @Min(value = 1, message = "must be between 1 and 5")
        @Max(value = 5, message = "must be between 1 and 5")
        @Schema(description = "Score from 1 to 5", example = "4")
        Integer score
) {
}
