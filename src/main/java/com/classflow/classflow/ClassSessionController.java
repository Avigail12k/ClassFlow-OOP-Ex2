
package com.classflow.classflow;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/sessions")
public class ClassSessionController {

    private final ClassSessionService sessionService;
    private final AttendanceTokenService tokenService;

    public ClassSessionController(
            ClassSessionService sessionService,
            AttendanceTokenService tokenService) {

        this.sessionService = sessionService;
        this.tokenService = tokenService;
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<String> getSession(
            @PathVariable String sessionId) {

        ClassSession session =
                sessionService.getSession(sessionId);

        if (session == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                session.getCourseName()
                        + " - Attendance open: "
                        + session.isAttendanceOpen()
        );
    }

    @PostMapping("/create")
    public ResponseEntity<String> createSession() {

        String sessionId = "OOP101-"
                + UUID.randomUUID();

        LocalDateTime start = LocalDateTime.now();
        LocalDateTime end = start.plusHours(2);

        ClassSession session = new ClassSession(
                sessionId,
                "OOP101",
                "Object Oriented Programming",
                start,
                end
        );

        boolean created = sessionService.addSession(session);

        if (!created) {
            return ResponseEntity.internalServerError()
                    .body("Could not create session.");
        }

        return ResponseEntity.ok(sessionId);
    }

    @PostMapping("/{sessionId}/start")
    public ResponseEntity<String> startAttendance(
            @PathVariable String sessionId) {

        try {
            boolean started =
                    sessionService.openAttendance(sessionId);

            if (!started) {
                return ResponseEntity.badRequest()
                        .body("Cannot start attendance.");
            }

            return ResponseEntity.ok(
                    "Attendance started for 90 seconds."
            );

        } catch (IllegalStateException exception) {
            return ResponseEntity.badRequest()
                    .body(exception.getMessage());
        }
    }

    @PostMapping("/{sessionId}/token")
    public ResponseEntity<String> generateToken(
            @PathVariable String sessionId) {

        String token = tokenService.generateToken(sessionId);

        if (token == null) {
            return ResponseEntity.badRequest()
                    .body(
                            "Session not found or attendance closed."
                    );
        }

        return ResponseEntity.ok(token);
    }
}
