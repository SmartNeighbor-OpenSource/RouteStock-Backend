package com.acme.routestock.inventory.application.internal.queryservices;

import com.acme.routestock.inventory.application.queryservices.ProductQueryService;
import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.domain.model.queries.GetProductByIdQuery;
import com.acme.routestock.inventory.domain.model.queries.GetProductsByStoreIdQuery;
import com.acme.routestock.inventory.domain.model.queries.SearchProductsByNameQuery;
import com.acme.routestock.inventory.domain.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductQueryServiceImpl implements ProductQueryService {
    private final ProductRepository productRepository;

    public ProductQueryServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Optional<Product> handle(GetProductByIdQuery query) {
        return productRepository.findById(query.productId());
    }

    @Override
    public List<Product> handle(GetProductsByStoreIdQuery query) {
        return productRepository.findByStoreId(query.storeId());
    }

    @Override
    public List<Product> handle(SearchProductsByNameQuery query) {
        return productRepository.searchAvailableByName(query.name());
    }
}
