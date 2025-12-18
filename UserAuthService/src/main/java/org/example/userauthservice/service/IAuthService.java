package org.example.userauthservice.service;

import org.antlr.v4.runtime.misc.Pair;
import org.example.userauthservice.exception.InvalidSessionException;
import org.example.userauthservice.exception.UserAlreadyExistsException;
import org.example.userauthservice.exception.UserNotExistsException;
import org.example.userauthservice.models.User;

public interface IAuthService {

    User signup(
            String name,
            String email,
            String password,
            String phoneNumber
    ) throws UserAlreadyExistsException;

    Pair<User,String> login(
            String email,
            String password
    ) throws UserNotExistsException;

    Boolean validateToken(
            String token,
            Long userId
    ) throws InvalidSessionException;


}
