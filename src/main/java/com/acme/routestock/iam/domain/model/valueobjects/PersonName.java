package com.acme.routestock.iam.domain.model.valueobjects;

/**
 * PersonName value object.
 */
public record PersonName(String firstName, String lastName) {

    public String getFullName() { return "%s %s".formatted(firstName, lastName); }

    public PersonName {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First Name must not be null or blank");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last Name must not be null or blank");
        }
    }
}
