package com.example.month1.services;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.models.Course;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public void addCourse(String name, int creditHours, Long professorId) {
        Course course = new Course(null, name, creditHours, professorId);
        repository.save(course);
        System.out.println("Course added with id: " + course.getId());
    }

    public void listAllCourses() {
        List<Course> courses = repository.getAll();
        if (courses.isEmpty())
            System.out.println("No courses found.");
        else
            courses.forEach(System.out::println);
    }

    public void findCourseById(Long id) {
        Optional<Course> course = repository.findById(id);
        if (course.isPresent()) {
            System.out.println("Course found: " + course.get());
        } else {
            System.out.println("Course with id " + id + "not found.");
        }
    }

    public void updateCourse(Long id, String name, int creditHours, Long professorId) {
        Optional<Course> existing = repository.findById(id);
        if (existing.isEmpty()) {
            System.out.println("Course with id " + id + " not found.");
            return;
        }

        if (creditHours <= 0) {
            System.out.println("Credit hours must be positive.");
            return;
        }

        Course updated = repository.update(id, name, creditHours, professorId);
        System.out.println("Updated course: " + updated);
    }

    public void deleteCourse(Long id) {
        Optional<Course> course = repository.findById(id);
        if (course.isEmpty()) {
            System.out.println("Course with id " + id + "not found.");
            return;
        }
        repository.remove(id);
        System.out.println("Course with id " + id + " deleted successfully.");
    }

}
