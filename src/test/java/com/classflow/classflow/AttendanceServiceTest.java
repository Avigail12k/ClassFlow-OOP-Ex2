
package com.classflow.classflow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AttendanceServiceTest {

    private StudentRegistry studentRegistry;
    private ClassSessionService sessionService;
    private AttendanceService attendanceService;

    private static final String STUDENT_ID = "000000000";
    private static final String SESSION_ID = "LESSON1";
    private static final String COURSE_ID = "OOP101";

    @BeforeEach
    void setUp() {
        studentRegistry = new StudentRegistry();
        sessionService = new ClassSessionService();

        attendanceService = new AttendanceService(
                studentRegistry,
                sessionService
        );

        Student student = new Student(
                STUDENT_ID,
                "Demo Student"
        );

        studentRegistry.addStudent(student);
        studentRegistry.enrollStudent(STUDENT_ID, COURSE_ID);

        ClassSession session = new ClassSession(
                SESSION_ID,
                COURSE_ID,
                "Object Oriented Programming",
                LocalDateTime.now().minusMinutes(5),
                LocalDateTime.now().plusMinutes(30)
        );

        sessionService.addSession(session);
        sessionService.openAttendance(SESSION_ID);
    }

    @Test
    void validStudentShouldRegisterSuccessfully() {
        boolean result = attendanceService.markAttendance(
                STUDENT_ID,
                SESSION_ID
        );

        assertTrue(result);

        List<Attendance> records =
                attendanceService.getAttendanceBySession(
                        SESSION_ID
                );

        assertEquals(1, records.size());
        assertEquals(
                STUDENT_ID,
                records.get(0).getStudentId()
        );
        assertEquals(
                SESSION_ID,
                records.get(0).getSessionId()
        );
        assertNotNull(records.get(0).getCheckInTime());
    }

    @Test
    void duplicateAttendanceShouldBeRejected() {
        assertTrue(attendanceService.markAttendance(
                STUDENT_ID,
                SESSION_ID
        ));

        assertFalse(attendanceService.markAttendance(
                STUDENT_ID,
                SESSION_ID
        ));

        assertEquals(
                1,
                attendanceService
                        .getAttendanceBySession(SESSION_ID)
                        .size()
        );
    }

    @Test
    void invalidStudentIdShouldBeRejected() {
        assertFalse(attendanceService.markAttendance(
                "123",
                SESSION_ID
        ));

        assertTrue(attendanceService
                .getAttendanceBySession(SESSION_ID)
                .isEmpty());
    }

    @Test
    void studentNotEnrolledShouldBeRejected() {
        String otherStudentId = "000000018";

        studentRegistry.addStudent(
                new Student(otherStudentId, "Other Student")
        );

        assertFalse(attendanceService.markAttendance(
                otherStudentId,
                SESSION_ID
        ));

        assertTrue(attendanceService
                .getAttendanceBySession(SESSION_ID)
                .isEmpty());
    }

    @Test
    void unknownSessionShouldBeRejected() {
        assertFalse(attendanceService.markAttendance(
                STUDENT_ID,
                "UNKNOWN-SESSION"
        ));
    }

    @Test
    void closedAttendanceWindowShouldRejectRegistration() {
        sessionService.closeAttendance(SESSION_ID);

        assertFalse(attendanceService.markAttendance(
                STUDENT_ID,
                SESSION_ID
        ));

        assertTrue(attendanceService
                .getAttendanceBySession(SESSION_ID)
                .isEmpty());
    }
}
