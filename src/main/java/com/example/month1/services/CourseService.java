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

    public Course addCourse(String name, int creditHours, Long professorId) {
        Course course = new Course(null, name, creditHours, professorId);
        repository.save(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return repository.getAll();
    }

    public Optional<Course> findCourseById(Long id) {
        return repository.findById(id);
    }

    public Course updateCourse(Long id, String name, int creditHours, Long professorId) {
        Optional<Course> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        if (creditHours <= 0) throw new IllegalArgumentException("Credit hours must be positive.");

        return repository.update(id, name, creditHours, professorId);
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> course = repository.findById(id);
        if (course.isEmpty()) return false;

        repository.remove(id);
        return true;
    }

}
