package com.acme.routestock.inventory.application.queryservices;

import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.domain.model.queries.GetProductByIdQuery;
import com.acme.routestock.inventory.domain.model.queries.GetProductsByStoreIdQuery;
import com.acme.routestock.inventory.domain.model.queries.SearchProductsByNameQuery;

import java.util.List;
import java.util.Optional;

public interface ProductQueryService {
    Optional<Product> handle(GetProductByIdQuery query);

    List<Product> handle(GetProductsByStoreIdQuery query);

    List<Product> handle(SearchProductsByNameQuery query);
}
