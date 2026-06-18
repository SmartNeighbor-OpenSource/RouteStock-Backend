package com.acme.routestock.inventory.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Money value object representing a product price.
 *
 * @param amount   the monetary amount (non-negative, 2 decimals)
 * @param currency ISO currency code (defaults to PEN)
 */
public record Money(BigDecimal amount, String currency) {
    public Money {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must not be null or negative");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Currency must not be null or blank");
        }
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static Money ofPen(BigDecimal amount) {
        return new Money(amount, "PEN");
    }
}
