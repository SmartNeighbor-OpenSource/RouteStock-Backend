package com.acme.routestock.inventory.domain.model.commands;

import java.math.BigDecimal;

public record UpdateProductCommand(Long productId,
                                   String name,
                                   String description,
                                   BigDecimal price,
                                   String currency,
                                   int stock) {
}