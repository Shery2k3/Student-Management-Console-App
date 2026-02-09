package com.example.month1.interfaces;

import com.example.month1.models.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {
    void save(Enrollment enrollment);
    Optional<Enrollment> findById(Long id);
    List<Enrollment> getAll();
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
    void delete(Long id);
}
