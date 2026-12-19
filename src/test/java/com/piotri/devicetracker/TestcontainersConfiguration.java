package com.piotri.devicetracker;

import com.piotri.devicetracker.repository.DeviceSpecifications;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.Optional;

@ActiveProfiles("test")
@TestConfiguration
@EnableJpaAuditing
public class TestcontainersConfiguration {
    @Bean
    @ServiceConnection
    PostgreSQLContainer postgreSQLContainer() {
        return new PostgreSQLContainer("postgres:18");
    }

    @Bean
    AuditorAware<String> auditorProvider() {
        return () -> Optional.of("test-user");
    }
}
