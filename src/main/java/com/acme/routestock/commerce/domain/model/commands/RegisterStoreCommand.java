package com.acme.routestock.commerce.domain.model.commands;

import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;

/**
 * Command to register (digitalize) a new store owned by a merchant.
 */
public record RegisterStoreCommand(Long merchantId,
                                   String name,
                                   StoreType storeType,
                                   Double latitude,
                                   Double longitude,
                                   String address) {
}
