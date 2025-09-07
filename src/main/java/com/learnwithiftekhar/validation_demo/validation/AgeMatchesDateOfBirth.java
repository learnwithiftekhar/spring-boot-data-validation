package com.learnwithiftekhar.validation_demo.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = AgeValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface AgeMatchesDateOfBirth {

    // Default message
    String message() default "The provided age does not match the date of birth";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
