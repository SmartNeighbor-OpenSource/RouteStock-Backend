package com.acme.routestock.ordering.application.queryservices;

import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.queries.GetOrderByIdQuery;
import com.acme.routestock.ordering.domain.model.queries.GetOrdersByConsumerIdQuery;
import com.acme.routestock.ordering.domain.model.queries.GetOrdersByStoreIdQuery;

import java.util.List;
import java.util.Optional;

public interface OrderQueryService {
    Optional<Order> handle(GetOrderByIdQuery query);

    List<Order> handle(GetOrdersByConsumerIdQuery query);

    List<Order> handle(GetOrdersByStoreIdQuery query);
}
