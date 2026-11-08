
package com.classflow.classflow;

import java.time.LocalDateTime;

public class ClassSession {

    private final String sessionId;
    private final String courseName;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    private boolean attendanceOpen;

    public ClassSession(String sessionId,
                        String courseName,
                        LocalDateTime startTime,
                        LocalDateTime endTime) {

        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("Session ID cannot be empty");
        }

        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }

        if (startTime == null || endTime == null
                || !endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("Invalid session time range");
        }

        this.sessionId = sessionId;
        this.courseName = courseName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.attendanceOpen = false;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getCourseName() {
        return courseName;
    }

    public boolean isAttendanceOpen() {
        return attendanceOpen
                && !LocalDateTime.now().isBefore(startTime)
                && LocalDateTime.now().isBefore(endTime);
    }

    public void openAttendance() {
        attendanceOpen = true;
    }

    public void closeAttendance() {
        attendanceOpen = false;
    }
}
