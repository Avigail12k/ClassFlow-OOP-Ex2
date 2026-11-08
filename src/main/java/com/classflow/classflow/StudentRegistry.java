
package com.classflow.classflow;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Service
public class StudentRegistry {

    private final Map<String, Student> students = new HashMap<>();

    private final Map<String, Set<String>> courseEnrollments =
            new HashMap<>();

    public synchronized boolean addStudent(Student student) {
        if (student == null
                || !IsraeliIdValidator.isValid(student.getStudentId())
                || students.containsKey(student.getStudentId())) {
            return false;
        }

        students.put(student.getStudentId(), student);
        return true;
    }

    public synchronized boolean enrollStudent(
            String studentId, String courseId) {

        if (!students.containsKey(studentId)
                || courseId == null || courseId.isBlank()) {
            return false;
        }

        courseEnrollments
                .computeIfAbsent(courseId, key -> new HashSet<>())
                .add(studentId);

        return true;
    }

    public synchronized boolean isEnrolled(
            String studentId, String courseId) {

        Set<String> enrolledStudents = courseEnrollments.get(courseId);

        return enrolledStudents != null
                && enrolledStudents.contains(studentId);
    }

    public synchronized Student getStudent(String studentId) {
        return students.get(studentId);
    }
}
