package com.acme.routestock.ordering.infrastructure.persistence.jpa.assemblers;

import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.entities.OrderItem;
import com.acme.routestock.ordering.domain.model.valueobjects.Address;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.embeddables.AddressPersistenceEmbeddable;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.entities.OrderItemPersistenceEntity;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.entities.OrderPersistenceEntity;

import java.util.List;

public final class OrderPersistenceAssembler {
    private OrderPersistenceAssembler() {
    }

    public static Order toDomainFromPersistence(OrderPersistenceEntity entity) {
        List<OrderItem> items = entity.getItems().stream()
                .map(OrderPersistenceAssembler::toDomainFromPersistence)
                .toList();
        return new Order(
                entity.getId(),
                entity.getConsumerId(),
                entity.getStoreId(),
                entity.getDeliveryType(),
                toDomainFromPersistence(entity.getDeliveryAddress()),
                entity.getStatus(),
                items);
    }

    public static OrderPersistenceEntity toPersistenceFromDomain(Order order) {
        var entity = new OrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setConsumerId(order.getConsumerId());
        entity.setStoreId(order.getStoreId());
        entity.setDeliveryType(order.getDeliveryType());
        entity.setDeliveryAddress(toPersistenceFromDomain(order.getDeliveryAddress()));
        entity.setStatus(order.getStatus());
        order.getItems().forEach(item -> entity.addItem(toPersistenceFromDomain(item)));
        return entity;
    }

    public static OrderItem toDomainFromPersistence(OrderItemPersistenceEntity entity) {
        return new OrderItem(
                entity.getId(),
                entity.getProductId(),
                entity.getProductName(),
                entity.getUnitPrice(),
                entity.getQuantity());
    }

    public static OrderItemPersistenceEntity toPersistenceFromDomain(OrderItem item) {
        var entity = new OrderItemPersistenceEntity();
        if (item.getId() != null) {
            entity.setId(item.getId());
        }
        entity.setProductId(item.getProductId());
        entity.setProductName(item.getProductName());
        entity.setUnitPrice(item.getUnitPrice());
        entity.setQuantity(item.getQuantity());
        return entity;
    }

    public static Address toDomainFromPersistence(AddressPersistenceEmbeddable value) {
        if (value == null || value.getStreet() == null) {
            return null;
        }
        return new Address(value.getStreet(), value.getDistrict(), value.getReference());
    }

    public static AddressPersistenceEmbeddable toPersistenceFromDomain(Address value) {
        return value == null ? null : new AddressPersistenceEmbeddable(value.street(), value.district(), value.reference());
    }
}
