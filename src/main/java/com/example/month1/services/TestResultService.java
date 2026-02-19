package com.example.month1.services;

import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.TestResultRepository;
import com.example.month1.models.Enrollment;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// TODO: Need to add service based validations

@Service
public class TestResultService {
    private final TestResultRepository testResultRepository;
    private final EnrollmentRepository enrollmentRepository;

    public TestResultService(TestResultRepository testResultRepository, EnrollmentRepository enrollmentRepository) {
        this.testResultRepository = testResultRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public void addTestResult(Long enrollmentId, String testName, double scoreEarned, double scoreMax) {
        // Validate enrollment exists
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isEmpty()) {
            System.out.println("Enrollment with id " + enrollmentId + " not found.");
            return;
        }

        // Validate scores
        if (scoreEarned < 0 || scoreMax <= 0) {
            System.out.println("Invalid scores. Max score must be positive and earned score cannot be negative.");
            return;
        }

        if (scoreEarned > scoreMax) {
            System.out.println("Score earned cannot exceed max score.");
            return;
        }

        TestResult testResult = new TestResult(null, enrollmentId, testName, scoreEarned, scoreMax);
        testResultRepository.save(testResult);
        System.out.println("Test result added with id: " + testResult.getId());
    }

    public void listAllTestResults() {
        List<TestResult> testResults = testResultRepository.getAll();
        if (testResults.isEmpty()) {
            System.out.println("No test results found.");
        } else {
            testResults.forEach(System.out::println);
        }
    }

    public void listTestResultsByEnrollment(Long enrollmentId) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isEmpty()) {
            System.out.println("Enrollment with id " + enrollmentId + " not found.");
            return;
        }

        List<TestResult> testResults = testResultRepository.findByEnrollmentId(enrollmentId);
        if (testResults.isEmpty()) {
            System.out.println("No test results found for this enrollment.");
        } else {
            System.out.println("Test results for enrollment " + enrollmentId + ":");
            testResults.forEach(System.out::println);
        }
    }

    public void findTestResultById(Long id) {
        Optional<TestResult> testResult = testResultRepository.findById(id);
        if (testResult.isPresent()) {
            System.out.println("Test result found: " + testResult.get());
        } else {
            System.out.println("Test result with id " + id + " not found.");
        }
    }

    public void deleteTestResult(Long id) {
        Optional<TestResult> testResult = testResultRepository.findById(id);
        if (testResult.isEmpty()) {
            System.out.println("Test result with id " + id + " not found.");
            return;
        }
        testResultRepository.delete(id);
        System.out.println("Test result with id " + id + " deleted successfully.");
    }
}
