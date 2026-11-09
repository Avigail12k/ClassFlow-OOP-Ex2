
package com.classflow.classflow;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DemoDataInitializer implements CommandLineRunner {

    private final StudentRegistry studentRegistry;
    private final ClassSessionService sessionService;

    public DemoDataInitializer(StudentRegistry studentRegistry,
                               ClassSessionService sessionService) {
        this.studentRegistry = studentRegistry;
        this.sessionService = sessionService;
    }

    @Override
    public void run(String... args) {

        // Demo ID only - not a real student's identity
        String studentId = "000000000";
        String courseId = "OOP101";
        String sessionId = "OOP101-LESSON1";

        Student student = new Student(studentId, "Demo Student");

        studentRegistry.addStudent(student);
        studentRegistry.enrollStudent(studentId, courseId);

        LocalDateTime start = LocalDateTime.now().minusMinutes(10);
        LocalDateTime end = LocalDateTime.now().plusHours(2);

        ClassSession session = new ClassSession(
                sessionId,
                courseId,
                "Object Oriented Programming",
                start,
                end
        );

        sessionService.addSession(session);

        // Attendance starts only when the lecturer opens it.
        System.out.println("ClassFlow demo data initialized!");
    }
}

