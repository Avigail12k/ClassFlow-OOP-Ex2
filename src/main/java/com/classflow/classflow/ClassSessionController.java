
package com.classflow.classflow;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

        ClassSession session = sessionService.getSession(sessionId);

        if (session == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                session.getCourseName()
                        + " - Attendance open: "
                        + session.isAttendanceOpen()
        );
    }

    @PostMapping("/{sessionId}/token")
    public ResponseEntity<String> generateToken(
            @PathVariable String sessionId) {

        String token = tokenService.generateToken(sessionId);

        if (token == null) {
            return ResponseEntity.badRequest()
                    .body("Session not found or attendance closed.");
        }

        return ResponseEntity.ok(token);
    }
}
