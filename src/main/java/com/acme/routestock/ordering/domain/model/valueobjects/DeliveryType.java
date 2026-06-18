package com.acme.routestock.ordering.domain.model.valueobjects;

/**
 * Delivery type (Tipo de Entrega) chosen by the consumer.
 *
 * <ul>
 *   <li>{@code DELIVERY} - the order is shipped to an address.</li>
 *   <li>{@code PICKUP} - the consumer picks up the order at the store.</li>
 * </ul>
 */
public enum DeliveryType {
    DELIVERY,
    PICKUP
}
