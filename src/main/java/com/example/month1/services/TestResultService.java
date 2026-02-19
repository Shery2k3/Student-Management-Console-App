package com.example.month1.services;

import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.TestResultRepository;
import com.example.month1.models.Enrollment;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TestResultService {
    private final TestResultRepository testResultRepository;
    private final EnrollmentRepository enrollmentRepository;

    public TestResultService(TestResultRepository testResultRepository, EnrollmentRepository enrollmentRepository) {
        this.testResultRepository = testResultRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public TestResult addTestResult(Long enrollmentId, String testName, double scoreEarned, double scoreMax) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isEmpty()) return null;

        if (scoreEarned < 0 || scoreMax <= 0)
            throw new IllegalArgumentException("Invalid scores. Max score must be positive and earned score cannot be negative.");

        if (scoreEarned > scoreMax)
            throw new IllegalArgumentException("Score earned cannot exceed max score.");

        TestResult testResult = new TestResult(null, enrollmentId, testName, scoreEarned, scoreMax);
        testResultRepository.save(testResult);
        return testResult;
    }

    public List<TestResult> getAllTestResults() {
        return testResultRepository.getAll();
    }

    public List<TestResult> getTestResultsByEnrollment(Long enrollmentId) {
        return testResultRepository.findByEnrollmentId(enrollmentId);
    }

    public Optional<TestResult> findTestResultById(Long id) {
        return testResultRepository.findById(id);
    }

    public boolean deleteTestResult(Long id) {
        Optional<TestResult> testResult = testResultRepository.findById(id);
        if (testResult.isEmpty()) return false;

        testResultRepository.delete(id);
        return true;
    }
}
