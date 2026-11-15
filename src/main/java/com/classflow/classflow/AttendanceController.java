
package com.classflow.classflow;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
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
    public ResponseEntity<String> markAttendance(
            @RequestParam String studentId,
            @RequestParam String token) {

        String sessionId = tokenService.validateToken(token);

        if (sessionId == null) {
            return ResponseEntity.badRequest()
                    .body("Invalid or expired attendance QR code.");
        }

        boolean success = attendanceService.markAttendance(
                studentId, sessionId
        );

        if (success) {
            return ResponseEntity.ok(
                    "Attendance registered successfully!"
            );
        }

        return ResponseEntity.badRequest()
                .body("Attendance registration failed.");
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<?> getAttendance(
            @PathVariable String sessionId,
            @RequestParam(defaultValue = "json") String format) {

        List<Attendance> records =
                attendanceService.getAttendanceBySession(sessionId);

        if (!format.equalsIgnoreCase("csv")) {
            return ResponseEntity.ok(records);
        }

        StringBuilder csv = new StringBuilder();

        csv.append("Student ID,Session ID,Check-in Time\r\n");

        for (Attendance attendance : records) {
            csv.append(attendance.getStudentId()).append(",");
            csv.append(attendance.getSessionId()).append(",");
            csv.append(attendance.getCheckInTime()).append("\r\n");
        }

        String fileName = "attendance.csv";

        // UTF-8 BOM helps Excel display Unicode correctly.
        byte[] content = ("\uFEFF" + csv)
                .getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileName + "\""
                )
                .contentType(
                        MediaType.parseMediaType(
                                "text/csv;charset=UTF-8"
                        )
                )
                .body(content);
    }
}
