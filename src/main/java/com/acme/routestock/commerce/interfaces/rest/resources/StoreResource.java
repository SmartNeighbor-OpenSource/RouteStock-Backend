package com.acme.routestock.commerce.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "StoreResponse", description = "Store information response")
public record StoreResource(
        @Schema(description = "Store unique identifier", example = "1")
        Long id,

        @Schema(description = "Owning merchant id", example = "1")
        Long merchantId,

        @Schema(description = "Store name", example = "Bodega Don Carlos")
        String name,

        @Schema(description = "Store type", example = "BODEGA")
        String storeType,

        @Schema(description = "Latitude", example = "-12.0464")
        Double latitude,

        @Schema(description = "Longitude", example = "-77.0428")
        Double longitude,

        @Schema(description = "Readable address", example = "Av. Arequipa 123, Lima")
        String address,

        @Schema(description = "Average rating", example = "4.5")
        double ratingAverage,

        @Schema(description = "Number of reviews", example = "10")
        int reviewsCount
) {
}
