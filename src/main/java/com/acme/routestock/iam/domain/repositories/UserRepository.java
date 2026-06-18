package com.acme.routestock.iam.domain.repositories;

import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;

import java.util.List;
import java.util.Optional;

/**
 * User domain repository.
 */
public interface UserRepository {
    Optional<User> findById(Long id);

    Optional<User> findByEmailAddress(EmailAddress emailAddress);

    List<User> findAll();

    User save(User user);

    boolean existsByEmailAddress(EmailAddress emailAddress);
}
