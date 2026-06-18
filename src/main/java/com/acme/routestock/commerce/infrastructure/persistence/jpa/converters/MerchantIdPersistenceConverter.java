package com.acme.routestock.commerce.infrastructure.persistence.jpa.converters;

import com.acme.routestock.commerce.domain.model.valueobjects.MerchantId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class MerchantIdPersistenceConverter implements AttributeConverter<MerchantId, Long> {

    @Override
    public Long convertToDatabaseColumn(MerchantId merchantId) {
        return merchantId == null ? null : merchantId.value();
    }

    @Override
    public MerchantId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new MerchantId(dbData);
    }
}
