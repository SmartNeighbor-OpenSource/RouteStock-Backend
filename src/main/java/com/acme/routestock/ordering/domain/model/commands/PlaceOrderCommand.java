package com.acme.routestock.ordering.domain.model.commands;

import com.acme.routestock.ordering.domain.model.valueobjects.DeliveryType;

import java.util.List;

/**
 * Command to confirm a cart and place an order.
 */
public record PlaceOrderCommand(Long consumerId,
                                Long storeId,
                                DeliveryType deliveryType,
                                String street,
                                String district,
                                String reference,
                                List<PlaceOrderItemCommand> items) {
}
