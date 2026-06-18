package com.acme.routestock.commerce.domain.model.commands;

/**
 * Command to update an existing store's information.
 */
public record UpdateStoreInformationCommand(Long storeId,
                                            String name,
                                            Double latitude,
                                            Double longitude,
                                            String address) {
}
