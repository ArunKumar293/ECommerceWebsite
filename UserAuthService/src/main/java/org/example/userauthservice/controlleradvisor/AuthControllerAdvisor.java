package org.example.userauthservice.controlleradvisor;

import org.example.userauthservice.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthControllerAdvisor {

    @ExceptionHandler({
            IllegalArgumentException.class,
            NullPointerException.class,
            UserAlreadyExistsException.class,
            UserNotExistsException.class,
            PasswordMismatchException.class,
            InvalidTokenException.class,
            InvalidSessionException.class
    })
    public ResponseEntity<String> handleException(Exception exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }


}
