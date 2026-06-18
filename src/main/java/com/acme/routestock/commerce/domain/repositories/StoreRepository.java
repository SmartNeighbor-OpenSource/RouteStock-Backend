package com.acme.routestock.commerce.domain.repositories;

import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;

import java.util.List;
import java.util.Optional;

public interface StoreRepository {
    Optional<Store> findById(Long id);

    List<Store> findAll();

    List<Store> findByMerchantId(Long merchantId);

    List<Store> findByStoreType(StoreType storeType);

    Store save(Store store);
}
