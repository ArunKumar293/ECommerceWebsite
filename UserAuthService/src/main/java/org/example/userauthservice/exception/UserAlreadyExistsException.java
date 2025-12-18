package org.example.userauthservice.exception;

public class UserAlreadyExistsException extends Exception{

    public UserAlreadyExistsException(){
        super("User is already exists");
    }

    public UserAlreadyExistsException(String message){
        super(message);
    }
}
