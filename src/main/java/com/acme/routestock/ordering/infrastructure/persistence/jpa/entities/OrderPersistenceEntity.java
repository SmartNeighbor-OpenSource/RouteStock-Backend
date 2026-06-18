package com.acme.routestock.ordering.infrastructure.persistence.jpa.entities;

import com.acme.routestock.ordering.domain.model.valueobjects.ConsumerId;
import com.acme.routestock.ordering.domain.model.valueobjects.DeliveryType;
import com.acme.routestock.ordering.domain.model.valueobjects.OrderStatus;
import com.acme.routestock.ordering.domain.model.valueobjects.StoreId;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.converters.ConsumerIdPersistenceConverter;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.converters.StoreIdPersistenceConverter;
import com.acme.routestock.ordering.infrastructure.persistence.jpa.embeddables.AddressPersistenceEmbeddable;
import com.acme.routestock.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class OrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = ConsumerIdPersistenceConverter.class)
    @Column(name = "consumer_id", nullable = false)
    private ConsumerId consumerId;

    @Convert(converter = StoreIdPersistenceConverter.class)
    @Column(name = "store_id", nullable = false)
    private StoreId storeId;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_type", nullable = false)
    private DeliveryType deliveryType;

    @Embedded
    private AddressPersistenceEmbeddable deliveryAddress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItemPersistenceEntity> items = new ArrayList<>();

    public void addItem(OrderItemPersistenceEntity item) {
        item.setOrder(this);
        this.items.add(item);
    }
}
