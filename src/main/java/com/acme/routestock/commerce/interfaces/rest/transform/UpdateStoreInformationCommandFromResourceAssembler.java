package com.acme.routestock.commerce.interfaces.rest.transform;

import com.acme.routestock.commerce.domain.model.commands.UpdateStoreInformationCommand;
import com.acme.routestock.commerce.interfaces.rest.resources.UpdateStoreInformationResource;

public class UpdateStoreInformationCommandFromResourceAssembler {
    public static UpdateStoreInformationCommand toCommandFromResource(Long storeId, UpdateStoreInformationResource resource) {
        return new UpdateStoreInformationCommand(
                storeId,
                resource.name(),
                resource.latitude(),
                resource.longitude(),
                resource.address());
    }
}
