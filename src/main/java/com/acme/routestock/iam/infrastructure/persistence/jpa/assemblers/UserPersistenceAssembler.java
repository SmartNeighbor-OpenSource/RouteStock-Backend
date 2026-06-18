package com.acme.routestock.iam.infrastructure.persistence.jpa.assemblers;

import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.domain.model.valueobjects.PersonName;
import com.acme.routestock.iam.infrastructure.persistence.jpa.embeddables.PersonNamePersistenceEmbeddable;
import com.acme.routestock.iam.infrastructure.persistence.jpa.entities.UserPersistenceEntity;

public final class UserPersistenceAssembler {
    private UserPersistenceAssembler() {
    }

    public static User toDomainFromPersistence(UserPersistenceEntity entity) {
        return new User(
                entity.getId(),
                toDomainFromPersistence(entity.getName()),
                entity.getEmailAddress(),
                entity.getPasswordHash(),
                entity.getUserType());
    }

    public static UserPersistenceEntity toPersistenceFromDomain(User user) {
        var entity = new UserPersistenceEntity();
        entity.setId(user.getId());
        entity.setName(toPersistenceFromDomain(user.getName()));
        entity.setEmailAddress(user.getEmailAddressValue());
        entity.setPasswordHash(user.getPasswordHash());
        entity.setUserType(user.getUserType());
        return entity;
    }

    public static PersonName toDomainFromPersistence(PersonNamePersistenceEmbeddable value) {
        return value == null ? null : new PersonName(value.getFirstName(), value.getLastName());
    }

    public static PersonNamePersistenceEmbeddable toPersistenceFromDomain(PersonName value) {
        return value == null ? null : new PersonNamePersistenceEmbeddable(value.firstName(), value.lastName());
    }
}
