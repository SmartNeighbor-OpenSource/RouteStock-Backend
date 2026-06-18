package com.acme.routestock.commerce.application.internal.commandservices;

import com.acme.routestock.commerce.application.commandservices.StoreCommandService;
import com.acme.routestock.commerce.domain.model.aggregates.Store;
import com.acme.routestock.commerce.domain.model.commands.RateStoreCommand;
import com.acme.routestock.commerce.domain.model.commands.RegisterStoreCommand;
import com.acme.routestock.commerce.domain.model.commands.UpdateStoreInformationCommand;
import com.acme.routestock.commerce.domain.model.valueobjects.Location;
import com.acme.routestock.commerce.domain.repositories.StoreRepository;
import com.acme.routestock.iam.interfaces.acl.IamContextFacade;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;
import org.springframework.stereotype.Service;

@Service
public class StoreCommandServiceImpl implements StoreCommandService {
    private final StoreRepository storeRepository;
    private final IamContextFacade iamContextFacade;

    public StoreCommandServiceImpl(StoreRepository storeRepository, IamContextFacade iamContextFacade) {
        this.storeRepository = storeRepository;
        this.iamContextFacade = iamContextFacade;
    }

    @Override
    public Result<Store, ApplicationError> handle(RegisterStoreCommand command) {
        try {
            // ACL: validate the owning merchant exists and is actually a merchant in IAM
            if (!iamContextFacade.isMerchant(command.merchantId())) {
                return Result.failure(ApplicationError.businessRuleViolation("store-ownership",
                        "User %d is not a registered merchant".formatted(command.merchantId())));
            }
            var store = new Store(command);
            var saved = storeRepository.save(store);
            return Result.success(saved);
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Store", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Store registration", e.getMessage()));
        }
    }

    @Override
    public Result<Store, ApplicationError> handle(UpdateStoreInformationCommand command) {
        try {
            var existing = storeRepository.findById(command.storeId());
            if (existing.isEmpty()) {
                return Result.failure(ApplicationError.notFound("Store", command.storeId().toString()));
            }
            var store = existing.get();
            store.updateInformation(command.name(),
                    new Location(command.latitude(), command.longitude(), command.address()));
            return Result.success(storeRepository.save(store));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Store", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Store update", e.getMessage()));
        }
    }

    @Override
    public Result<Store, ApplicationError> handle(RateStoreCommand command) {
        try {
            var existing = storeRepository.findById(command.storeId());
            if (existing.isEmpty()) {
                return Result.failure(ApplicationError.notFound("Store", command.storeId().toString()));
            }
            var store = existing.get();
            store.addRatingScore(command.score());
            return Result.success(storeRepository.save(store));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("Store", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("Store rating", e.getMessage()));
        }
    }
}
