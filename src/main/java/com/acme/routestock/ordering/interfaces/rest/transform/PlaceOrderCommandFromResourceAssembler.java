package com.acme.routestock.ordering.interfaces.rest.transform;

import com.acme.routestock.ordering.domain.model.commands.PlaceOrderCommand;
import com.acme.routestock.ordering.domain.model.commands.PlaceOrderItemCommand;
import com.acme.routestock.ordering.domain.model.valueobjects.DeliveryType;
import com.acme.routestock.ordering.interfaces.rest.resources.PlaceOrderResource;

import java.util.List;

public class PlaceOrderCommandFromResourceAssembler {
    public static PlaceOrderCommand toCommandFromResource(PlaceOrderResource resource) {
        DeliveryType deliveryType;
        try {
            deliveryType = DeliveryType.valueOf(resource.deliveryType().trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("deliveryType must be one of DELIVERY or PICKUP");
        }
        List<PlaceOrderItemCommand> items = resource.items().stream()
                .map(i -> new PlaceOrderItemCommand(i.productId(), i.productName(), i.unitPrice(), i.quantity()))
                .toList();
        return new PlaceOrderCommand(
                resource.consumerId(),
                resource.storeId(),
                deliveryType,
                resource.street(),
                resource.district(),
                resource.reference(),
                items);
    }
}
