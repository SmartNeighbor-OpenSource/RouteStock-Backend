package com.acme.routestock.commerce.interfaces.rest.transform;

import com.acme.routestock.commerce.domain.model.commands.RegisterStoreCommand;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;
import com.acme.routestock.commerce.interfaces.rest.resources.RegisterStoreResource;

public class RegisterStoreCommandFromResourceAssembler {
    public static RegisterStoreCommand toCommandFromResource(RegisterStoreResource resource) {
        StoreType storeType;
        try {
            storeType = StoreType.valueOf(resource.storeType().trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("storeType must be one of BODEGA, LOCAL_SHOP or STREET_VENDOR");
        }
        return new RegisterStoreCommand(
                resource.merchantId(),
                resource.name(),
                storeType,
                resource.latitude(),
                resource.longitude(),
                resource.address());
    }
}
