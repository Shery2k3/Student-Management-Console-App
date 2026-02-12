package com.example.month1.services;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.StudentRepository;
import com.example.month1.interfaces.TestResultRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GradeCalculationService {
    private final TestResultRepository testResultRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public GradeCalculationService(TestResultRepository testResultRepository, EnrollmentRepository enrollmentRepository, 
                                   StudentRepository studentRepository, CourseRepository courseRepository) {
        this.testResultRepository = testResultRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    /**
     * Calculate the average grade for a specific enrollment
     * Returns -1 if no test results exist
     */
    public double calculateCourseGrade(Long enrollmentId) {
        List<TestResult> testResults = testResultRepository.findByEnrollmentId(enrollmentId);
        
        if (testResults.isEmpty()) {
            return -1.0; // No grade yet
        }

        double sum = 0.0;
        for (TestResult test : testResults) {
            sum += test.getPercentage();
        }

        return sum / testResults.size();
    }

    /**
     * Convert percentage to letter grade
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
     * Convert letter grade to GPA points (4.0 scale)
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
     * Calculate cumulative GPA for a student across all enrollments
     */
    public double calculateCumulativeGPA(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            return -1.0;
        }

        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        
        if (enrollments.isEmpty()) {
            return -1.0; // No enrollments
        }

        double totalGradePoints = 0.0;
        double totalCreditHours = 0.0;

        for (Enrollment enrollment : enrollments) {
            double courseGrade = calculateCourseGrade(enrollment.getId());
            
            // Only include courses that have grades
            if (courseGrade >= 0) {
                Optional<Course> course = courseRepository.findById(enrollment.getCourseId());
                if (course.isPresent()) {
                    String letterGrade = getLetterGrade(courseGrade);
                    double gradePoints = convertToGPA(letterGrade);
                    int creditHours = course.get().getCreditHours();
                    
                    totalGradePoints += (gradePoints * creditHours);
                    totalCreditHours += creditHours;
                }
            }
        }

        if (totalCreditHours > 0) {
            return totalGradePoints / totalCreditHours;
        }

        return -1.0; // No graded courses
    }

    /**
     * Display student's GPA with detailed breakdown
     */
    public void displayStudentGPA(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            System.out.println("Student with id " + studentId + " not found.");
            return;
        }

        System.out.println("\n=== GPA Report for " + student.get().getName() + " ===");

        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        System.out.println("\nCourse Grades:");
        System.out.println("─────────────────────────────────────────────────────────");

        boolean hasGrades = false;

        for (Enrollment enrollment : enrollments) {
            Optional<Course> course = courseRepository.findById(enrollment.getCourseId());
            if (course.isPresent()) {
                double courseGrade = calculateCourseGrade(enrollment.getId());
                String courseName = course.get().getName();
                int creditHours = course.get().getCreditHours();
                
                if (courseGrade >= 0) {
                    String letterGrade = getLetterGrade(courseGrade);
                    double gpaPoints = convertToGPA(letterGrade);
                    System.out.printf("%s (%d credits): %.1f%% (%s) - %.1f GPA points%n", 
                        courseName, creditHours, courseGrade, letterGrade, gpaPoints);
                    hasGrades = true;
                } else {
                    System.out.printf("%s (%d credits): No grade yet%n", courseName, creditHours);
                }
            }
        }

        System.out.println("─────────────────────────────────────────────────────────");

        if (hasGrades) {
            double cumulativeGPA = calculateCumulativeGPA(studentId);
            System.out.printf("Cumulative GPA: %.2f%n", cumulativeGPA);
        } else {
            System.out.println("Cumulative GPA: N/A (no completed courses with grades)");
        }
        System.out.println();
    }

    /**
     * Display course grade for a specific enrollment
     */
    public void displayCourseGrade(Long enrollmentId) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isEmpty()) {
            System.out.println("Enrollment with id " + enrollmentId + " not found.");
            return;
        }

        Optional<Course> course = courseRepository.findById(enrollment.get().getCourseId());
        Optional<Student> student = studentRepository.findById(enrollment.get().getStudentId());

        if (course.isEmpty() || student.isEmpty()) {
            System.out.println("Invalid enrollment data.");
            return;
        }

        double courseGrade = calculateCourseGrade(enrollmentId);

        System.out.println("\n=== Course Grade ===");
        System.out.println("Student: " + student.get().getName());
        System.out.println("Course: " + course.get().getName() + " (" + course.get().getCreditHours() + " credits)");

        if (courseGrade >= 0) {
            String letterGrade = getLetterGrade(courseGrade);
            System.out.printf("Grade: %.1f%% (%s)%n", courseGrade, letterGrade);
        } else {
            System.out.println("Grade: No test results yet");
        }
        System.out.println();
    }
}
