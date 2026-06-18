package com.acme.routestock.ordering.domain.model.valueobjects;

/**
 * Reference to the store (from the Commerce bounded context) the order is placed at.
 */
public record StoreId(Long value) {
    public StoreId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("StoreId must be a positive value");
        }
    }
}
