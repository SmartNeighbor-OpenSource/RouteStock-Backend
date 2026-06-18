package com.acme.routestock.commerce.application.queryservices;

import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.queries.GetAllStoresQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoreByIdQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoresByMerchantIdQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoresByTypeQuery;

import java.util.List;
import java.util.Optional;

public interface StoreQueryService {
    Optional<Store> handle(GetStoreByIdQuery query);

    List<Store> handle(GetAllStoresQuery query);

    List<Store> handle(GetStoresByMerchantIdQuery query);

    List<Store> handle(GetStoresByTypeQuery query);
}
