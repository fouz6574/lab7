package com.example.lab7.Controller;

import com.example.lab7.ApiResponse.ApiResponse;
import com.example.lab7.Model.Course;
import com.example.lab7.Service.CourseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@Data
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/course")
public class CourseController {

    @Autowired
    private final CourseService courseService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.status(200).body(courseService.getAll());
    }



    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@Valid @RequestBody Course course, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        courseService.add(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id, @Valid @RequestBody Course course, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        boolean updated = courseService.update(id, course);

        if (!updated) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("Invalid Course ID"));
        }

        return ResponseEntity.status(200)
                .body(new ApiResponse("Course updated successfully"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {

        boolean deleted = courseService.delete(id);

        if (!deleted) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid Course ID"));
        }

        return ResponseEntity.status(200)
                .body(new ApiResponse("Course deleted successfully"));
    }

    @GetMapping("/filter-by-hours/{hours}")
    public ResponseEntity<?> filterByHours(@PathVariable int hours) {
        return ResponseEntity.status(200).body(courseService.filterByHours(hours));
    }


    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable String id) {

        Course course = courseService.getCourseById(id);

        if (course == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid Course ID"));
        }

        return ResponseEntity.status(200).body(course);
    }



    @GetMapping("/get-by-instructor/{name}")
    public ResponseEntity<?> getByInstructor(@PathVariable String name) {
        return ResponseEntity.status(200).body(courseService.getCoursesByInstructor(name));
    }



    @GetMapping("/count")
    public ResponseEntity<?> countCourses() {
        int count = courseService.countCourses();
        return ResponseEntity.status(200).body("Total Courses: " + count);
    }







}
