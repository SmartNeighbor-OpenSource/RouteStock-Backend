package com.acme.routestock.ordering.interfaces.rest.transform;

import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.valueobjects.Address;
import com.acme.routestock.ordering.interfaces.rest.resources.OrderItemResource;
import com.acme.routestock.ordering.interfaces.rest.resources.OrderResource;

import java.util.List;

public class OrderResourceFromEntityAssembler {
    public static OrderResource toResourceFromEntity(Order entity) {
        Address address = entity.getDeliveryAddress();
        List<OrderItemResource> items = entity.getItems().stream()
                .map(i -> new OrderItemResource(i.getProductId(), i.getProductName(), i.getUnitPrice(),
                        i.getQuantity(), i.getSubtotal()))
                .toList();
        return new OrderResource(
                entity.getId(),
                entity.getConsumerId().value(),
                entity.getStoreId().value(),
                entity.getDeliveryType().name(),
                address == null ? null : address.street(),
                address == null ? null : address.district(),
                address == null ? null : address.reference(),
                entity.getStatus().name(),
                entity.getTotal(),
                items);
    }
}
