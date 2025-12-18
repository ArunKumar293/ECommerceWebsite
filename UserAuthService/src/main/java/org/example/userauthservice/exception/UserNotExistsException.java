package org.example.userauthservice.exception;

public class UserNotExistsException extends Exception{

    public UserNotExistsException(){
        super("User not exists");
    }

    public UserNotExistsException(String message){
        super(message);
    }
}
