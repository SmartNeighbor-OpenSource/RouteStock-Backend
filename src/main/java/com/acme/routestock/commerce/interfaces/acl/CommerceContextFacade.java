package com.acme.routestock.commerce.interfaces.acl;

/**
 * ACL facade that exposes Commerce bounded context capabilities to other contexts.
 */
public interface CommerceContextFacade {

    /**
     * Checks whether a store with the given id exists.
     *
     * @param storeId the store identifier
     * @return {@code true} when the store exists
     */
    boolean existsStoreById(Long storeId);

    /**
     * Fetches the owning merchant id of a store.
     *
     * @param storeId the store identifier
     * @return the merchant id, or {@code 0L} when the store does not exist
     */
    Long fetchMerchantIdByStoreId(Long storeId);
}
