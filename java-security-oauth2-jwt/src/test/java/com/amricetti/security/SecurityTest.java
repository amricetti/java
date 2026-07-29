package com.amricetti.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SecurityTest {

    private final String secret = "SuperSecretKeyForJWTTokenSigningMustBe32BytesLong!";
    private final JwtTokenProvider provider = new JwtTokenProvider(secret, 3600000);

    @Test
    @DisplayName("JWT: Should generate and validate signed JWT token with claims")
    void testJwtTokenGenerationAndValidation() {
        String token = provider.generateToken("alan.ricetti", List.of("ROLE_ADMIN", "ROLE_DEVELOPER"));

        assertNotNull(token);
        assertTrue(provider.validateToken(token));
        assertEquals("alan.ricetti", provider.getUsernameFromToken(token));
    }
}
