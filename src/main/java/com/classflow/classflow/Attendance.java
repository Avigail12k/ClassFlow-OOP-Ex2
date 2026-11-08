
package com.classflow.classflow;

import java.time.LocalDateTime;

public class Attendance {

    private String studentId;
    private String sessionId;
    private LocalDateTime checkInTime;

    public Attendance(String studentId, String sessionId) {
        this.studentId = studentId;
        this.sessionId = sessionId;
        this.checkInTime = LocalDateTime.now();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }
}
