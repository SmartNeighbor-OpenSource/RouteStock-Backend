package com.acme.routestock.commerce.domain.model.queries;

import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;

public record GetStoresByTypeQuery(StoreType storeType) {
}
