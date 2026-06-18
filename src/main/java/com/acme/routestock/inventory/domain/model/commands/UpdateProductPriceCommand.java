package com.acme.routestock.inventory.domain.model.commands;

import java.math.BigDecimal;

public record UpdateProductPriceCommand(Long productId, BigDecimal price, String currency) {
}
