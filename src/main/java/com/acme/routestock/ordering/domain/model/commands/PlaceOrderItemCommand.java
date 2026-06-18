package com.acme.routestock.ordering.domain.model.commands;

import java.math.BigDecimal;

/**
 * A single requested line used inside {@link PlaceOrderCommand}.
 */
public record PlaceOrderItemCommand(Long productId, String productName, BigDecimal unitPrice, int quantity) {
}
