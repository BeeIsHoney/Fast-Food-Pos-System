package org.example.restaurantpossystem.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Configuration
public class JwtConfig {

    @Bean
    public SecretKey jwtSigningKey(@Value("${POS_JWT_SECRET}") String secret){

        byte [] keyBytes = Base64.getDecoder().decode(secret);

        if (keyBytes.length < 32){
            throw new IllegalStateException("POS_JWT_SECRET must contain at least 32 decoded bytes");
        }

        return new SecretKeySpec(keyBytes,"HmacSHA256");
    }

    @Bean
    public JwtEncoder jwtEncoder(SecretKey jwtSigningKey){
        return NimbusJwtEncoder.withSecretKey(jwtSigningKey)
                .algorithm(MacAlgorithm.HS256)
                .build();
    }

    @Bean
    public JwtDecoder jwtDecoder(SecretKey jwtSingingKey){
        return NimbusJwtDecoder.withSecretKey(jwtSingingKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }
}
