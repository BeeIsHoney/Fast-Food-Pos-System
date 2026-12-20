package org.example.restaurantpossystem.service;

import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.entity.Role;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class JwtService {

    private static final Duration TOKE_LIFETIME = Duration.ofMinutes(15);

    private final JwtEncoder encoder;

    public String generateAccessToken(String userName, Role role){
        Instant now = Instant.now();

        JwtClaimsSet claims =JwtClaimsSet.builder()
                .subject(userName)
                .claim("role",role.name())
                .issuedAt(now)
                .expiresAt(now.plus(TOKE_LIFETIME))
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256) .build();
        JwtEncoderParameters parameters = JwtEncoderParameters.from(header,claims);
        return encoder.encode(parameters).getTokenValue();
    }
}
