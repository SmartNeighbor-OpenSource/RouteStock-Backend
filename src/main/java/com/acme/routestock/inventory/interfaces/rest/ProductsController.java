package com.acme.routestock.inventory.interfaces.rest;

import com.acme.routestock.inventory.application.commandservices.ProductCommandService;
import com.acme.routestock.inventory.application.queryservices.ProductQueryService;
import com.acme.routestock.inventory.domain.model.commands.DeleteProductCommand;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductPriceCommand;
import com.acme.routestock.inventory.domain.model.commands.UpdateProductStockCommand;
import com.acme.routestock.inventory.domain.model.queries.GetProductByIdQuery;
import com.acme.routestock.inventory.domain.model.queries.GetProductsByStoreIdQuery;
import com.acme.routestock.inventory.domain.model.queries.SearchProductsByNameQuery;
import com.acme.routestock.inventory.interfaces.rest.resources.AddProductResource;
import com.acme.routestock.inventory.interfaces.rest.resources.ProductResource;
import com.acme.routestock.inventory.interfaces.rest.resources.UpdateProductPriceResource;
import com.acme.routestock.inventory.interfaces.rest.resources.UpdateProductResource;
import com.acme.routestock.inventory.interfaces.rest.resources.UpdateProductStockResource;
import com.acme.routestock.inventory.interfaces.rest.transform.AddProductCommandFromResourceAssembler;
import com.acme.routestock.inventory.interfaces.rest.transform.ProductResourceFromEntityAssembler;
import com.acme.routestock.inventory.interfaces.rest.transform.UpdateProductCommandFromResourceAssembler;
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
@RequestMapping(value = "/api/v1/products", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Products", description = "Inventory / product management endpoints")
public class ProductsController {

    private final ProductCommandService productCommandService;
    private final ProductQueryService productQueryService;

    public ProductsController(ProductCommandService productCommandService, ProductQueryService productQueryService) {
        this.productCommandService = productCommandService;
        this.productQueryService = productQueryService;
    }

    @PostMapping
    @Operation(summary = "Add a product", description = "Adds a product to a store's inventory.")
    public ResponseEntity<?> addProduct(@Valid @RequestBody AddProductResource resource) {
        var command = AddProductCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = productCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, ProductResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }

    @PutMapping("/{productId}")
    @Operation(summary = "Update product", description = "Fully updates a product's name, description, price and stock.")
    public ResponseEntity<?> updateProduct(@PathVariable Long productId,
                                           @Valid @RequestBody UpdateProductResource resource) {
        var command = UpdateProductCommandFromResourceAssembler.toCommandFromResource(productId, resource);
        var result = productCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, ProductResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.OK);
    }

    @PatchMapping("/{productId}/price")
    @Operation(summary = "Update product price")
    public ResponseEntity<?> updatePrice(@PathVariable Long productId,
                                         @Valid @RequestBody UpdateProductPriceResource resource) {
        var result = productCommandService.handle(
                new UpdateProductPriceCommand(productId, resource.price(), resource.currency()));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, ProductResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.OK);
    }

    @PatchMapping("/{productId}/stock")
    @Operation(summary = "Update product stock", description = "Updates stock; availability is derived automatically.")
    public ResponseEntity<?> updateStock(@PathVariable Long productId,
                                         @Valid @RequestBody UpdateProductStockResource resource) {
        var result = productCommandService.handle(new UpdateProductStockCommand(productId, resource.stock()));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, ProductResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.OK);
    }

    @DeleteMapping("/{productId}")
    @Operation(summary = "Delete a product")
    public ResponseEntity<?> deleteProduct(@PathVariable Long productId) {
        var result = productCommandService.handle(new DeleteProductCommand(productId));
        if (result.isFailure()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(result.failure().get());
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{productId}")
    @Operation(summary = "Get product by ID")
    public ResponseEntity<?> getProductById(@PathVariable Long productId) {
        var product = productQueryService.handle(new GetProductByIdQuery(productId));
        if (product.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Product", productId.toString()));
        }
        return ResponseEntity.ok(ProductResourceFromEntityAssembler.toResourceFromEntity(product.get()));
    }

    @GetMapping
    @Operation(summary = "List or search products",
            description = "Use 'storeId' to list a store's inventory, or 'name' to search available products by name.")
    public ResponseEntity<List<ProductResource>> getProducts(
            @RequestParam(value = "storeId", required = false) Long storeId,
            @RequestParam(value = "name", required = false) String name) {
        List<ProductResource> resources;
        if (storeId != null) {
            resources = productQueryService.handle(new GetProductsByStoreIdQuery(storeId)).stream()
                    .map(ProductResourceFromEntityAssembler::toResourceFromEntity).toList();
        } else if (name != null && !name.isBlank()) {
            resources = productQueryService.handle(new SearchProductsByNameQuery(name)).stream()
                    .map(ProductResourceFromEntityAssembler::toResourceFromEntity).toList();
        } else {
            resources = List.of();
        }
        return ResponseEntity.ok(resources);
    }
}