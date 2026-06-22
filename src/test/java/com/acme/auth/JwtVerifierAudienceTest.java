package com.acme.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

/** 5.4.x regression test for INV-AUD-001 against the renamed {@link JwtVerifier} guard. */
class JwtVerifierAudienceTest {

    private static final String AUD = "api://acme-tokenserver";

    @Test
    void rejectsWrongAudience() {
        JwtVerifier verifier = new JwtVerifier(AUD);
        Token wrongAudience = new Token("alice", List.of("api://other-service"));
        assertThrows(InvalidTokenException.class, () -> verifier.checkClaims(wrongAudience));
    }

    @Test
    void acceptsMatchingAudience() {
        JwtVerifier verifier = new JwtVerifier(AUD);
        Token ok = new Token("alice", List.of(AUD));
        assertEquals("alice", verifier.checkClaims(ok));
    }
}
