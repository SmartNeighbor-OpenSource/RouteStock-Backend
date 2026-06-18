package com.acme.routestock.iam.application.acl;

import com.acme.routestock.iam.application.queryservices.UserQueryService;
import com.acme.routestock.iam.domain.model.queries.GetUserByEmailQuery;
import com.acme.routestock.iam.domain.model.queries.GetUserByIdQuery;
import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;
import com.acme.routestock.iam.interfaces.acl.IamContextFacade;
import org.springframework.stereotype.Service;

/**
 * Application-layer implementation of the IAM ACL facade.
 *
 * <p>Provides a simplified integration surface for other bounded contexts that need
 * user lookups without coupling to IAM internal models.</p>
 */
@Service
public class IamContextFacadeImpl implements IamContextFacade {
    private final UserQueryService userQueryService;

    public IamContextFacadeImpl(UserQueryService userQueryService) {
        this.userQueryService = userQueryService;
    }

    @Override
    public Long fetchUserIdByEmail(String email) {
        var query = new GetUserByEmailQuery(new EmailAddress(email));
        return userQueryService.handle(query).map(user -> user.getId()).orElse(0L);
    }

    @Override
    public boolean isMerchant(Long userId) {
        return userQueryService.handle(new GetUserByIdQuery(userId))
                .map(user -> user.isMerchant())
                .orElse(false);
    }

    @Override
    public boolean existsUserById(Long userId) {
        return userQueryService.handle(new GetUserByIdQuery(userId)).isPresent();
    }
}
