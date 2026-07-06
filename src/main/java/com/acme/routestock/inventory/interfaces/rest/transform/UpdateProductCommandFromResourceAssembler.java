package com.acme.routestock.inventory.interfaces.rest.transform;

import com.acme.routestock.inventory.domain.model.commands.UpdateProductCommand;
import com.acme.routestock.inventory.interfaces.rest.resources.UpdateProductResource;

public class UpdateProductCommandFromResourceAssembler {
    public static UpdateProductCommand toCommandFromResource(Long productId, UpdateProductResource resource) {
        return new UpdateProductCommand(
                productId,
                resource.name(),
                resource.description(),
                resource.price(),
                resource.currency(),
                resource.stock());
    }
}