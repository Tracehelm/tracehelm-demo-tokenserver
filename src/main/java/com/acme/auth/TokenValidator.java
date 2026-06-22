package com.acme.auth;

/**
 * Validates an incoming token before authorization runs.
 *
 * <p>FIXED state for case TH-COV-2026-0001: this enforces security invariant
 * INV-AUD-001 — a token is rejected when its {@code aud} claim does not include
 * the configured audience, before any principal is constructed.
 */
public final class TokenValidator {

    private final String configuredAudience;

    public TokenValidator(String configuredAudience) {
        this.configuredAudience = configuredAudience;
    }

    /**
     * @return the authenticated subject when the token is acceptable.
     * @throws InvalidTokenException when the token is missing or its audience does
     *                               not include the configured audience.
     */
    public String validateAudience(Token token) {
        if (token == null) {
            throw new InvalidTokenException("missing token");
        }
        // INV-AUD-001: reject tokens whose audience does not include the configured audience.
        if (!token.audience().contains(configuredAudience)) {
            throw new InvalidTokenException("audience mismatch");
        }
        return token.subject();
    }
}
