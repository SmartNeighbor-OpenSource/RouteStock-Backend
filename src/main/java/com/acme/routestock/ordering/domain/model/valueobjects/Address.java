package com.acme.routestock.ordering.domain.model.valueobjects;

/**
 * Delivery address (Direccion) of an order. Only required for DELIVERY orders.
 *
 * @param street   street and number
 * @param district district
 * @param reference optional reference note
 */
public record Address(String street, String district, String reference) {
    public Address {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street must not be null or blank");
        }
        if (district == null || district.isBlank()) {
            throw new IllegalArgumentException("District must not be null or blank");
        }
    }
}
