package com.learnwithiftekhar.validation_demo.validation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class CustomValidationException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex
    ) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach( err -> {
            // 1. Get field
            String fieldName = "";

            // 2. Error associated with that field
            String errorMessage = err.getDefaultMessage();

            if(err instanceof FieldError) {
                FieldError fieldError = (FieldError) err;
                fieldName = fieldError.getField();
            } else {
                // Class-level validation errors (like @AgeMatchesDateOfBirth)
                fieldName = err.getObjectName();
            }

            errors.put(fieldName, errorMessage);
        });
        // response {"fieldName" : "error message"}
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}
