package com.rosario.exception;

public class RequiredObjectsIsNullException extends RuntimeException {

    public RequiredObjectsIsNullException() {
        super("It is not allowed to persist a null object!");
    }

    public RequiredObjectsIsNullException(String message) {
        super(message);
    }
}
