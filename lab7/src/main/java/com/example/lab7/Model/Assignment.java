package com.example.lab7.Model;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Assignment {


    @NotEmpty(message ="Assignment id can't be empty")
    private String id;

    @NotEmpty(message = "Course id can't be empty")
    private String courseId;

    @NotEmpty(message = "Assignment title can't be empty")
    @Size(min = 3, max = 30, message = "Assignment title must be between 3 and 30 characters")
    private String title;

    @NotEmpty(message = "Deadline cannot be empty")
    private String deadline;
}