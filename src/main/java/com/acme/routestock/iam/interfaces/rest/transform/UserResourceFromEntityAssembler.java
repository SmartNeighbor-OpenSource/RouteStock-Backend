package com.acme.routestock.iam.interfaces.rest.transform;

import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.interfaces.rest.resources.UserResource;

/**
 * Assembler to convert a User aggregate to a UserResource.
 */
public class UserResourceFromEntityAssembler {
    public static UserResource toResourceFromEntity(User entity) {
        return new UserResource(
                entity.getId(),
                entity.getFullName(),
                entity.getEmailAddress(),
                entity.getUserType().name()
        );
    }
}
