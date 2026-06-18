package com.acme.routestock.commerce.application.acl;

import com.acme.routestock.commerce.application.queryservices.StoreQueryService;
import com.acme.routestock.commerce.domain.model.queries.GetStoreByIdQuery;
import com.acme.routestock.commerce.interfaces.acl.CommerceContextFacade;
import org.springframework.stereotype.Service;

/**
 * Application-layer implementation of the Commerce ACL facade.
 */
@Service
public class CommerceContextFacadeImpl implements CommerceContextFacade {
    private final StoreQueryService storeQueryService;

    public CommerceContextFacadeImpl(StoreQueryService storeQueryService) {
        this.storeQueryService = storeQueryService;
    }

    @Override
    public boolean existsStoreById(Long storeId) {
        return storeQueryService.handle(new GetStoreByIdQuery(storeId)).isPresent();
    }

    @Override
    public Long fetchMerchantIdByStoreId(Long storeId) {
        return storeQueryService.handle(new GetStoreByIdQuery(storeId))
                .map(store -> store.getMerchantId().value())
                .orElse(0L);
    }
}
