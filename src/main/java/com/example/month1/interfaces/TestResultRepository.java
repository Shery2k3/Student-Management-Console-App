package com.example.month1.interfaces;

import com.example.month1.models.TestResult;

import java.util.List;
import java.util.Optional;

public interface TestResultRepository {
    void save(TestResult testResult);
    Optional<TestResult> findById(Long id);
    List<TestResult> getAll();
    List<TestResult> findByEnrollmentId(Long enrollmentId);
    void delete(Long id);
}
