package com.example.month1.repositories;

import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.models.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemEnrollmentRepository implements EnrollmentRepository {
    public final Map<Long, Enrollment> store = new HashMap<>();
    private Long currentId = 1L;

    @Override
    public void save(Enrollment enrollment) {
        if (enrollment.getId() == null)
            enrollment.setId(currentId++);
        store.put(enrollment.getId(), enrollment);
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Enrollment> getAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        return store.values().stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Enrollment> findByCourseId(Long courseId) {
        return store.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
