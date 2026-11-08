
package com.classflow.classflow;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final AttendanceTokenService tokenService;

    public AttendanceController(
            AttendanceService attendanceService,
            AttendanceTokenService tokenService) {

        this.attendanceService = attendanceService;
        this.tokenService = tokenService;
    }

    @PostMapping("/check-in")
    public String markAttendance(
            @RequestParam String studentId,
            @RequestParam String token) {

        String sessionId = tokenService.validateToken(token);

        if (sessionId == null) {
            return "Invalid or expired attendance QR code.";
        }

        boolean success = attendanceService.markAttendance(
                studentId, sessionId
        );

        if (success) {
            return "Attendance registered successfully!";
        }

        return "Attendance registration failed.";
    }

    @GetMapping("/{sessionId}")
    public List<Attendance> getAttendance(
            @PathVariable String sessionId) {

        return attendanceService.getAttendanceBySession(sessionId);
    }
}
