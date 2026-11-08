
package com.classflow.classflow;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/check-in")
    public String markAttendance(
            @RequestParam String studentId,
            @RequestParam String sessionId) {

        boolean success = attendanceService.markAttendance(
                studentId, sessionId
        );

        if (success) {
            return "Attendance registered successfully!";
        }

        return "Attendance registration failed or already exists.";
    }

    @GetMapping("/{sessionId}")
    public List<Attendance> getAttendance(
            @PathVariable String sessionId) {

        return attendanceService.getAttendanceBySession(sessionId);
    }
}
