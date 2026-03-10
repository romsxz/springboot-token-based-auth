package com.auth;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@DisplayName("Spring Boot Application Context Test")
class SpringbootTokenBasedAuthApplicationTest {

    @Test
    @DisplayName("Application context loads successfully")
    void contextLoads() {
    }
}
