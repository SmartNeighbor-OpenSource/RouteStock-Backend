package com.acme.routestock.commerce.interfaces.rest.transform;

import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.interfaces.rest.resources.StoreResource;

public class StoreResourceFromEntityAssembler {
    public static StoreResource toResourceFromEntity(Store entity) {
        return new StoreResource(
                entity.getId(),
                entity.getMerchantId().value(),
                entity.getName(),
                entity.getStoreType().name(),
                entity.getLocation().latitude(),
                entity.getLocation().longitude(),
                entity.getLocation().address(),
                entity.getRating().average(),
                entity.getRating().reviewsCount());
    }
}
