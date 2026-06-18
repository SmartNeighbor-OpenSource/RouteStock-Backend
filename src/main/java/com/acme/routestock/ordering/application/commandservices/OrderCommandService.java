package com.acme.routestock.ordering.application.commandservices;

import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.commands.PlaceOrderCommand;
import com.acme.routestock.ordering.domain.model.commands.UpdateOrderStatusCommand;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;

public interface OrderCommandService {
    Result<Order, ApplicationError> handle(PlaceOrderCommand command);

    Result<Order, ApplicationError> handle(UpdateOrderStatusCommand command);
}
