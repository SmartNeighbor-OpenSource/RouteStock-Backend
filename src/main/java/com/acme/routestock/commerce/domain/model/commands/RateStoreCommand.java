package com.acme.routestock.commerce.domain.model.commands;

/**
 * Command for a consumer to rate a store with a 1..5 star score.
 */
public record RateStoreCommand(Long storeId, int score) {
}
