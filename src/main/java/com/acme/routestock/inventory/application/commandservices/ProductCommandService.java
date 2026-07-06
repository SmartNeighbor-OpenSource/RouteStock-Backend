package com.acme.routestock.inventory.application.commandservices;

import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.domain.model.commands.AddProductToInventoryCommand;
import com.acme.routestock.inventory.domain.model.commands.DeleteProductCommand;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductPriceCommand;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductStockCommand;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductCommand;

public interface ProductCommandService {
    Result<Product, ApplicationError> handle(AddProductToInventoryCommand command);

    Result<Product, ApplicationError> handle(UpdateProductPriceCommand command);

    Result<Product, ApplicationError> handle(UpdateProductStockCommand command);

    Result<Boolean, ApplicationError> handle(DeleteProductCommand command);

    Result<Product, ApplicationError> handle(UpdateProductCommand command);
}
