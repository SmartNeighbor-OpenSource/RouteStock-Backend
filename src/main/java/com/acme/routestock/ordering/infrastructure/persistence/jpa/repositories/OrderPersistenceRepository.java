package com.acme.routestock.ordering.infrastructure.persistence.jpa.repositories;

import com.acme.routestock.ordering.domain.model.valueobjects.ConsumerId;
import com.acme.routestock.ordering.domain.model.valueobjects.StoreId;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.entities.OrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderPersistenceRepository extends JpaRepository<OrderPersistenceEntity, Long> {

    List<OrderPersistenceEntity> findByConsumerId(ConsumerId consumerId);

    List<OrderPersistenceEntity> findByStoreId(StoreId storeId);
}
