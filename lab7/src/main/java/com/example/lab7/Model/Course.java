package com.example.lab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

@NotEmpty(message=("id must not be empty"))
@Size(min=5,max=5 , message = ("you have to write 5 numbers"))
    private String id;
    @NotEmpty(message = "Course title can't be empty")
    @Size(min=3,max=20,message = "Course title must be between 3 and 20 characters")
    private String title;

    @NotEmpty(message = "Instructor name cannot be empty")
    private String instructor;

    @NotNull(message = "Instructor name cannot be empty")
    @Positive(message = "Duration must be positive hours")
    private int durationHours;

}
