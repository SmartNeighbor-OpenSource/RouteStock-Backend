package com.acme.routestock.inventory.domain.model.queries;

/**
 * Search available products by (partial) name, supporting the consumer
 * "Busqueda por Cercania / por nombre" use case.
 */
public record SearchProductsByNameQuery(String name) {
}
