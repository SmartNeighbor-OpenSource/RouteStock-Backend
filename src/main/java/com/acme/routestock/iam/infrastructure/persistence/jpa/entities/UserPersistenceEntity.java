package com.acme.routestock.iam.infrastructure.persistence.jpa.entities;

import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;
import com.acme.routestock.iam.domain.model.valueobjects.UserType;
import com.acme.routestock.iam.infrastructure.persistence.jpa.converters.EmailAddressPersistenceConverter;
import com.acme.routestock.iam.infrastructure.persistence.jpa.embeddables.PersonNamePersistenceEmbeddable;
import com.acme.routestock.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "firstName", column = @Column(name = "first_name")),
            @AttributeOverride(name = "lastName", column = @Column(name = "last_name"))})
    private PersonNamePersistenceEmbeddable name;

    @Convert(converter = EmailAddressPersistenceConverter.class)
    @Column(name = "email_address", nullable = false, unique = true)
    private EmailAddress emailAddress;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", nullable = false)
    private UserType userType;

    public UserPersistenceEntity() {
    }

    public PersonNamePersistenceEmbeddable getName() { return name; }

    public void setName(PersonNamePersistenceEmbeddable name) { this.name = name; }

    public EmailAddress getEmailAddress() { return emailAddress; }

    public void setEmailAddress(EmailAddress emailAddress) { this.emailAddress = emailAddress; }

    public String getPasswordHash() { return passwordHash; }

    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public UserType getUserType() { return userType; }

    public void setUserType(UserType userType) { this.userType = userType; }
}
