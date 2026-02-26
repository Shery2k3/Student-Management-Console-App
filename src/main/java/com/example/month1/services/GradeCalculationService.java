package com.example.month1.services;

import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.StudentRepository;
import com.example.month1.repositories.TestResultRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class GradeCalculationService {
    private final TestResultRepository testResultRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;

    public GradeCalculationService(TestResultRepository testResultRepository, EnrollmentRepository enrollmentRepository,
                                   StudentRepository studentRepository) {
        this.testResultRepository = testResultRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
    }

    /**
     * Calculate the average grade for a specific enrollment.
     * Returns -1 if no test results exist.
     */
    public double calculateCourseGrade(Long enrollmentId) {
        List<TestResult> testResults = testResultRepository.findByEnrollmentId(enrollmentId);

        if (testResults.isEmpty()) {
            return -1.0;
        }

        double sum = 0.0;
        for (TestResult test : testResults) {
            sum += test.getPercentage();
        }

        return sum / testResults.size();
    }

    /**
     * Calculate course grade directly from pre-fetched test results
     */
    public double calculateCourseGradeFromResults(List<TestResult> testResults) {
        if (testResults.isEmpty()) {
            return -1.0;
        }

        double sum = 0.0;
        for (TestResult test : testResults) {
            sum += test.getPercentage();
        }

        return sum / testResults.size();
    }

    /**
     * Convert percentage to letter grade.
     */
    public String getLetterGrade(double percentage) {
        if (percentage < 0) return "N/A";
        if (percentage >= 93) return "A";
        if (percentage >= 90) return "A-";
        if (percentage >= 87) return "B+";
        if (percentage >= 83) return "B";
        if (percentage >= 80) return "B-";
        if (percentage >= 77) return "C+";
        if (percentage >= 73) return "C";
        if (percentage >= 70) return "C-";
        if (percentage >= 67) return "D+";
        if (percentage >= 63) return "D";
        if (percentage >= 60) return "D-";
        return "F";
    }

    /**
     * Convert letter grade to GPA points (4.0 scale).
     */
    public double convertToGPA(String letterGrade) {
        return switch (letterGrade) {
            case "A" -> 4.0;
            case "A-" -> 3.7;
            case "B+" -> 3.3;
            case "B" -> 3.0;
            case "B-" -> 2.7;
            case "C+" -> 2.3;
            case "C" -> 2.0;
            case "C-" -> 1.7;
            case "D+" -> 1.3;
            case "D" -> 1.0;
            case "D-" -> 0.7;
            case "F" -> 0.0;
            default -> 0.0;
        };
    }

    /**
     * Calculate cumulative GPA for a student across all enrollments.
     * Returns -1 if the student has no graded courses.
     */
    @Transactional(readOnly = true)
    public double calculateCumulativeGPA(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            return -1.0;
        }

        // Single query fetches enrollments + courses + test results (avoids N+1)
        List<Enrollment> enrollments = enrollmentRepository.findByStudentIdWithTestResults(studentId);

        if (enrollments.isEmpty()) {
            return -1.0;
        }

        double totalGradePoints = 0.0;
        double totalCreditHours = 0.0;

        for (Enrollment enrollment : enrollments) {
            // Course is fetched via JOIN in enrollment
            Course course = enrollment.getCourse();
            // Test results are fetched via LEFT JOIN too
            List<TestResult> testResults = enrollment.getTestResults();

            double courseGrade = calculateCourseGradeFromResults(testResults);

            if (courseGrade >= 0) {
                String letterGrade = getLetterGrade(courseGrade);
                double gradePoints = convertToGPA(letterGrade);
                int creditHours = course.getCreditHours();

                totalGradePoints += (gradePoints * creditHours);
                totalCreditHours += creditHours;
            }
        }

        if (totalCreditHours > 0) {
            return totalGradePoints / totalCreditHours;
        }

        return -1.0;
    }
}
