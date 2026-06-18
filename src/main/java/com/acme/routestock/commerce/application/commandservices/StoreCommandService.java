package com.acme.routestock.commerce.application.commandservices;

import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.commands.RateStoreCommand;
import com.acme.routestock.commerce.domain.model.commands.RegisterStoreCommand;
import com.acme.routestock.commerce.domain.model.commands.UpdateStoreInformationCommand;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;

public interface StoreCommandService {
    Result<Store, ApplicationError> handle(RegisterStoreCommand command);

    Result<Store, ApplicationError> handle(UpdateStoreInformationCommand command);

    Result<Store, ApplicationError> handle(RateStoreCommand command);
}
