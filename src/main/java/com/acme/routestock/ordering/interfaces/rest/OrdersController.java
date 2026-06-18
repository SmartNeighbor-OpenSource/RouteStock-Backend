package com.acme.routestock.ordering.interfaces.rest;

import com.acme.routestock.ordering.application.commandservices.OrderCommandService;
import com.acme.routestock.ordering.application.queryservices.OrderQueryService;
import com.acme.routestock.ordering.domain.model.commands.UpdateOrderStatusCommand;
import com.acme.routestock.ordering.domain.model.queries.GetOrderByIdQuery;
import com.acme.routestock.ordering.domain.model.queries.GetOrdersByConsumerIdQuery;
import com.acme.routestock.ordering.domain.model.queries.GetOrdersByStoreIdQuery;
import com.acme.routestock.ordering.domain.model.valueobjects.OrderStatus;
import com.acme.routestock.ordering.interfaces.rest.resources.OrderResource;
import com.acme.routestock.ordering.interfaces.rest.resources.PlaceOrderResource;
import com.acme.routestock.ordering.interfaces.rest.resources.UpdateOrderStatusResource;
import com.acme.routestock.ordering.interfaces.rest.transform.OrderResourceFromEntityAssembler;
import com.acme.routestock.ordering.interfaces.rest.transform.PlaceOrderCommandFromResourceAssembler;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.interfaces.rest.transform.ErrorResponseAssembler;
import com.acme.routestock.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Orders", description = "Ordering (cart and order) endpoints")
public class OrdersController {

    private final OrderCommandService orderCommandService;
    private final OrderQueryService orderQueryService;

    public OrdersController(OrderCommandService orderCommandService, OrderQueryService orderQueryService) {
        this.orderCommandService = orderCommandService;
        this.orderQueryService = orderQueryService;
    }

    @PostMapping
    @Operation(summary = "Place an order", description = "Confirms a cart and creates a PENDING order.")
    public ResponseEntity<?> placeOrder(@Valid @RequestBody PlaceOrderResource resource) {
        var command = PlaceOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = orderCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, OrderResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }

    @PatchMapping("/{orderId}/status")
    @Operation(summary = "Update order status", description = "Updates the lifecycle status of an order.")
    public ResponseEntity<?> updateStatus(@PathVariable Long orderId,
                                          @Valid @RequestBody UpdateOrderStatusResource resource) {
        OrderStatus status;
        try {
            status = OrderStatus.valueOf(resource.status().trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("status", "status must be one of PENDING, READY, DELIVERED or CANCELLED"));
        }
        var result = orderCommandService.handle(new UpdateOrderStatusCommand(orderId, status));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, OrderResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.OK);
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<?> getOrderById(@PathVariable Long orderId) {
        var order = orderQueryService.handle(new GetOrderByIdQuery(orderId));
        if (order.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Order", orderId.toString()));
        }
        return ResponseEntity.ok(OrderResourceFromEntityAssembler.toResourceFromEntity(order.get()));
    }

    @GetMapping
    @Operation(summary = "List orders", description = "Filter by 'consumerId' (mis pedidos) or 'storeId' (pedidos entrantes).")
    public ResponseEntity<List<OrderResource>> getOrders(
            @RequestParam(value = "consumerId", required = false) Long consumerId,
            @RequestParam(value = "storeId", required = false) Long storeId) {
        List<OrderResource> resources;
        if (consumerId != null) {
            resources = orderQueryService.handle(new GetOrdersByConsumerIdQuery(consumerId)).stream()
                    .map(OrderResourceFromEntityAssembler::toResourceFromEntity).toList();
        } else if (storeId != null) {
            resources = orderQueryService.handle(new GetOrdersByStoreIdQuery(storeId)).stream()
                    .map(OrderResourceFromEntityAssembler::toResourceFromEntity).toList();
        } else {
            resources = List.of();
        }
        return ResponseEntity.ok(resources);
    }
}
