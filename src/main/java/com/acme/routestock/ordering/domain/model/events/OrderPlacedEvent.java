package com.acme.routestock.ordering.domain.model.events;

import com.acme.routestock.ordering.domain.model.aggregates.Order;

public record OrderPlacedEvent(Long orderId, Long consumerId, Long storeId) {

    public static OrderPlacedEvent from(Order order) {
        return new OrderPlacedEvent(order.getId(), order.getConsumerId().value(), order.getStoreId().value());
    }
}
