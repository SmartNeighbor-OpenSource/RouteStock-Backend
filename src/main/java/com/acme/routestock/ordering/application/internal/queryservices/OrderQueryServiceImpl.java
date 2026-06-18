package com.acme.routestock.ordering.application.internal.queryservices;

import com.acme.routestock.ordering.application.queryservices.OrderQueryService;
import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.queries.GetOrderByIdQuery;
import com.acme.routestock.ordering.domain.model.queries.GetOrdersByConsumerIdQuery;
import com.acme.routestock.ordering.domain.model.queries.GetOrdersByStoreIdQuery;
import com.acme.routestock.ordering.domain.repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderQueryServiceImpl implements OrderQueryService {
    private final OrderRepository orderRepository;

    public OrderQueryServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Optional<Order> handle(GetOrderByIdQuery query) {
        return orderRepository.findById(query.orderId());
    }

    @Override
    public List<Order> handle(GetOrdersByConsumerIdQuery query) {
        return orderRepository.findByConsumerId(query.consumerId());
    }

    @Override
    public List<Order> handle(GetOrdersByStoreIdQuery query) {
        return orderRepository.findByStoreId(query.storeId());
    }
}
