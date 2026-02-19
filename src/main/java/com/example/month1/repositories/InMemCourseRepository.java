package com.example.month1.repositories;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.models.Course;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemCourseRepository implements CourseRepository {
    private final Map<Long, Course> store = new HashMap<>();
    private Long currentId = 1L;

    @Override
    public void save(Course course) {
        if (course.getId() == null)
            course.setId(currentId++);
        store.put(course.getId(), course);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Course> getAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    @Override
    public Course update(Long id, String name, int creditHours, Long professorId) {
        Course course = new Course(id, name, creditHours, professorId);
        store.put(id, course);
        return course;
    }
}
