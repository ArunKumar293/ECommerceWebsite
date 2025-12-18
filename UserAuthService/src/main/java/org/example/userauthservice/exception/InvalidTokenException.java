package org.example.userauthservice.exception;

public class InvalidTokenException extends Exception{

    public InvalidTokenException(){
        super("Invalid Token");
    }

    public InvalidTokenException(String message){
        super(message);
    }

}
