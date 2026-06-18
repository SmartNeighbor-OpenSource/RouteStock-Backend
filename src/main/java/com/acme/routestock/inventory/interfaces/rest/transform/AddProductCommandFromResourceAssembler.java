package com.acme.routestock.inventory.interfaces.rest.transform;

import com.acme.routestock.inventory.domain.model.commands.AddProductToInventoryCommand;
import com.acme.routestock.inventory.interfaces.rest.resources.AddProductResource;

public class AddProductCommandFromResourceAssembler {
    public static AddProductToInventoryCommand toCommandFromResource(AddProductResource resource) {
        return new AddProductToInventoryCommand(
                resource.storeId(),
                resource.name(),
                resource.description(),
                resource.price(),
                resource.currency(),
                resource.stock());
    }
}
