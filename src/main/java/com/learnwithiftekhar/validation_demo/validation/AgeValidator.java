package com.learnwithiftekhar.validation_demo.validation;

import com.learnwithiftekhar.validation_demo.Student;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.Period;

public class AgeValidator implements ConstraintValidator<AgeMatchesDateOfBirth, Student> {

    @Override
    public boolean isValid(
            Student student,
            ConstraintValidatorContext constraintValidatorContext) {
        
        // If either age or dateOfBirth is null, let other validators handle those
        if (student.getAge() == null || student.getDateOfBirth() == null) {
            return true;
        }
        
        // Calculate the age based on the date of birth
        int calculatedAge = Period.between(student.getDateOfBirth(), LocalDate.now())
                .getYears();

        // Check if the calculated age matches the provided age
        return student.getAge() == calculatedAge;
    }
}
