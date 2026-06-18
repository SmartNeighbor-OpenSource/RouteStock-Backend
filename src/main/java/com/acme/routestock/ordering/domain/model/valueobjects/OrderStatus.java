package com.acme.routestock.ordering.domain.model.valueobjects;

/**
 * Lifecycle status (Estado del Pedido) of an order.
 */
public enum OrderStatus {
    PENDING,
    READY,
    DELIVERED,
    CANCELLED
}
