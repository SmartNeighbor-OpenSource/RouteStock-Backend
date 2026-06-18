package com.acme.routestock.commerce.domain.model.valueobjects;

/**
 * Reference to the owning merchant (a user id from the IAM bounded context).
 *
 * @param value the merchant (user) identifier
 */
public record MerchantId(Long value) {
    public MerchantId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("MerchantId must be a positive value");
        }
    }
}
