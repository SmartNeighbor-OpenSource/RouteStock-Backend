package com.acme.routestock.iam.interfaces.acl;

/**
 * ACL facade that exposes IAM bounded context capabilities to other contexts.
 */
public interface IamContextFacade {

    /**
     * Fetches a user identifier by email.
     *
     * @param email the user email address
     * @return the user identifier, or {@code 0L} when not found
     */
    Long fetchUserIdByEmail(String email);

    /**
     * Checks whether a user with the given id exists and is a merchant.
     *
     * @param userId the user identifier
     * @return {@code true} when the user exists and is a merchant
     */
    boolean isMerchant(Long userId);

    /**
     * Checks whether a user with the given id exists.
     *
     * @param userId the user identifier
     * @return {@code true} when the user exists
     */
    boolean existsUserById(Long userId);
}
