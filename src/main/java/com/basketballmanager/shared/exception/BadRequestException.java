package com.basketballmanager.shared.exception;

/**
 * Thrown when a client request violates business rules.
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
