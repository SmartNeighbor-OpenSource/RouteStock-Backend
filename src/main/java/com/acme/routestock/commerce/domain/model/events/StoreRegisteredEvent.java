package com.acme.routestock.commerce.domain.model.events;

import com.acme.routestock.commerce.domain.model.aggregates.Store;

/**
 * Domain event published when a new {@link Store} is registered and persisted.
 */
public record StoreRegisteredEvent(Long storeId, Long merchantId, String name) {

    public static StoreRegisteredEvent from(Store store) {
        return new StoreRegisteredEvent(store.getId(), store.getMerchantId().value(), store.getName());
    }
}
