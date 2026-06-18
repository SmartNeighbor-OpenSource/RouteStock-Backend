package com.acme.routestock.ordering.domain.model.valueobjects;

/**
 * Reference to the consumer (a user id from the IAM bounded context).
 */
public record ConsumerId(Long value) {
    public ConsumerId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("ConsumerId must be a positive value");
        }
    }
}
