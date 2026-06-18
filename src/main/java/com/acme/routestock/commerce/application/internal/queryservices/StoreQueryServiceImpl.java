package com.acme.routestock.commerce.application.internal.queryservices;

import com.acme.routestock.commerce.application.queryservices.StoreQueryService;
import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.queries.GetAllStoresQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoreByIdQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoresByMerchantIdQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoresByTypeQuery;
import com.acme.routestock.commerce.domain.repositories.StoreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StoreQueryServiceImpl implements StoreQueryService {
    private final StoreRepository storeRepository;

    public StoreQueryServiceImpl(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @Override
    public Optional<Store> handle(GetStoreByIdQuery query) {
        return storeRepository.findById(query.storeId());
    }

    @Override
    public List<Store> handle(GetAllStoresQuery query) {
        return storeRepository.findAll();
    }

    @Override
    public List<Store> handle(GetStoresByMerchantIdQuery query) {
        return storeRepository.findByMerchantId(query.merchantId());
    }

    @Override
    public List<Store> handle(GetStoresByTypeQuery query) {
        return storeRepository.findByStoreType(query.storeType());
    }
}
