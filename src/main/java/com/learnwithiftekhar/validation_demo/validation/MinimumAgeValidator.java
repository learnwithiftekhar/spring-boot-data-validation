package com.learnwithiftekhar.validation_demo.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.Period;

public class MinimumAgeValidator implements ConstraintValidator<MinimumAge, LocalDate> {

    private int minimunAge;

    @Override
    public void initialize(MinimumAge constraintAnnotation) {
        // Get the minimum age value from the annotation parameter
        this.minimunAge = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(LocalDate dateOfBirth,
                           ConstraintValidatorContext constraintValidatorContext) {
        // The core logic: Calculate the period between the DOB and today
        Period period = Period.between(dateOfBirth, LocalDate.now());

        return period.getYears() >= minimunAge;
    }
}
