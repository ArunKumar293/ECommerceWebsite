package org.example.userauthservice.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import org.antlr.v4.runtime.misc.Pair;
import org.example.userauthservice.exception.InvalidSessionException;
import org.example.userauthservice.exception.UserAlreadyExistsException;
import org.example.userauthservice.exception.UserNotExistsException;
import org.example.userauthservice.models.Session;
import org.example.userauthservice.models.Status;
import org.example.userauthservice.models.User;
import org.example.userauthservice.repository.SessionRepository;
import org.example.userauthservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private SecretKey secretKey;

    @Autowired
    private SessionRepository sessionRepository;

    @Override
    public User signup(String name, String email, String password, String phoneNumber) throws UserAlreadyExistsException {

        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            throw new UserAlreadyExistsException("User already exists");
        }
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));
        user.setPhoneNumber(phoneNumber);

        return userRepository.save(user);

    }

    @Override
    public Pair<User, String> login(String email, String password) throws UserNotExistsException {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new UserNotExistsException("User Not Found")
                );

        if(!bCryptPasswordEncoder.matches(password, user.getPassword())) {
            throw new UserNotExistsException("Wrong Password");
        }

        Long nowInMillSeconds = System.currentTimeMillis();

        Map<String,Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("iss","scaler");
        claims.put("gen",nowInMillSeconds);
        claims.put("exp",nowInMillSeconds+1000000);
        claims.put("scope",user.getRoles());

        String token = Jwts.builder().claims(claims).signWith(secretKey).compact();

        Session session = new Session();
        session.setToken(token);
        session.setUser(user);
        session.setStatus(Status.ACTIVE);
        sessionRepository.save(session);

        return new Pair<>(user,token);
    }

    @Override
    public Boolean validateToken(String token, Long userId) throws InvalidSessionException {

        Session session = sessionRepository
                .findByTokenAndUserId(token,userId)
                .orElseThrow( () -> new InvalidSessionException("Session Not Found"));

        JwtParser jwtParser = Jwts.parser().verifyWith(secretKey).build();

        Claims claims = jwtParser.parseSignedClaims(token).getPayload();

        Long expirtTime = (Long)claims.get("exp");
        Long currentTime = System.currentTimeMillis();

        if(currentTime > expirtTime) {
            session.setStatus(Status.INACTIVE);
            sessionRepository.save(session);
            return false;
        }
        return true;
    }
}
