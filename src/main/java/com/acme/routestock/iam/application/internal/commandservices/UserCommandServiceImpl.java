package com.acme.routestock.iam.application.internal.commandservices;

import com.acme.routestock.iam.application.commandservices.UserCommandService;
import com.acme.routestock.iam.application.internal.outboundservices.hashing.HashingService;
import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.domain.model.commands.SignInCommand;
import com.acme.routestock.iam.domain.model.commands.SignUpCommand;
import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;
import com.acme.routestock.iam.domain.repositories.UserRepository;
import com.acme.routestock.shared.application.result.ApplicationError;
import com.acme.routestock.shared.application.result.Result;
import org.springframework.stereotype.Service;

@Service
public class UserCommandServiceImpl implements UserCommandService {
    private final UserRepository userRepository;
    private final HashingService hashingService;

    public UserCommandServiceImpl(UserRepository userRepository, HashingService hashingService) {
        this.userRepository = userRepository;
        this.hashingService = hashingService;
    }

    @Override
    public Result<User, ApplicationError> handle(SignUpCommand command) {
        try {
            var emailAddress = new EmailAddress(command.email());
            if (userRepository.existsByEmailAddress(emailAddress)) {
                return Result.failure(ApplicationError.conflict("User",
                        "A user with email address '%s' already exists".formatted(command.email())));
            }
            if (command.password() == null || command.password().isBlank()) {
                return Result.failure(ApplicationError.validationError("password", "Password must not be null or blank"));
            }
            var passwordHash = hashingService.encode(command.password());
            var user = new User(command, passwordHash);
            var savedUser = userRepository.save(user);
            return Result.success(savedUser);
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("User", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("User sign-up", e.getMessage()));
        }
    }

    @Override
    public Result<User, ApplicationError> handle(SignInCommand command) {
        try {
            var emailAddress = new EmailAddress(command.email());
            var user = userRepository.findByEmailAddress(emailAddress);
            if (user.isEmpty() || !hashingService.matches(command.password(), user.get().getPasswordHash())) {
                return Result.failure(ApplicationError.businessRuleViolation("authentication",
                        "Invalid email or password"));
            }
            return Result.success(user.get());
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("User", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("User sign-in", e.getMessage()));
        }
    }
}
