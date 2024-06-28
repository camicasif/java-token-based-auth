package com.bnb.exceptions;

public class InterruptedException extends RuntimeException {
    public InterruptedException(String message) {
        super(message);
    }

    public InterruptedException(String message, Throwable cause) {
        super(message, cause);
    }

}
