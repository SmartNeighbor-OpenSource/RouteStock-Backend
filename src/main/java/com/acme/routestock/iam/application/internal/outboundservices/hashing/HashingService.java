package com.acme.routestock.iam.application.internal.outboundservices.hashing;

/**
 * Outbound service that abstracts password hashing and verification.
 *
 * <p>Keeps the cryptographic concern out of the domain and application command
 * services, exposing a small published surface for password encoding and matching.</p>
 */
public interface HashingService {

    /**
     * Encodes a raw password into a stored hash.
     *
     * @param rawPassword the plain-text password
     * @return the encoded password hash
     */
    String encode(CharSequence rawPassword);

    /**
     * Verifies a raw password against a stored hash.
     *
     * @param rawPassword the plain-text password
     * @param encodedPassword the stored hash
     * @return {@code true} when they match
     */
    boolean matches(CharSequence rawPassword, String encodedPassword);
}
