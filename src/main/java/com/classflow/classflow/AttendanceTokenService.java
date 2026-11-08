
package com.classflow.classflow;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
public class AttendanceTokenService {

    private static final long TOKEN_VALIDITY_SECONDS = 30;

    private final SecureRandom secureRandom = new SecureRandom();

    private final Map<String, TokenData> tokens = new HashMap<>();

    private final ClassSessionService sessionService;

    public AttendanceTokenService(ClassSessionService sessionService) {
        this.sessionService = sessionService;
    }

    public synchronized String generateToken(String sessionId) {

        if (!sessionService.isAttendanceOpen(sessionId)) {
            return null;
        }

        byte[] randomBytes = new byte[24];
        secureRandom.nextBytes(randomBytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);

        Instant expiresAt =
                Instant.now().plusSeconds(TOKEN_VALIDITY_SECONDS);

        tokens.put(token, new TokenData(sessionId, expiresAt));

        return token;
    }

    public synchronized String validateToken(String token) {

        if (token == null || token.isBlank()) {
            return null;
        }

        TokenData data = tokens.get(token);

        if (data == null || !Instant.now().isBefore(data.expiresAt)) {
            return null;
        }

        if (!sessionService.isAttendanceOpen(data.sessionId)) {
            return null;
        }

        return data.sessionId;
    }

    private static class TokenData {

        private final String sessionId;
        private final Instant expiresAt;

        private TokenData(String sessionId, Instant expiresAt) {
            this.sessionId = sessionId;
            this.expiresAt = expiresAt;
        }
    }
}
