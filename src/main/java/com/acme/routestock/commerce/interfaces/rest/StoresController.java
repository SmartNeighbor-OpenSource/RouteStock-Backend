package com.acme.routestock.commerce.interfaces.rest;

import com.acme.routestock.commerce.application.commandservices.StoreCommandService;
import com.acme.routestock.commerce.application.queryservices.StoreQueryService;
import com.acme.routestock.commerce.domain.model.commands.RateStoreCommand;
import com.acme.routestock.commerce.domain.model.queries.GetAllStoresQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoreByIdQuery;
import com.acme.routestock.commerce.domain.model.queries.GetStoresByTypeQuery;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;
import com.acme.routestock.commerce.interfaces.rest.resources.RateStoreResource;
import com.acme.routestock.commerce.interfaces.rest.resources.RegisterStoreResource;
import com.acme.routestock.commerce.interfaces.rest.resources.StoreResource;
import com.acme.routestock.commerce.interfaces.rest.resources.UpdateStoreInformationResource;
import com.acme.routestock.commerce.interfaces.rest.transform.RegisterStoreCommandFromResourceAssembler;
import com.acme.routestock.commerce.interfaces.rest.transform.StoreResourceFromEntityAssembler;
import com.acme.routestock.commerce.interfaces.rest.transform.UpdateStoreInformationCommandFromResourceAssembler;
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

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/stores", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Stores", description = "Store (commerce) management endpoints")
public class StoresController {

    private final StoreCommandService storeCommandService;
    private final StoreQueryService storeQueryService;

    public StoresController(StoreCommandService storeCommandService, StoreQueryService storeQueryService) {
        this.storeCommandService = storeCommandService;
        this.storeQueryService = storeQueryService;
    }

    @PostMapping
    @Operation(summary = "Register a store", description = "Registers a new store owned by a merchant.")
    public ResponseEntity<?> registerStore(@Valid @RequestBody RegisterStoreResource resource) {
        var command = RegisterStoreCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = storeCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, StoreResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }

    @PutMapping("/{storeId}")
    @Operation(summary = "Update store information", description = "Updates name and location of a store.")
    public ResponseEntity<?> updateStore(@PathVariable Long storeId,
                                         @Valid @RequestBody UpdateStoreInformationResource resource) {
        var command = UpdateStoreInformationCommandFromResourceAssembler.toCommandFromResource(storeId, resource);
        var result = storeCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, StoreResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.OK);
    }

    @PostMapping("/{storeId}/ratings")
    @Operation(summary = "Rate a store", description = "Adds a 1..5 star rating to a store.")
    public ResponseEntity<?> rateStore(@PathVariable Long storeId, @Valid @RequestBody RateStoreResource resource) {
        var result = storeCommandService.handle(new RateStoreCommand(storeId, resource.score()));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, StoreResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.OK);
    }

    @GetMapping("/{storeId}")
    @Operation(summary = "Get store by ID")
    public ResponseEntity<?> getStoreById(@PathVariable Long storeId) {
        var store = storeQueryService.handle(new GetStoreByIdQuery(storeId));
        if (store.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Store", storeId.toString()));
        }
        return ResponseEntity.ok(StoreResourceFromEntityAssembler.toResourceFromEntity(store.get()));
    }

    @GetMapping
    @Operation(summary = "Get all stores", description = "Optionally filter by store type via the 'type' query param.")
    public ResponseEntity<List<StoreResource>> getStores(@RequestParam(value = "type", required = false) String type) {
        List<StoreResource> resources;
        if (type != null && !type.isBlank()) {
            StoreType storeType;
            try {
                storeType = StoreType.valueOf(type.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                return ResponseEntity.ok(Collections.emptyList());
            }
            resources = storeQueryService.handle(new GetStoresByTypeQuery(storeType)).stream()
                    .map(StoreResourceFromEntityAssembler::toResourceFromEntity).toList();
        } else {
            resources = storeQueryService.handle(new GetAllStoresQuery()).stream()
                    .map(StoreResourceFromEntityAssembler::toResourceFromEntity).toList();
        }
        return ResponseEntity.ok(resources);
    }
}
