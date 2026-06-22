package com.acme.auth;

/** Raised when an incoming token is not acceptable. */
public class InvalidTokenException extends RuntimeException {
    public InvalidTokenException(String message) {
        super(message);
    }
}
