package org.example.userauthservice.exception;

public class InvalidSessionException extends Exception{

    public InvalidSessionException() {
        super("Invalid Session");
    }

    public InvalidSessionException(String message) {
        super(message);
    }
}
