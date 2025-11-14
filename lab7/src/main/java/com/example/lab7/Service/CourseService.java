package com.example.lab7.Service;

import com.example.lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getAll() {
        return courses;
    }

    public void add(Course course) {
        courses.add(course);
    }

    public boolean update(String id, Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Course> filterByHours(int hours) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getDurationHours() >= hours) {
                result.add(c);
            }
        }
        return result;
    }


    public Course getCourseById(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Course> getCoursesByInstructor(String instructorName) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getInstructor().equalsIgnoreCase(instructorName)) {
                result.add(c);
            }
        }
        return result;
    }


    public int countCourses() {
        return courses.size();
    }
}

