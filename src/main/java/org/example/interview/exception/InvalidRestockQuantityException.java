package org.example.interview.exception;

public class InvalidRestockQuantityException extends RuntimeException {

    public InvalidRestockQuantityException(String message) {
        super(message);
    }
}
