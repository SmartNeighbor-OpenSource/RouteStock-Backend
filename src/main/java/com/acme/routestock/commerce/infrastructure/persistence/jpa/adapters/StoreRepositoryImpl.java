package com.acme.routestock.commerce.infrastructure.persistence.jpa.adapters;

import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.valueobjects.MerchantId;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;
import com.acme.routestock.commerce.domain.repositories.StoreRepository;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.assemblers.StorePersistenceAssembler;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.repositories.StorePersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StoreRepositoryImpl implements StoreRepository {

    private final StorePersistenceRepository storePersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public StoreRepositoryImpl(StorePersistenceRepository storePersistenceRepository, ApplicationEventPublisher eventPublisher) {
        this.storePersistenceRepository = storePersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Optional<Store> findById(Long id) {
        return storePersistenceRepository.findById(id).map(StorePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<Store> findAll() {
        return storePersistenceRepository.findAll().stream().map(StorePersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public List<Store> findByMerchantId(Long merchantId) {
        return storePersistenceRepository.findByMerchantId(new MerchantId(merchantId)).stream()
                .map(StorePersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public List<Store> findByStoreType(StoreType storeType) {
        return storePersistenceRepository.findByStoreType(storeType).stream()
                .map(StorePersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public Store save(Store store) {
        boolean isNew = store.getId() == null;
        var savedEntity = storePersistenceRepository.save(StorePersistenceAssembler.toPersistenceFromDomain(store));
        var savedStore = StorePersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedStore.onRegistered();
            savedStore.domainEvents().forEach(eventPublisher::publishEvent);
            savedStore.clearDomainEvents();
        }
        return savedStore;
    }
}
