package com.acme.routestock.inventory.domain.model.commands;

import java.math.BigDecimal;

/**
 * Command to add a new product to a store's inventory.
 */
public record AddProductToInventoryCommand(Long storeId,
                                           String name,
                                           String description,
                                           BigDecimal price,
                                           String currency,
                                           int stock) {
}
