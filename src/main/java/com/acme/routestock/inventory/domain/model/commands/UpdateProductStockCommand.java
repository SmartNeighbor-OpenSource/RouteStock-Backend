package com.acme.routestock.inventory.domain.model.commands;

public record UpdateProductStockCommand(Long productId, int stock) {
}
