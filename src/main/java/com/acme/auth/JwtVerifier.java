package com.acme.auth;

/**
 * 5.4.x release line: the audience guard exists but under a different name and shape.
 *
 * <p>This is a manual re-implementation: the class is {@code JwtVerifier} (not
 * {@code TokenValidator}), the method is {@code checkClaims} (not {@code validateAudience}),
 * and the control flow is refactored to use a stream. It is nonetheless semantically
 * equivalent and enforces the same invariant INV-AUD-001, so coverage resolves to FIXED via
 * symbol/AST equivalence (stage 3) rather than exact ancestry. A commit-hash comparison
 * would miss it.
 */
public final class JwtVerifier {

    private final String expectedAudience;

    public JwtVerifier(String expectedAudience) {
        this.expectedAudience = expectedAudience;
    }

    public String checkClaims(Token token) {
        requirePresent(token);
        boolean audienceOk = token.audience().stream().anyMatch(expectedAudience::equals);
        if (!audienceOk) {
            throw new InvalidTokenException("aud not permitted");
        }
        return token.subject();
    }

    private static void requirePresent(Token token) {
        if (token == null) {
            throw new InvalidTokenException("missing token");
        }
    }
}
