package com.acme.routestock.iam.domain.model.commands;

import com.acme.routestock.iam.domain.model.valueobjects.UserType;

/**
 * Command to register (sign up) a new user in RouteStock.
 */
public record SignUpCommand(String firstName,
                            String lastName,
                            String email,
                            String password,
                            UserType userType) {
}
