package com.acme.auth;

import java.util.List;

/** A minimal signed-token representation for the demo fixture. */
public final class Token {
    private final String subject;
    private final List<String> audience;

    public Token(String subject, List<String> audience) {
        this.subject = subject;
        this.audience = audience == null ? List.of() : List.copyOf(audience);
    }

    public String subject() {
        return subject;
    }

    public List<String> audience() {
        return audience;
    }
}
