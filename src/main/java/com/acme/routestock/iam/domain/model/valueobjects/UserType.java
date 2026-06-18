package com.acme.routestock.iam.domain.model.valueobjects;

/**
 * Type of user registered in RouteStock.
 *
 * <ul>
 *   <li>{@code MERCHANT} - Comerciante: dueno de una bodega, comercio local o puesto ambulante.</li>
 *   <li>{@code CONSUMER} - Consumidor: usuario final que busca y adquiere productos cercanos.</li>
 * </ul>
 */
public enum UserType {
    MERCHANT,
    CONSUMER
}
