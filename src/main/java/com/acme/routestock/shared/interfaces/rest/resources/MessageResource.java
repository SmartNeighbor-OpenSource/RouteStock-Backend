package com.acme.routestock.shared.interfaces.rest.resources;

/**
 * Resource used for simple success or information REST responses.
 *
 * @param message the message to return
 */
public record MessageResource(String message) {
}
