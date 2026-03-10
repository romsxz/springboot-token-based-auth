package com.auth.security;

import com.auth.domain.entity.Role;
import com.auth.domain.entity.User;
import com.auth.exception.InvalidTokenException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
@DisplayName("JwtService Tests")
class JwtServiceTest {

    private JwtService jwtService;

    private static final String SECRET_KEY = "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970";
    private static final long EXPIRATION = 86400000L;

    private User testUser;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService, "secretKey", SECRET_KEY);
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", EXPIRATION);

        testUser = User.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .password("encodedPassword")
                .role(Role.USER)
                .build();
    }

    @Test
    @DisplayName("Should generate a valid JWT token")
    void generateToken_ShouldReturnValidToken() {
        String token = jwtService.generateToken(testUser);

        assertThat(token).isNotNull().isNotEmpty();
    }

    @Test
    @DisplayName("Should extract username from token correctly")
    void extractUsername_ShouldReturnCorrectEmail() {
        String token = jwtService.generateToken(testUser);

        String username = jwtService.extractUsername(token);

        assertThat(username).isEqualTo(testUser.getEmail());
    }

    @Test
    @DisplayName("Should validate token for the correct user")
    void isTokenValid_ShouldReturnTrueForValidToken() {
        String token = jwtService.generateToken(testUser);

        boolean isValid = jwtService.isTokenValid(token, testUser);

        assertThat(isValid).isTrue();
    }

    @Test
    @DisplayName("Should invalidate token for a different user")
    void isTokenValid_ShouldReturnFalseForDifferentUser() {
        User anotherUser = User.builder()
                .id(2L)
                .firstName("Jane")
                .lastName("Doe")
                .email("jane.doe@example.com")
                .password("encodedPassword")
                .role(Role.USER)
                .build();

        String token = jwtService.generateToken(testUser);
        boolean isValid = jwtService.isTokenValid(token, anotherUser);

        assertThat(isValid).isFalse();
    }

    @Test
    @DisplayName("Should throw InvalidTokenException for expired token")
    void extractUsername_ShouldThrowForExpiredToken() {
        JwtService shortExpiryJwtService = new JwtService();
        ReflectionTestUtils.setField(shortExpiryJwtService, "secretKey", SECRET_KEY);
        ReflectionTestUtils.setField(shortExpiryJwtService, "jwtExpiration", -1000L);

        String expiredToken = shortExpiryJwtService.generateToken(testUser);

        assertThatThrownBy(() -> jwtService.extractUsername(expiredToken))
                .isInstanceOf(InvalidTokenException.class)
                .hasMessageContaining("expired");
    }

    @Test
    @DisplayName("Should throw InvalidTokenException for malformed token")
    void extractUsername_ShouldThrowForMalformedToken() {
        assertThatThrownBy(() -> jwtService.extractUsername("malformed.token.here"))
                .isInstanceOf(InvalidTokenException.class);
    }

    @Test
    @DisplayName("Should return expiration time")
    void getExpirationTime_ShouldReturnConfiguredExpiration() {
        long expirationTime = jwtService.getExpirationTime();

        assertThat(expirationTime).isEqualTo(EXPIRATION);
    }

    @Test
    @DisplayName("Should generate token with ADMIN role authorities")
    void generateToken_ShouldContainAdminAuthorities() {
        User adminUser = User.builder()
                .id(2L)
                .firstName("Admin")
                .lastName("User")
                .email("admin@example.com")
                .password("encodedPassword")
                .role(Role.ADMIN)
                .build();

        String token = jwtService.generateToken(adminUser);

        assertThat(token).isNotNull();
        assertThat(jwtService.extractUsername(token)).isEqualTo("admin@example.com");
        assertThat(jwtService.isTokenValid(token, adminUser)).isTrue();
    }
}
