package com.example.lab7.Controller;

import com.example.lab7.ApiResponse.ApiResponse;
import com.example.lab7.Model.Assignment;
import com.example.lab7.Service.AssignmentService;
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
@RequestMapping("/api/v1/assignment")
public class AssignmentController {

    @Autowired
    private final AssignmentService assignmentService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllAssignments() {
        return ResponseEntity.status(200).body(assignmentService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@Valid @RequestBody Assignment assignment, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        assignmentService.add(assignment);
        return ResponseEntity.status(200).body(new ApiResponse("Assignment added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id, @Valid @RequestBody Assignment assignment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        boolean isUpdated = assignmentService.update(id, assignment);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Invalid ID"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id) {

        boolean isDeleted = assignmentService.delete(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Invalid ID"));
    }



    @GetMapping("/by-course/{courseId}")
    public ResponseEntity<?> getByCourseId(@PathVariable String courseId) {
        return ResponseEntity.status(200).body(assignmentService.getByCourseId(courseId));
    }



    @GetMapping("/overdue")
    public ResponseEntity<?> getOverdueAssignments() {
        return ResponseEntity.status(200).body(assignmentService.getOverdue());
    }


    @GetMapping("/count")
    public ResponseEntity<?> countAssignments() {
        int count = assignmentService.countAssignments();
        return ResponseEntity.status(200).body("Total Assignments: " + count);
    }



    @GetMapping("/search/{keyword}")
    public ResponseEntity<?> searchAssignments(@PathVariable String keyword) {
        return ResponseEntity.status(200).body(assignmentService.searchByTitle(keyword));
    }
}
