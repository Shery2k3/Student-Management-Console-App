package com.example.month1.services;

import com.example.month1.repositories.CourseRepository;
import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.StudentRepository;
import com.example.month1.repositories.TestResultRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final TestResultRepository testResultRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository,
                             CourseRepository courseRepository, TestResultRepository testResultRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.testResultRepository = testResultRepository;
    }

    public Enrollment enrollStudentInCourse(Long studentId, Long courseId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) return null;

        Optional<Course> course = courseRepository.findById(courseId);
        if (course.isEmpty()) return null;

        boolean alreadyEnrolled = enrollmentRepository.findByStudentId(studentId).stream()
                .anyMatch(e -> e.getCourseId().equals(courseId));
        if (alreadyEnrolled)
            throw new IllegalArgumentException("Student is already enrolled in this course.");

        Enrollment newEnroll = new Enrollment(null, studentId, courseId);
        return enrollmentRepository.save(newEnroll);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Optional<Enrollment> findEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    public boolean unenrollStudentFromCourse(Long studentId, Long courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        Optional<Enrollment> enrollment = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId))
                .findFirst();

        if (enrollment.isEmpty()) return false;

        // Cascade: remove test results for this enrollment
        List<TestResult> results = testResultRepository.findByEnrollmentId(enrollment.get().getId());
        results.forEach(r -> testResultRepository.deleteById(r.getId()));

        enrollmentRepository.deleteById(enrollment.get().getId());
        return true;
    }

    public boolean deleteEnrollment(Long id) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        if (enrollment.isEmpty()) return false;

        // Cascade: remove test results for this enrollment
        List<TestResult> results = testResultRepository.findByEnrollmentId(id);
        results.forEach(r -> testResultRepository.deleteById(r.getId()));

        enrollmentRepository.deleteById(id);
        return true;
    }

}
