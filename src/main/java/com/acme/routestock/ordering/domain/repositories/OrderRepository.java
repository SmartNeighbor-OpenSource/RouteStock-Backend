package com.acme.routestock.ordering.domain.repositories;

import com.acme.routestock.ordering.domain.model.aggregates.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Optional<Order> findById(Long id);

    List<Order> findByConsumerId(Long consumerId);

    List<Order> findByStoreId(Long storeId);

    Order save(Order order);
}
