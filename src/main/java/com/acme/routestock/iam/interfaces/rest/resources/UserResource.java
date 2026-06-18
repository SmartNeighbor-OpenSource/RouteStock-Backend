package com.acme.routestock.iam.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Resource representing a user.
 */
@Schema(
        name = "UserResponse",
        description = "User information response",
        example = "{\"id\": 1, \"fullName\": \"Carlos Quispe\", \"email\": \"carlos.quispe@example.com\", \"userType\": \"MERCHANT\"}"
)
public record UserResource(
        @Schema(description = "User unique identifier", example = "1")
        Long id,

        @Schema(description = "User full name", example = "Carlos Quispe")
        String fullName,

        @Schema(description = "User email address", example = "carlos.quispe@example.com")
        String email,

        @Schema(description = "User type", example = "MERCHANT")
        String userType
) {
}
