package com.acme.routestock.ordering.application.internal.commandservices;

import com.acme.routestock.commerce.interfaces.acl.CommerceContextFacade;
import com.acme.routestock.iam.interfaces.acl.IamContextFacade;
import com.acme.routestock.ordering.application.commandservices.OrderCommandService;
import com.acme.routestock.ordering.domain.model.aggregates.Order;
import com.acme.routestock.ordering.domain.model.commands.PlaceOrderCommand;
import com.acme.routestock.ordering.domain.model.commands.UpdateOrderStatusCommand;
import com.acme.routestock.ordering.domain.repositories.OrderRepository;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;
import org.springframework.stereotype.Service;

@Service
public class OrderCommandServiceImpl implements OrderCommandService {
    private final OrderRepository orderRepository;
    private final IamContextFacade iamContextFacade;
    private final CommerceContextFacade commerceContextFacade;

    public OrderCommandServiceImpl(OrderRepository orderRepository,
                                   IamContextFacade iamContextFacade,
                                   CommerceContextFacade commerceContextFacade) {
        this.orderRepository = orderRepository;
        this.iamContextFacade = iamContextFacade;
        this.commerceContextFacade = commerceContextFacade;
    }

    @Override
    public Result<Order, ApplicationError> handle(PlaceOrderCommand command) {
        try {
            // ACL: validate consumer (IAM) and store (Commerce) exist
            if (!iamContextFacade.existsUserById(command.consumerId())) {
                return Result.failure(ApplicationError.notFound("User", command.consumerId().toString()));
            }
            if (!commerceContextFacade.existsStoreById(command.storeId())) {
                return Result.failure(ApplicationError.notFound("Store", command.storeId().toString()));
            }
            if (command.items() == null || command.items().isEmpty()) {
                return Result.failure(ApplicationError.validationError("items", "An order must contain at least one item"));
            }
            var order = new Order(command);
            return Result.success(orderRepository.save(order));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Order", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Order placement", e.getMessage()));
        }
    }

    @Override
    public Result<Order, ApplicationError> handle(UpdateOrderStatusCommand command) {
        try {
            var existing = orderRepository.findById(command.orderId());
            if (existing.isEmpty()) {
                return Result.failure(ApplicationError.notFound("Order", command.orderId().toString()));
            }
            var order = existing.get();
            order.updateStatus(command.status());
            return Result.success(orderRepository.save(order));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Order", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Order status update", e.getMessage()));
        }
    }
}
