package com.acme.routestock.commerce.infrastructure.persistence.jpa.assemblers;

import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.valueobjects.Location;
import com.acme.routestock.commerce.domain.model.valueobjects.Rating;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.embeddables.LocationPersistenceEmbeddable;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.embeddables.RatingPersistenceEmbeddable;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.entities.StorePersistenceEntity;

public final class StorePersistenceAssembler {
    private StorePersistenceAssembler() {
    }

    public static Store toDomainFromPersistence(StorePersistenceEntity entity) {
        return new Store(
                entity.getId(),
                entity.getMerchantId(),
                entity.getName(),
                entity.getStoreType(),
                toDomainFromPersistence(entity.getLocation()),
                toDomainFromPersistence(entity.getRating()));
    }

    public static StorePersistenceEntity toPersistenceFromDomain(Store store) {
        var entity = new StorePersistenceEntity();
        entity.setId(store.getId());
        entity.setMerchantId(store.getMerchantId());
        entity.setName(store.getName());
        entity.setStoreType(store.getStoreType());
        entity.setLocation(toPersistenceFromDomain(store.getLocation()));
        entity.setRating(toPersistenceFromDomain(store.getRating()));
        return entity;
    }

    public static Location toDomainFromPersistence(LocationPersistenceEmbeddable value) {
        return value == null ? null : new Location(value.getLatitude(), value.getLongitude(), value.getAddress());
    }

    public static Rating toDomainFromPersistence(RatingPersistenceEmbeddable value) {
        return value == null ? Rating.empty() : new Rating(value.getAverage(), value.getReviewsCount());
    }

    public static LocationPersistenceEmbeddable toPersistenceFromDomain(Location value) {
        return value == null ? null : new LocationPersistenceEmbeddable(value.latitude(), value.longitude(), value.address());
    }

    public static RatingPersistenceEmbeddable toPersistenceFromDomain(Rating value) {
        return value == null ? null : new RatingPersistenceEmbeddable(value.average(), value.reviewsCount());
    }
}
