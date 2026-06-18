package com.acme.routestock.iam.domain.model.events;

import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.domain.model.valueobjects.UserType;

/**
 * Domain event published when a new {@link User} is successfully created and persisted.
 *
 * <p>Other bounded contexts (e.g. {@code commerce}) can listen to this event to react
 * to user registration without directly coupling to the {@code iam} application services.</p>
 */
public record UserSignedUpEvent(Long userId,
                                String firstName,
                                String lastName,
                                String email,
                                UserType userType) {

    public static UserSignedUpEvent from(User user) {
        var name = user.getName();
        return new UserSignedUpEvent(
                user.getId(),
                name.firstName(),
                name.lastName(),
                user.getEmailAddress(),
                user.getUserType());
    }
}
