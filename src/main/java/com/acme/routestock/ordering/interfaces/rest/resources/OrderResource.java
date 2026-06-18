package com.acme.routestock.ordering.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(name = "OrderResponse", description = "Order information response")
public record OrderResource(
        Long id,
        Long consumerId,
        Long storeId,
        String deliveryType,
        String street,
        String district,
        String reference,
        String status,
        BigDecimal total,
        List<OrderItemResource> items
) {
}
