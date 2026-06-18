package com.acme.routestock.ordering.infrastructure.persistence.jpa.converters;

import com.acme.routestock.ordering.domain.model.valueobjects.ConsumerId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class ConsumerIdPersistenceConverter implements AttributeConverter<ConsumerId, Long> {

    @Override
    public Long convertToDatabaseColumn(ConsumerId consumerId) {
        return consumerId == null ? null : consumerId.value();
    }

    @Override
    public ConsumerId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new ConsumerId(dbData);
    }
}
