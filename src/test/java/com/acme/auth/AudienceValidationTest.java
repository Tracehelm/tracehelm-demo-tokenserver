package com.acme.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Regression test for INV-AUD-001 (case TH-COV-2026-0001).
 * {@code rejectsWrongAudience} fails before the fix and passes after it.
 */
class AudienceValidationTest {

    private static final String AUD = "api://acme-tokenserver";

    @Test
    void rejectsWrongAudience() {
        TokenValidator validator = new TokenValidator(AUD);
        Token wrongAudience = new Token("alice", List.of("api://other-service"));
        assertThrows(InvalidTokenException.class, () -> validator.validateAudience(wrongAudience));
    }

    @Test
    void acceptsMatchingAudience() {
        TokenValidator validator = new TokenValidator(AUD);
        Token ok = new Token("alice", List.of(AUD));
        assertEquals("alice", validator.validateAudience(ok));
    }
}
