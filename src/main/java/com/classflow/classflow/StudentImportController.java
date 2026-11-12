
package com.classflow.classflow;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/students")
public class StudentImportController {

    private final StudentCsvImportService importService;

    public StudentImportController(
            StudentCsvImportService importService) {
        this.importService = importService;
    }

    @PostMapping(
            value = "/import",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> importStudents(
            @RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Please select a CSV file.");
        }

        if (file.getSize() > 1024 * 1024) {
            return ResponseEntity.badRequest()
                    .body("CSV file must be smaller than 1 MB.");
        }

        try {
            var result = importService.importStudents(
                    new InputStreamReader(
                            file.getInputStream(),
                            StandardCharsets.UTF_8
                    )
            );

            return ResponseEntity.ok(result);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR
            ).body("Could not import the CSV file.");
        }
    }
}
