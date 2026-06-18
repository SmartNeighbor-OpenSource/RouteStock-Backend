package com.acme.routestock.inventory.infrastructure.persistence.jpa.converters;

import com.acme.routestock.inventory.domain.model.valueobjects.StoreId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class StoreIdPersistenceConverter implements AttributeConverter<StoreId, Long> {

    @Override
    public Long convertToDatabaseColumn(StoreId storeId) {
        return storeId == null ? null : storeId.value();
    }

    @Override
    public StoreId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new StoreId(dbData);
    }
}
