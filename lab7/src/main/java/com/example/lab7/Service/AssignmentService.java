package com.example.lab7.Service;

import com.example.lab7.Model.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class AssignmentService {

    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAll() {
        return assignments;
    }

    public void add(Assignment assignment) {
        assignments.add(assignment);
    }

    public boolean update(String id, Assignment assignment) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.set(i, assignment);
                return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Assignment> getByCourseId(String courseId) {
        ArrayList<Assignment> result = new ArrayList<>();
        for (Assignment a : assignments) {
            if (a.getCourseId().equals(courseId)) {
                result.add(a);
            }
        }
        return result;
    }


    public ArrayList<Assignment> getOverdue() {

        ArrayList<Assignment> result = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (Assignment a : assignments) {
            LocalDate dueDate = LocalDate.parse(a.getDeadline());  // deadline: "2024-03-10"
            if (dueDate.isBefore(today)) {
                result.add(a);
            }
        }
        return result;
    }


    public int countAssignments() {
        return assignments.size();
    }


    public ArrayList<Assignment> searchByTitle(String keyword) {

        ArrayList<Assignment> result = new ArrayList<>();

        for (Assignment a : assignments) {
            if (a.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(a);
            }
        }
        return result;
    }
}
