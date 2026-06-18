package com.acme.routestock.ordering.domain.model.aggregates;

import com.acme.routestock.ordering.domain.model.commands.PlaceOrderCommand;
import com.acme.routestock.ordering.domain.model.entities.OrderItem;
import com.acme.routestock.ordering.domain.model.events.OrderPlacedEvent;
import com.acme.routestock.ordering.domain.model.valueobjects.Address;
import com.acme.routestock.ordering.domain.model.valueobjects.ConsumerId;
import com.acme.routestock.ordering.domain.model.valueobjects.DeliveryType;
import com.acme.routestock.ordering.domain.model.valueobjects.OrderStatus;
import com.acme.routestock.ordering.domain.model.valueobjects.StoreId;
import com.acme.routestock.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Order aggregate root.
 *
 * <p>Represents a consumer's confirmed purchase (Pedido) from a store. Holds its
 * items, delivery type, optional delivery address and lifecycle status.</p>
 */
@Getter
public class Order extends AbstractDomainAggregateRoot<Order> {

    @Setter
    private Long id;

    private ConsumerId consumerId;
    private StoreId storeId;
    private DeliveryType deliveryType;
    private Address deliveryAddress;
    private OrderStatus status;
    private final List<OrderItem> items = new ArrayList<>();

    public Order(Long id, ConsumerId consumerId, StoreId storeId, DeliveryType deliveryType,
                 Address deliveryAddress, OrderStatus status, List<OrderItem> items) {
        this.id = id;
        this.consumerId = Objects.requireNonNull(consumerId, "consumerId must not be null");
        this.storeId = Objects.requireNonNull(storeId, "storeId must not be null");
        this.deliveryType = Objects.requireNonNull(deliveryType, "deliveryType must not be null");
        this.deliveryAddress = deliveryAddress;
        this.status = status == null ? OrderStatus.PENDING : status;
        if (items != null) {
            this.items.addAll(items);
        }
        validateDeliveryAddress();
    }

    public Order(ConsumerId consumerId, StoreId storeId, DeliveryType deliveryType, Address deliveryAddress) {
        this(null, consumerId, storeId, deliveryType, deliveryAddress, OrderStatus.PENDING, new ArrayList<>());
    }

    public Order(PlaceOrderCommand command) {
        this(new ConsumerId(command.consumerId()),
                new StoreId(command.storeId()),
                command.deliveryType(),
                command.deliveryType() == DeliveryType.DELIVERY
                        ? new Address(command.street(), command.district(), command.reference())
                        : null);
        command.items().forEach(i -> addItem(new OrderItem(i.productId(), i.productName(), i.unitPrice(), i.quantity())));
        if (this.items.isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one item");
        }
    }

    public Order addItem(OrderItem item) {
        this.items.add(Objects.requireNonNull(item, "item must not be null"));
        return this;
    }

    public Order updateStatus(OrderStatus newStatus) {
        this.status = Objects.requireNonNull(newStatus, "status must not be null");
        return this;
    }

    public BigDecimal getTotal() {
        return items.stream().map(OrderItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void onPlaced() { registerDomainEvent(OrderPlacedEvent.from(this)); }

    private void validateDeliveryAddress() {
        if (deliveryType == DeliveryType.DELIVERY && deliveryAddress == null) {
            throw new IllegalArgumentException("A delivery address is required for DELIVERY orders");
        }
    }
}
