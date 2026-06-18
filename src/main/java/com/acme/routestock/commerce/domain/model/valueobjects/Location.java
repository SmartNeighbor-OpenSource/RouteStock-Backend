package com.acme.routestock.commerce.domain.model.valueobjects;

/**
 * Geographic location (Ubicacion) of a store, used to determine proximity
 * and calculate delivery routes.
 *
 * @param latitude  geographic latitude
 * @param longitude geographic longitude
 * @param address   human-readable address
 */
public record Location(Double latitude, Double longitude, String address) {
    public Location {
        if (latitude == null || latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }
        if (longitude == null || longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address must not be null or blank");
        }
    }
}
