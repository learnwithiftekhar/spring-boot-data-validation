package com.learnwithiftekhar.validation_demo.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = MinimumAgeValidator.class)
@Target({ ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface MinimumAge {
    String message() default "Student does not meet the minimum age requirement.";

    // Parameter to specify the minimum age
    int value();

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
