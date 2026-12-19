package com.ijson.movieflix.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.ijson.movieflix.entities.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;

// Define que quem gerencia e o TokenService e o Spring Security, e nao a aplicacao
@Component
public class TokenService {
    @Value("${movieflix.security.jwt.secret}")
    private String SECRET_KEY;

    @Value("${movieflix.security.jwt.expiration}")
    private Long EXPIRATION_TIME;

    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);

        return JWT.create()
                .withSubject(user.getEmail())
                .withClaim("userId", user.getId())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .withIssuedAt(Instant.now())
                .sign(algorithm);
    }
}
