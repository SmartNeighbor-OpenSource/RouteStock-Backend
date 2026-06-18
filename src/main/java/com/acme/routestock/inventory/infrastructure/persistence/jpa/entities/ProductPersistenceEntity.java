package com.acme.routestock.inventory.infrastructure.persistence.jpa.entities;

import com.acme.routestock.inventory.domain.model.valueobjects.Availability;
import com.acme.routestock.inventory.domain.model.valueobjects.StoreId;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.converters.StoreIdPersistenceConverter;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.embeddables.MoneyPersistenceEmbeddable;
import com.acme.routestock.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
public class ProductPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = StoreIdPersistenceConverter.class)
    @Column(name = "store_id", nullable = false)
    private StoreId storeId;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Embedded
    private MoneyPersistenceEmbeddable price;

    @Column(nullable = false)
    private int stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Availability availability;

    public ProductPersistenceEntity() {
    }
}
