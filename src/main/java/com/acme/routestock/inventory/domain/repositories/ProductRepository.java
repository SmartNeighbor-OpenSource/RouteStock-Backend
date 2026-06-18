package com.acme.routestock.inventory.domain.repositories;

import com.acme.routestock.inventory.domain.model.aggregates.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(Long id);

    List<Product> findByStoreId(Long storeId);

    List<Product> searchAvailableByName(String name);

    Product save(Product product);

    void deleteById(Long id);

    boolean existsById(Long id);
}
