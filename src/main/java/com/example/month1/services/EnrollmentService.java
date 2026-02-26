package com.example.month1.services;

import com.example.month1.repositories.CourseRepository;
import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.StudentRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional
    public Enrollment enrollStudentInCourse(Long studentId, Long courseId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) return null;

        Optional<Course> course = courseRepository.findById(courseId);
        if (course.isEmpty()) return null;

        boolean alreadyEnrolled = enrollmentRepository.findByStudentId(studentId).stream()
                .anyMatch(e -> e.getCourse().getId().equals(courseId));
        if (alreadyEnrolled)
            throw new IllegalArgumentException("Student is already enrolled in this course.");

        Enrollment newEnroll = new Enrollment(null, student.get(), course.get());
        return enrollmentRepository.save(newEnroll);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAllWithDetails();
    }

    public Optional<Enrollment> findEnrollmentById(Long id) {
        return enrollmentRepository.findByIdWithDetails(id);
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    @Transactional
    public boolean unenrollStudentFromCourse(Long studentId, Long courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        Optional<Enrollment> enrollment = enrollments.stream()
                .filter(e -> e.getCourse().getId().equals(courseId))
                .findFirst();

        if (enrollment.isEmpty()) return false;

        // JPA cascade delete
        enrollmentRepository.delete(enrollment.get());
        return true;
    }

    @Transactional
    public boolean deleteEnrollment(Long id) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        if (enrollment.isEmpty()) return false;

        // JPA cascade delete here
        enrollmentRepository.delete(enrollment.get());
        return true;
    }

    @Transactional
    public Enrollment updateAttendance(Long enrollmentId, double percentage) {
        if (percentage < 0 || percentage > 100)
            throw new IllegalArgumentException("Attendance must be between 0 and 100.");

        Optional<Enrollment> enrollment = enrollmentRepository.findByIdWithDetails(enrollmentId);
        if (enrollment.isEmpty()) return null;

        Enrollment e = enrollment.get();
        e.setAttendancePercentage(percentage);
        return enrollmentRepository.save(e);
    }

    public boolean meetsMinimumAttendance(Long enrollmentId, double minPercentage) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isEmpty()) return false;

        Double attendance = enrollment.get().getAttendancePercentage();
        return attendance != null && attendance >= minPercentage;
    }
}
