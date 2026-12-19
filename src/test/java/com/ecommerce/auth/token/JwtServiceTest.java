package com.ecommerce.auth.token;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService(
            "01234567890123456789012345678901",
            60_000
    );

    @Test
    void generatedTokenCanBeValidatedForItsUser() {
        var user = User.withUsername("customer@example.com")
                .password("encoded-password")
                .authorities("ROLE_USER")
                .build();

        String token = jwtService.generateToken(user);

        assertEquals(user.getUsername(), jwtService.extractUsername(token));
        assertTrue(jwtService.isTokenValid(token, user));
    }

    @Test
    void tamperedTokenIsRejected() {
        var user = User.withUsername("customer@example.com")
                .password("encoded-password")
                .authorities("ROLE_USER")
                .build();
        String token = jwtService.generateToken(user);
        String tamperedToken = token.substring(0, token.length() - 1) + "x";

        assertFalse(jwtService.isTokenValid(tamperedToken, user));
    }
}
