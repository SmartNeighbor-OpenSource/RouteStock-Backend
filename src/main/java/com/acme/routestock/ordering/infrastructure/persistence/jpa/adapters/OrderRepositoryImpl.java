package com.acme.routestock.ordering.infrastructure.persistence.jpa.adapters;

import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.valueobjects.ConsumerId;
import com.acme.routestock.ordering.domain.model.valueobjects.StoreId;
import com.acme.routestock.ordering.domain.repositories.OrderRepository;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.assemblers.OrderPersistenceAssembler;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.repositories.OrderPersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final OrderPersistenceRepository orderPersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public OrderRepositoryImpl(OrderPersistenceRepository orderPersistenceRepository, ApplicationEventPublisher eventPublisher) {
        this.orderPersistenceRepository = orderPersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderPersistenceRepository.findById(id).map(OrderPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<Order> findByConsumerId(Long consumerId) {
        return orderPersistenceRepository.findByConsumerId(new ConsumerId(consumerId)).stream()
                .map(OrderPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public List<Order> findByStoreId(Long storeId) {
        return orderPersistenceRepository.findByStoreId(new StoreId(storeId)).stream()
                .map(OrderPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public Order save(Order order) {
        boolean isNew = order.getId() == null;
        var savedEntity = orderPersistenceRepository.save(OrderPersistenceAssembler.toPersistenceFromDomain(order));
        var savedOrder = OrderPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedOrder.onPlaced();
            savedOrder.domainEvents().forEach(eventPublisher::publishEvent);
            savedOrder.clearDomainEvents();
        }
        return savedOrder;
    }
}
