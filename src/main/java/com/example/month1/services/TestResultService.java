package com.example.month1.services;

import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.TestResultRepository;
import com.example.month1.models.Enrollment;
import com.example.month1.models.TestResult;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TestResultService {
    private final TestResultRepository testResultRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final Validator validator;

    public TestResultService(TestResultRepository testResultRepository, EnrollmentRepository enrollmentRepository,
                             Validator validator) {
        this.testResultRepository = testResultRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.validator = validator;
    }

    @Transactional
    public TestResult addTestResult(Long enrollmentId, String testName, double scoreEarned, double scoreMax) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isEmpty()) return null;

        if (scoreEarned > scoreMax)
            throw new IllegalArgumentException("Score earned cannot exceed max score.");

        TestResult testResult = new TestResult(null, enrollment.get(), testName, scoreEarned, scoreMax);
        validate(testResult);
        return testResultRepository.save(testResult);
    }

    public List<TestResult> getAllTestResults() {
        return testResultRepository.findAll();
    }

    public List<TestResult> getTestResultsByEnrollment(Long enrollmentId) {
        return testResultRepository.findByEnrollmentId(enrollmentId);
    }

    public Optional<TestResult> findTestResultById(Long id) {
        return testResultRepository.findById(id);
    }

    @Transactional
    public boolean deleteTestResult(Long id) {
        Optional<TestResult> testResult = testResultRepository.findById(id);
        if (testResult.isEmpty()) return false;

        testResultRepository.deleteById(id);
        return true;
    }

    private void validate(TestResult testResult) {
        Set<ConstraintViolation<TestResult>> violations = validator.validate(testResult);
        if (!violations.isEmpty()) {
            String message = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException(message);
        }
    }
}
