package com.acme.routestock.iam.application.commandservices;

import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.domain.model.commands.SignInCommand;
import com.acme.routestock.iam.domain.model.commands.SignUpCommand;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;

public interface UserCommandService {

    Result<User, ApplicationError> handle(SignUpCommand command);

    Result<User, ApplicationError> handle(SignInCommand command);
}
