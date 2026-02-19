package com.example.month1.interfaces;

import com.example.month1.models.Course;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    void save(Course course);
    Optional<Course> findById(Long id);
    List<Course> getAll();
    void remove(Long id);
    Course update(Long id, String name, int creditHours, Long professorId);
}
