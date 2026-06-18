package com.acme.routestock.iam.domain.model.commands;

/**
 * Command to authenticate (sign in) an existing user.
 */
public record SignInCommand(String email, String password) {
}
