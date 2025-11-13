package com.tracker.financetracker.security.services.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.tracker.financetracker.config.SecurityPropertiesConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtIssuer {
    private final SecurityPropertiesConfig securityPropertiesConfig;

    public String generateToken(Long userId, String username, String email, List<String> roles) {
        var jwtProps = securityPropertiesConfig.jwt();
        var claimNames = securityPropertiesConfig.claimNames();

        String usernameClaimName = claimNames.usernameClaimName();
        String authoritiesClaimName = claimNames.authoritiesClaimName();
        String emailClaimName = claimNames.emailClaimName();

        Algorithm algorithm = Algorithm.HMAC256(jwtProps.secretKey());
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + jwtProps.tokenLifetime().toMillis());

        return JWT.create()
                .withSubject(String.valueOf(userId))
                .withClaim(usernameClaimName, username)
                .withClaim(authoritiesClaimName, roles)
                .withClaim(emailClaimName, email)
                .withIssuedAt(now)
                .withExpiresAt(expirationDate)
                .sign(algorithm);
    }
}
