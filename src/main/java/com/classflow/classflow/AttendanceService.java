
package com.classflow.classflow;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AttendanceService {

    private final List<Attendance> attendanceRecords = new ArrayList<>();

    private final StudentRegistry studentRegistry;
    private final ClassSessionService classSessionService;

    public AttendanceService(StudentRegistry studentRegistry,
                             ClassSessionService classSessionService) {
        this.studentRegistry = studentRegistry;
        this.classSessionService = classSessionService;
    }

    public synchronized boolean markAttendance(String studentId,
                                               String sessionId) {

        // Validate the Israeli ID
        if (!IsraeliIdValidator.isValid(studentId)) {
            return false;
        }

        // Check that the session exists
        ClassSession session = classSessionService.getSession(sessionId);

        if (session == null) {
            return false;
        }

        // Check that the student is enrolled in the course
        if (!studentRegistry.isEnrolled(studentId, session.getCourseId())) {
            return false;
        }

        // Check that attendance is currently open
        if (!session.isAttendanceOpen()) {
            return false;
        }

        // Prevent duplicate attendance
        for (Attendance attendance : attendanceRecords) {
            if (attendance.getStudentId().equals(studentId)
                    && attendance.getSessionId().equals(sessionId)) {
                return false;
            }
        }

        // Register attendance
        Attendance newAttendance = new Attendance(studentId, sessionId);
        attendanceRecords.add(newAttendance);

        return true;
    }

    public synchronized List<Attendance> getAttendanceBySession(
            String sessionId) {

        List<Attendance> result = new ArrayList<>();

        for (Attendance attendance : attendanceRecords) {
            if (attendance.getSessionId().equals(sessionId)) {
                result.add(attendance);
            }
        }

        return result;
    }
}
