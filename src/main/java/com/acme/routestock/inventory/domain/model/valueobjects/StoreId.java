package com.acme.routestock.inventory.domain.model.valueobjects;

/**
 * Reference to the store (from the Commerce bounded context) that owns a product.
 *
 * @param value the store identifier
 */
public record StoreId(Long value) {
    public StoreId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("StoreId must be a positive value");
        }
    }
}
