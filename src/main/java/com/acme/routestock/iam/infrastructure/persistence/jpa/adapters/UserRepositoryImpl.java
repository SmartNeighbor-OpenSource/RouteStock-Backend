package com.acme.routestock.iam.infrastructure.persistence.jpa.adapters;

import com.acme.routestock.iam.domain.model.aggregates.User;
import com.acme.routestock.iam.domain.model.valueobjects.EmailAddress;
import com.acme.routestock.iam.domain.repositories.UserRepository;
import com.acme.routestock.iam.infrastructure.persistence.jpa.assemblers.UserPersistenceAssembler;
import com.acme.routestock.iam.infrastructure.persistence.jpa.repositories.UserPersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserPersistenceRepository userPersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public UserRepositoryImpl(UserPersistenceRepository userPersistenceRepository, ApplicationEventPublisher eventPublisher) {
        this.userPersistenceRepository = userPersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Optional<User> findById(Long id) {
        return userPersistenceRepository.findById(id).map(UserPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Optional<User> findByEmailAddress(EmailAddress emailAddress) {
        return userPersistenceRepository.findByEmailAddress(emailAddress).map(UserPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<User> findAll() {
        return userPersistenceRepository.findAll().stream().map(UserPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public User save(User user) {
        boolean isNew = user.getId() == null;
        var savedEntity = userPersistenceRepository.save(UserPersistenceAssembler.toPersistenceFromDomain(user));
        var savedUser = UserPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedUser.onSignedUp();
            savedUser.domainEvents().forEach(eventPublisher::publishEvent);
            savedUser.clearDomainEvents();
        }
        return savedUser;
    }

    @Override
    public boolean existsByEmailAddress(EmailAddress emailAddress) {
        return userPersistenceRepository.countByEmailAddress(emailAddress) > 0;
    }
}
