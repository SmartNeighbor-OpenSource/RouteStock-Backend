package com.acme.routestock.commerce.infrastructure.persistence.jpa.entities;

import com.acme.routestock.commerce.domain.model.valueobjects.MerchantId;
import com.acme.routestock.commerce.domain.model.valueobjects.StoreType;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.converters.MerchantIdPersistenceConverter;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.embeddables.LocationPersistenceEmbeddable;
import com.acme.routestock.commerce.infrastructure.persistence.jpa.embeddables.RatingPersistenceEmbeddable;
import com.acme.routestock.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stores")
@Getter
@Setter
public class StorePersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = MerchantIdPersistenceConverter.class)
    @Column(name = "merchant_id", nullable = false)
    private MerchantId merchantId;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "store_type", nullable = false)
    private StoreType storeType;

    @Embedded
    private LocationPersistenceEmbeddable location;

    @Embedded
    private RatingPersistenceEmbeddable rating;

    public StorePersistenceEntity() {
    }
}
