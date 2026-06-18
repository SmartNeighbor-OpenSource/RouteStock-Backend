package com.acme.routestock.inventory.interfaces.rest.transform;

import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.interfaces.rest.resources.ProductResource;

public class ProductResourceFromEntityAssembler {
    public static ProductResource toResourceFromEntity(Product entity) {
        return new ProductResource(
                entity.getId(),
                entity.getStoreId().value(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice().amount(),
                entity.getPrice().currency(),
                entity.getStock(),
                entity.getAvailability().name());
    }
}
