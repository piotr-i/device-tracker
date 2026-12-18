package com.piotri.devicetracker.integration;

import com.piotri.devicetracker.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
public class DbSetupTest {

    @Autowired
    private JdbcClient jdbcClient;

    @Test
    void testFlyway() {
        Integer migrationsExist = jdbcClient
                .sql("SELECT COUNT(*) FROM flyway_schema_history")
                .query(Integer.class)
                .single();
        assertThat(migrationsExist).isGreaterThanOrEqualTo(0);
    }
}
