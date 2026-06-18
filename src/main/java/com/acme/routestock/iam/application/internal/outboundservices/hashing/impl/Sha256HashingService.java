package com.acme.routestock.iam.application.internal.outboundservices.hashing.impl;

import com.acme.routestock.iam.application.internal.outboundservices.hashing.HashingService;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

/**
 * Salted SHA-256 implementation of {@link HashingService}.
 *
 * <p>Stores hashes in the form {@code salt:hash}. This keeps the project free of an
 * external security dependency while still avoiding plain-text password storage.
 * For production-grade security a BCrypt/Argon2 implementation (e.g. via Spring
 * Security) would replace this service without touching the application layer.</p>
 */
@Service
public class Sha256HashingService implements HashingService {

    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    public String encode(CharSequence rawPassword) {
        var salt = new byte[16];
        RANDOM.nextBytes(salt);
        var saltHex = HexFormat.of().formatHex(salt);
        var hash = hashWithSalt(rawPassword.toString(), saltHex);
        return saltHex + ":" + hash;
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        if (encodedPassword == null || !encodedPassword.contains(":")) {
            return false;
        }
        var parts = encodedPassword.split(":", 2);
        var saltHex = parts[0];
        var expectedHash = parts[1];
        var actualHash = hashWithSalt(rawPassword.toString(), saltHex);
        return MessageDigest.isEqual(
                expectedHash.getBytes(StandardCharsets.UTF_8),
                actualHash.getBytes(StandardCharsets.UTF_8));
    }

    private String hashWithSalt(String rawPassword, String saltHex) {
        try {
            var digest = MessageDigest.getInstance("SHA-256");
            digest.update(HexFormat.of().parseHex(saltHex));
            var hashed = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }
}
