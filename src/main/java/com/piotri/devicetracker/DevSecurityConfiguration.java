package com.piotri.devicetracker;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;

import java.time.Instant;

@Profile("dev")
@Configuration
// TODO: remove after integrating the app with identity provider!!!
public class DevSecurityConfiguration {

    @Bean
    public JwtDecoder devOnlyJwtDecoder() {
        return token -> Jwt.withTokenValue(token)
                .header("DevOnlyAuth", "Test")
                .subject(token)
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build();
    }
}
