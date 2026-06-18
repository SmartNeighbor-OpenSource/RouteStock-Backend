package com.acme.routestock.iam.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Resource for signing up (registering) a new user.
 */
@Schema(
        name = "SignUpRequest",
        description = "Request payload for registering a new RouteStock user",
        example = "{\"firstName\": \"Carlos\", \"lastName\": \"Quispe\", \"email\": \"carlos.quispe@example.com\", \"password\": \"Secret123\", \"userType\": \"MERCHANT\"}"
)
public record SignUpResource(
        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "User first name", example = "Carlos", minLength = 1, maxLength = 50)
        String firstName,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "User last name", example = "Quispe", minLength = 1, maxLength = 50)
        String lastName,

        @NotBlank(message = "{validation.not-blank}")
        @Email(message = "{validation.email}")
        @Schema(description = "User email address", example = "carlos.quispe@example.com")
        String email,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "User password", example = "Secret123", minLength = 6, maxLength = 100)
        String password,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "User type: MERCHANT (comerciante) or CONSUMER (consumidor)", example = "MERCHANT")
        String userType
) {
}
