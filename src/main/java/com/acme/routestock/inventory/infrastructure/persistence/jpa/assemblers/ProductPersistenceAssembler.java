package com.acme.routestock.inventory.infrastructure.persistence.jpa.assemblers;

import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.domain.model.valueobjects.Money;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.embeddables.MoneyPersistenceEmbeddable;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.entities.ProductPersistenceEntity;

public final class ProductPersistenceAssembler {
    private ProductPersistenceAssembler() {
    }

    public static Product toDomainFromPersistence(ProductPersistenceEntity entity) {
        return new Product(
                entity.getId(),
                entity.getStoreId(),
                entity.getName(),
                entity.getDescription(),
                toDomainFromPersistence(entity.getPrice()),
                entity.getStock(),
                entity.getAvailability());
    }

    public static ProductPersistenceEntity toPersistenceFromDomain(Product product) {
        var entity = new ProductPersistenceEntity();
        entity.setId(product.getId());
        entity.setStoreId(product.getStoreId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(toPersistenceFromDomain(product.getPrice()));
        entity.setStock(product.getStock());
        entity.setAvailability(product.getAvailability());
        return entity;
    }

    public static Money toDomainFromPersistence(MoneyPersistenceEmbeddable value) {
        return value == null ? null : new Money(value.getAmount(), value.getCurrency());
    }

    public static MoneyPersistenceEmbeddable toPersistenceFromDomain(Money value) {
        return value == null ? null : new MoneyPersistenceEmbeddable(value.amount(), value.currency());
    }
}
