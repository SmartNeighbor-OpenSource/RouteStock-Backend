package com.acme.routestock.inventory.application.internal.commandservices;

import com.acme.routestock.inventory.domain.model.commands.UpdateProductCommand;
import com.acme.routestock.commerce.interfaces.acl.CommerceContextFacade;
import com.acme.routestock.inventory.application.commandservices.ProductCommandService;
import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.domain.model.commands.AddProductToInventoryCommand;
import com.acme.routestock.inventory.domain.model.commands.DeleteProductCommand;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductPriceCommand;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductStockCommand;
import com.acme.routestock.inventory.domain.repositories.ProductRepository;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;
import org.springframework.stereotype.Service;

@Service
public class ProductCommandServiceImpl implements ProductCommandService {
    private final ProductRepository productRepository;
    private final CommerceContextFacade commerceContextFacade;

    public ProductCommandServiceImpl(ProductRepository productRepository, CommerceContextFacade commerceContextFacade) {
        this.productRepository = productRepository;
        this.commerceContextFacade = commerceContextFacade;
    }

    @Override
    public Result<Product, ApplicationError> handle(AddProductToInventoryCommand command) {
        try {
            // ACL: the owning store must exist in the Commerce context
            if (!commerceContextFacade.existsStoreById(command.storeId())) {
                return Result.failure(ApplicationError.notFound("Store", command.storeId().toString()));
            }
            var product = new Product(command);
            return Result.success(productRepository.save(product));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Product", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Product creation", e.getMessage()));
        }
    }

    @Override
    public Result<Product, ApplicationError> handle(UpdateProductPriceCommand command) {
        try {
            var existing = productRepository.findById(command.productId());
            if (existing.isEmpty()) {
                return Result.failure(ApplicationError.notFound("Product", command.productId().toString()));
            }
            var product = existing.get();
            product.updatePrice(command.price(), command.currency());
            return Result.success(productRepository.save(product));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Product", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Product price update", e.getMessage()));
        }
    }

    @Override
    public Result<Product, ApplicationError> handle(UpdateProductStockCommand command) {
        try {
            var existing = productRepository.findById(command.productId());
            if (existing.isEmpty()) {
                return Result.failure(ApplicationError.notFound("Product", command.productId().toString()));
            }
            var product = existing.get();
            product.updateStock(command.stock());
            return Result.success(productRepository.save(product));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Product", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Product stock update", e.getMessage()));
        }
    }

    @Override
    public Result<Boolean, ApplicationError> handle(DeleteProductCommand command) {
        try {
            if (!productRepository.existsById(command.productId())) {
                return Result.failure(ApplicationError.notFound("Product", command.productId().toString()));
            }
            productRepository.deleteById(command.productId());
            return Result.success(true);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Product deletion", e.getMessage()));
        }
    }

    @Override
    public Result<Product, ApplicationError> handle(UpdateProductCommand command) {
        try {
            var existing = productRepository.findById(command.productId());
            if (existing.isEmpty()) {
                return Result.failure(ApplicationError.notFound("Product", command.productId().toString()));
            }
            var product = existing.get();
            product.updateDetails(command.name(), command.description(), command.price(), command.currency(), command.stock());
            return Result.success(productRepository.save(product));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Product", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Product update", e.getMessage()));
        }
    }
}
