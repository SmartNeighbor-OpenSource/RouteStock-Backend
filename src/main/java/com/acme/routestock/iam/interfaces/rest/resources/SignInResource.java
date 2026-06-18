package com.acme.routestock.iam.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Resource for signing in (authenticating) an existing user.
 */
@Schema(
        name = "SignInRequest",
        description = "Request payload for authenticating a RouteStock user",
        example = "{\"email\": \"carlos.quispe@example.com\", \"password\": \"Secret123\"}"
)
public record SignInResource(
        @NotBlank(message = "{validation.not-blank}")
        @Email(message = "{validation.email}")
        @Schema(description = "User email address", example = "carlos.quispe@example.com")
        String email,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "User password", example = "Secret123")
        String password
) {
}
