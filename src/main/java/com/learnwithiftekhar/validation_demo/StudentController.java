package com.learnwithiftekhar.validation_demo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @PostMapping
    public ResponseEntity<Student> processStudentInputData(
            @Valid @RequestBody Student student
    ) {
        return ResponseEntity.ok(student);
    }
}
