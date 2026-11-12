
package com.classflow.classflow;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentCsvImportService {

    private final StudentRegistry studentRegistry;

    public StudentCsvImportService(StudentRegistry studentRegistry) {
        this.studentRegistry = studentRegistry;
    }

    public ImportResult importStudents(Reader reader)
            throws IOException {

        int imported = 0;
        int skipped = 0;
        List<String> errors = new ArrayList<>();

        BufferedReader bufferedReader =
                new BufferedReader(reader);

        String header = bufferedReader.readLine();

        if (header == null) {
            throw new IllegalArgumentException(
                    "CSV file is empty");
        }

        // Remove a possible UTF-8 BOM.
        header = header.replaceFirst("^\uFEFF", "");

        if (!header.trim().equalsIgnoreCase(
                "studentId,name,courseId")) {
            throw new IllegalArgumentException(
                    "Expected header: studentId,name,courseId");
        }

        String line;
        int lineNumber = 1;

        while ((line = bufferedReader.readLine()) != null) {
            lineNumber++;

            if (line.isBlank()) {
                continue;
            }

            String[] columns = line.split(",", -1);

            if (columns.length != 3) {
                skipped++;
                errors.add("Line " + lineNumber
                        + ": Expected 3 columns");
                continue;
            }

            String studentId = columns[0].trim();
            String name = columns[1].trim();
            String courseId = columns[2].trim();

            if (!IsraeliIdValidator.isValid(studentId)
                    || name.isBlank()
                    || courseId.isBlank()) {

                skipped++;
                errors.add("Line " + lineNumber
                        + ": Invalid student data");
                continue;
            }

            if (studentRegistry.isEnrolled(studentId, courseId)) {
                skipped++;
                errors.add("Line " + lineNumber
                        + ": Student already enrolled in this course");
                continue;
            }

            Student existing =
                    studentRegistry.getStudent(studentId);

            if (existing == null) {
                Student student =
                        new Student(studentId, name);

                if (!studentRegistry.addStudent(student)) {
                    skipped++;
                    errors.add("Line " + lineNumber
                            + ": Could not add student");
                    continue;
                }

            } else if (!existing.getName().equals(name)) {
                skipped++;
                errors.add("Line " + lineNumber
                        + ": Student ID has a different name");
                continue;
            }

            boolean enrolled =
                    studentRegistry.enrollStudent(
                            studentId, courseId);

            if (enrolled) {
                imported++;
            } else {
                skipped++;
                errors.add("Line " + lineNumber
                        + ": Could not enroll student");
            }
        }

        return new ImportResult(imported, skipped, errors);
    }

    public record ImportResult(
            int imported,
            int skipped,
            List<String> errors) {
    }
}
