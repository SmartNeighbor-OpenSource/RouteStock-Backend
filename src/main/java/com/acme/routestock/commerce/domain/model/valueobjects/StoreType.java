package com.acme.routestock.commerce.domain.model.valueobjects;

/**
 * Type of commerce registered in RouteStock.
 *
 * <ul>
 *   <li>{@code BODEGA} - Bodega / comercio local con establecimiento fijo.</li>
 *   <li>{@code LOCAL_SHOP} - Pequeno comercio local.</li>
 *   <li>{@code STREET_VENDOR} - Vendedor ambulante sin local fijo.</li>
 * </ul>
 */
public enum StoreType {
    BODEGA,
    LOCAL_SHOP,
    STREET_VENDOR
}
