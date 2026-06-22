package com.acme.auth;

/**
 * VULNERABLE state for case TH-COV-2026-0001 (pre-fix; used by release lines 4.9.x and 3.x).
 *
 * <p>Security invariant INV-AUD-001 is NOT enforced: the audience claim is never checked,
 * so a token minted for a different audience is accepted. This is the seeded weakness the
 * demo exists to detect. Do not deploy.
 */
public final class TokenValidator {

    private final String configuredAudience;

    public TokenValidator(String configuredAudience) {
        this.configuredAudience = configuredAudience;
    }

    public String validateAudience(Token token) {
        if (token == null) {
            throw new InvalidTokenException("missing token");
        }
        // BUG (TH-COV-2026-0001): the audience is not validated; any audience is accepted.
        // INV-AUD-001 is violated here.
        return token.subject();
    }
}
