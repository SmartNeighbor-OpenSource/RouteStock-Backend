package com.acme.routestock.iam.domain.model.aggregates;

import com.acme.routestock.iam.domain.model.commands.SignUpCommand;
import com.acme.routestock.iam.domain.model.events.UserSignedUpEvent;
import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;
import com.acme.routestock.iam.domain.model.valueobjects.PersonName;
import com.acme.routestock.iam.domain.model.valueobjects.UserType;
import com.acme.routestock.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

/**
 * User aggregate root.
 *
 * <p>Represents a person registered in RouteStock, either a {@code MERCHANT}
 * (comerciante) or a {@code CONSUMER} (consumidor). Holds identity and
 * authentication data for the platform.</p>
 */
public class User extends AbstractDomainAggregateRoot<User> {
    @Getter
    @Setter
    private Long id;

    @Getter
    private PersonName name;
    private EmailAddress emailAddress;

    @Getter
    private String passwordHash;

    @Getter
    private UserType userType;

    public User(Long id, PersonName name, EmailAddress emailAddress, String passwordHash, UserType userType) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.emailAddress = Objects.requireNonNull(emailAddress, "emailAddress must not be null");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash must not be null");
        this.userType = Objects.requireNonNull(userType, "userType must not be null");
    }

    public User(PersonName name, EmailAddress emailAddress, String passwordHash, UserType userType) {
        this(null, name, emailAddress, passwordHash, userType);
    }

    public User(String firstName, String lastName, String email, String passwordHash, UserType userType) {
        this(new PersonName(firstName, lastName), new EmailAddress(email), passwordHash, userType);
    }

    /**
     * Builds a user from a {@link SignUpCommand}.
     *
     * @param command the sign-up command
     * @param passwordHash the already-encoded password
     */
    public User(SignUpCommand command, String passwordHash) {
        this(command.firstName(), command.lastName(), command.email(), passwordHash, command.userType());
    }

    public void setName(PersonName name) { this.name = Objects.requireNonNull(name, "name must not be null"); }

    public EmailAddress getEmailAddressValue() { return emailAddress; }
    public String getFullName() { return name.getFullName(); }
    public String getEmailAddress() { return emailAddress.address(); }

    public boolean isMerchant() { return userType == UserType.MERCHANT; }
    public boolean isConsumer() { return userType == UserType.CONSUMER; }

    /**
     * Signals that this user has just been created and persisted.
     * Registers a {@link UserSignedUpEvent} for publication.
     */
    public void onSignedUp() { registerDomainEvent(UserSignedUpEvent.from(this)); }
}
