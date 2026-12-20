package com.piotri.devicetracker;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("test")
@TestConfiguration
public class DeviceTrackerTestConfiguration {
    @Bean
    JwtDecoder jwtDecoder() {
        return (_) -> {
            throw new JwtException("JWT decoding is not available in tests");
        };
    }
}
