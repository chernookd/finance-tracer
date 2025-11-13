package com.tracker.financetracker.security.services.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.tracker.financetracker.config.SecurityPropertiesConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtDecoder {
    private final SecurityPropertiesConfig.Jwt jwt;

    public DecodedJWT decode(String token) {
        return JWT.require(Algorithm.HMAC256(jwt.secretKey()))
                .build()
                .verify(token);
    }
}
