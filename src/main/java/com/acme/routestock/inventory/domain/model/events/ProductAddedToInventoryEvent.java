package com.acme.routestock.inventory.domain.model.events;

import com.acme.routestock.inventory.domain.model.aggregates.Product;

public record ProductAddedToInventoryEvent(Long productId, Long storeId, String name) {

    public static ProductAddedToInventoryEvent from(Product product) {
        return new ProductAddedToInventoryEvent(product.getId(), product.getStoreId().value(), product.getName());
    }
}
