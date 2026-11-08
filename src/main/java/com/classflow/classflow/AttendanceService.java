
package com.classflow.classflow;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class AttendanceService {

    private final List<Attendance> attendanceRecords = new ArrayList<>();

    public synchronized boolean markAttendance(String studentId, String sessionId) {

        if (studentId == null || studentId.isBlank()
                || sessionId == null || sessionId.isBlank()) {
            return false;
        }

        for (Attendance attendance : attendanceRecords) {
            if (attendance.getStudentId().equals(studentId)
                    && attendance.getSessionId().equals(sessionId)) {
                return false;
            }
        }

        Attendance newAttendance = new Attendance(studentId, sessionId);
        attendanceRecords.add(newAttendance);

        return true;
    }

    public synchronized List<Attendance> getAttendanceBySession(String sessionId) {

        List<Attendance> result = new ArrayList<>();

        for (Attendance attendance : attendanceRecords) {
            if (attendance.getSessionId().equals(sessionId)) {
                result.add(attendance);
            }
        }

        return result;
    }
}
