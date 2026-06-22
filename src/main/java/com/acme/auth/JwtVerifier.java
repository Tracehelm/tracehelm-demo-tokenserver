package com.acme.auth;

/**
 * 5.4-oem release line: an ambiguous alternative mitigation.
 *
 * <p>This OEM variant delegates audience enforcement to an upstream gateway filter that
 * lives outside this repository. Whether that filter is always deployed in front of the
 * service cannot be determined from this branch alone, and there is no in-tree regression
 * test. Coverage therefore fails closed to INCONCLUSIVE and routes the case to human review
 * ("validate alternative mitigation in OEM build 5.4-oem"). Do not deploy.
 */
public final class JwtVerifier {

    private final String expectedAudience;
    private final boolean gatewayEnforcesAudience;

    public JwtVerifier(String expectedAudience, boolean gatewayEnforcesAudience) {
        this.expectedAudience = expectedAudience;
        this.gatewayEnforcesAudience = gatewayEnforcesAudience;
    }

    public String checkClaims(Token token) {
        if (token == null) {
            throw new InvalidTokenException("missing token");
        }
        // Audience is only enforced here when the upstream gateway is known not to do it.
        // The actual deployment posture is not provable from this branch.
        if (!gatewayEnforcesAudience && !token.audience().contains(expectedAudience)) {
            throw new InvalidTokenException("aud not permitted");
        }
        return token.subject();
    }
}
