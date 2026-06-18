package com.acme.routestock.ordering.domain.model.entities;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * OrderItem entity: a line within an order referencing a product, with the
 * quantity requested and the unit price captured at order time.
 */
@Getter
public class OrderItem {
    private Long id;
    private final Long productId;
    private final String productName;
    private final BigDecimal unitPrice;
    private final int quantity;

    public OrderItem(Long id, Long productId, String productName, BigDecimal unitPrice, int quantity) {
        this.id = id;
        this.productId = Objects.requireNonNull(productId, "productId must not be null");
        this.productName = productName == null ? "" : productName;
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("unitPrice must not be null or negative");
        }
        this.unitPrice = unitPrice;
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        this.quantity = quantity;
    }

    public OrderItem(Long productId, String productName, BigDecimal unitPrice, int quantity) {
        this(null, productId, productName, unitPrice, quantity);
    }

    public void assignId(Long id) { this.id = id; }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
