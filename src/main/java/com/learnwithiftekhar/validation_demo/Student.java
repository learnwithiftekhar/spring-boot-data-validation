package com.learnwithiftekhar.validation_demo;

import com.learnwithiftekhar.validation_demo.validation.AgeMatchesDateOfBirth;
import com.learnwithiftekhar.validation_demo.validation.MinimumAge;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@ToString
@AgeMatchesDateOfBirth
public class Student {
    @NotBlank(message = "Student ID is required.")
    @Pattern(regexp = "^S\\d{5}$", message = "Student id must be in the format 'S' followed by 5 digits (e.g. S12345)")
    private String studentId;

    @NotBlank(message = "First Name is required.")
    private String firstName;

    @NotNull(message = "Middle Name cannot be null.")
    private String middleName;

    @NotBlank(message = "Last Name is required.")
    private String lastName;

    @NotNull(message = "Age it required.")
    @Min(value = 17, message = "Student must be at least 17 years old")
    @Max(value = 100, message = "Student age must not be grater than 100 years.")
    private Integer age;

    @NotNull(message = "Date of birth is required.")
    @Past(message = "Date of birth must be in the past.")
    @MinimumAge(value = 17, message = "Student must be at least 17 years old.")
    private LocalDate dateOfBirth;

    @NotNull(message = "Expected graduation date is required.")
    @Future(message = "Graduation date must be in the future.")
    private LocalDate expectedGraduationDate;

    @NotNull(message = "Email address is required.")
    @Email(message = "Please provie valid email address.")
    private String email;

    @NotEmpty(message = "Student must enrolled in at least one course.")
    private List<String> enrolledCourses;

    @NotNull(message = "GPA is required.")
    @DecimalMin(value = "0.0", inclusive = true, message = "GPA must be at least 0.0")
    @DecimalMax(value = "4.0", inclusive = true, message = "GPA must not exceed 4.0")
    @Digits(integer = 1, fraction = 2, message = "GPA must have at most 1 integer and 2   digits.")
    private BigDecimal gpa;

}
