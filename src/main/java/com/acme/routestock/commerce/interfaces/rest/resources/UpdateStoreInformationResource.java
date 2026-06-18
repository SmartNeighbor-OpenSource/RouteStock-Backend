package com.acme.routestock.commerce.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(name = "UpdateStoreInformationRequest", description = "Request payload for updating store information")
public record UpdateStoreInformationResource(
        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "Store name", example = "Bodega Don Carlos")
        String name,

        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Latitude", example = "-12.0464")
        Double latitude,

        @NotNull(message = "{validation.not-blank}")
        @Schema(description = "Longitude", example = "-77.0428")
        Double longitude,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "Readable address", example = "Av. Arequipa 123, Lima")
        String address
) {
}
