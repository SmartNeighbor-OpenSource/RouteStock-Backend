package com.acme.routestock.inventory.infrastructure.persistence.jpa.adapters;

import com.acme.routestock.inventory.domain.model.aggregates.Product;
import com.acme.routestock.inventory.domain.model.valueobjects.Availability;
import com.acme.routestock.inventory.domain.model.valueobjects.StoreId;
import com.acme.routestock.inventory.domain.repositories.ProductRepository;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.assemblers.ProductPersistenceAssembler;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.repositories.ProductPersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductPersistenceRepository productPersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public ProductRepositoryImpl(ProductPersistenceRepository productPersistenceRepository, ApplicationEventPublisher eventPublisher) {
        this.productPersistenceRepository = productPersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productPersistenceRepository.findById(id).map(ProductPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<Product> findByStoreId(Long storeId) {
        return productPersistenceRepository.findByStoreId(new StoreId(storeId)).stream()
                .map(ProductPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public List<Product> searchAvailableByName(String name) {
        return productPersistenceRepository.searchByNameAndAvailability(name, Availability.AVAILABLE).stream()
                .map(ProductPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public Product save(Product product) {
        boolean isNew = product.getId() == null;
        var savedEntity = productPersistenceRepository.save(ProductPersistenceAssembler.toPersistenceFromDomain(product));
        var savedProduct = ProductPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedProduct.onAddedToInventory();
            savedProduct.domainEvents().forEach(eventPublisher::publishEvent);
            savedProduct.clearDomainEvents();
        }
        return savedProduct;
    }

    @Override
    public void deleteById(Long id) {
        productPersistenceRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return productPersistenceRepository.existsById(id);
    }
}
