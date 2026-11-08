
package com.classflow.classflow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AttendanceTokenServiceTest {

    private ClassSessionService sessionService;
    private AttendanceTokenService tokenService;

    @BeforeEach
    void setUp() {
        sessionService = new ClassSessionService();
        tokenService = new AttendanceTokenService(sessionService);

        ClassSession session = new ClassSession(
                "LESSON1",
                "OOP101",
                "Object Oriented Programming",
                LocalDateTime.now().minusMinutes(5),
                LocalDateTime.now().plusMinutes(30)
        );

        sessionService.addSession(session);
        sessionService.openAttendance("LESSON1");
    }

    @Test
    void validTokenShouldBeAccepted() {
        String token = tokenService.generateToken("LESSON1");

        assertNotNull(token);
        assertEquals("LESSON1", tokenService.validateToken(token));
    }

    @Test
    void unknownTokenShouldBeRejected() {
        assertNull(tokenService.validateToken("fake-token"));
    }

    @Test
    void closedSessionShouldRejectToken() {
        String token = tokenService.generateToken("LESSON1");

        sessionService.closeAttendance("LESSON1");

        assertNull(tokenService.validateToken(token));
    }

    @Test
    void closedSessionShouldNotGenerateToken() {
        sessionService.closeAttendance("LESSON1");

        assertNull(tokenService.generateToken("LESSON1"));
    }

    @Test
    void emptyTokenShouldBeRejected() {
        assertNull(tokenService.validateToken(""));
        assertNull(tokenService.validateToken(null));
    }
}
