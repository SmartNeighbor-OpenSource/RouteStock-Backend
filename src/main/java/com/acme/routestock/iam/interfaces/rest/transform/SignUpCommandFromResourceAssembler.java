package com.acme.routestock.iam.interfaces.rest.transform;

import com.acme.routestock.iam.domain.model.commands.SignUpCommand;
import com.acme.routestock.iam.domain.model.valueobjects.UserType;
import com.acme.routestock.iam.interfaces.rest.resources.SignUpResource;

/**
 * Assembler to convert a SignUpResource to a SignUpCommand.
 */
public class SignUpCommandFromResourceAssembler {
    public static SignUpCommand toCommandFromResource(SignUpResource resource) {
        UserType userType;
        try {
            userType = UserType.valueOf(resource.userType().trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("userType must be one of MERCHANT or CONSUMER");
        }
        return new SignUpCommand(
                resource.firstName(),
                resource.lastName(),
                resource.email(),
                resource.password(),
                userType
        );
    }
}
