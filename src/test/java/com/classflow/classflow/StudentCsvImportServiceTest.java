
package com.classflow.classflow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.*;

class StudentCsvImportServiceTest {

    private StudentRegistry registry;
    private StudentCsvImportService importService;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
        importService = new StudentCsvImportService(registry);
    }

    @Test
    void shouldImportValidStudents() throws Exception {
        String csv = """
                studentId,name,courseId
                000000018,Noa Cohen,OOP101
                000000026,Daniel Levi,OOP101
                """;

        var result = importService.importStudents(
                new StringReader(csv));

        assertEquals(2, result.imported());
        assertEquals(0, result.skipped());
        assertTrue(registry.isEnrolled("000000018", "OOP101"));
        assertTrue(registry.isEnrolled("000000026", "OOP101"));
    }

    @Test
    void shouldSkipDuplicateEnrollment() throws Exception {
        String csv = """
                studentId,name,courseId
                000000018,Noa Cohen,OOP101
                """;

        importService.importStudents(new StringReader(csv));

        var secondImport = importService.importStudents(
                new StringReader(csv));

        assertEquals(0, secondImport.imported());
        assertEquals(1, secondImport.skipped());
        assertEquals(1, secondImport.errors().size());
    }

    @Test
    void shouldRejectInvalidStudentId() throws Exception {
        String csv = """
                studentId,name,courseId
                123456789,Invalid Student,OOP101
                """;

        var result = importService.importStudents(
                new StringReader(csv));

        assertEquals(0, result.imported());
        assertEquals(1, result.skipped());
        assertNull(registry.getStudent("123456789"));
    }

    @Test
    void shouldRejectInvalidHeader() {
        String csv = """
                id,name,course
                000000018,Noa Cohen,OOP101
                """;

        assertThrows(
                IllegalArgumentException.class,
                () -> importService.importStudents(
                        new StringReader(csv))
        );
    }

    @Test
    void shouldRejectEmptyFile() {
        assertThrows(
                IllegalArgumentException.class,
                () -> importService.importStudents(
                        new StringReader(""))
        );
    }

    @Test
    void shouldAllowStudentInDifferentCourses() throws Exception {
        String csv = """
                studentId,name,courseId
                000000018,Noa Cohen,OOP101
                000000018,Noa Cohen,CS102
                """;

        var result = importService.importStudents(
                new StringReader(csv));

        assertEquals(2, result.imported());
        assertEquals(0, result.skipped());

        assertTrue(registry.isEnrolled("000000018", "OOP101"));
        assertTrue(registry.isEnrolled("000000018", "CS102"));
    }
}
