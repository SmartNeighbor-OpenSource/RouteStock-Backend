package com.acme.routestock.ordering.domain.model.commands;

import com.acme.routestock.ordering.domain.model.valueobjects.OrderStatus;

public record UpdateOrderStatusCommand(Long orderId, OrderStatus status) {
}
