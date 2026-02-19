package com.example.month1.services;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.StudentRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enrollStudentInCourse(Long studentId, Long courseId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) return null;

        Optional<Course> course = courseRepository.findById(courseId);
        if (course.isEmpty()) return null;

        Enrollment newEnroll = new Enrollment(null, studentId, courseId);
        enrollmentRepository.save(newEnroll);
        return newEnroll;
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.getAll();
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
        List<Enrollment> enrollments = enrollmentRepository.getAll();
        Optional<Enrollment> enrollment = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId))
                .findFirst();

        if (enrollment.isEmpty()) return false;

        enrollmentRepository.delete(enrollment.get().getId());
        return true;
    }

    public boolean deleteEnrollment(Long id) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        if (enrollment.isEmpty()) return false;

        enrollmentRepository.delete(id);
        return true;
    }

}
