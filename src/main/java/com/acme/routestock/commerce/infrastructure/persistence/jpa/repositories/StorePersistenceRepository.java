package com.acme.routestock.commerce.infrastructure.persistence.jpa.repositories;

import com.acme.routestock.commerce.domain.model.valueobjects.MerchantId;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.entities.StorePersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StorePersistenceRepository extends JpaRepository<StorePersistenceEntity, Long> {

    List<StorePersistenceEntity> findByMerchantId(MerchantId merchantId);

    List<StorePersistenceEntity> findByStoreType(StoreType storeType);
}
