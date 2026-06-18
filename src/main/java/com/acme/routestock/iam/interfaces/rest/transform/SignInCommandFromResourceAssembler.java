package com.acme.routestock.iam.interfaces.rest.transform;

import com.acme.routestock.iam.domain.model.commands.SignInCommand;
import com.acme.routestock.iam.interfaces.rest.resources.SignInResource;

/**
 * Assembler to convert a SignInResource to a SignInCommand.
 */
public class SignInCommandFromResourceAssembler {
    public static SignInCommand toCommandFromResource(SignInResource resource) {
        return new SignInCommand(resource.email(), resource.password());
    }
}
