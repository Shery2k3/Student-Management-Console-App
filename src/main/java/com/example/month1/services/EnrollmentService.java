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

    public EnrollmentService(EnrollmentRepository repository, EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // TODO: Validate Student and course IDs before enrolling AND enrolling by name
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Enrollment newEnroll = new Enrollment(null, studentId, courseId);
        enrollmentRepository.save(newEnroll);
        System.out.println("Student with id: " + studentId + "enrolled in course id: " + courseId);
    }

    public void listAllEnrollments() {
        List<Enrollment> enrollments = enrollmentRepository.getAll();
        if (enrollments.isEmpty())
            System.out.println("No enrollments yet.");
        else
            enrollments.forEach(System.out::println);
    }

    public void findEnrollmentById(Long id) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        if (enrollment.isPresent()) {
            System.out.println("Enrollment found: " + enrollment.get());
        } else {
            System.out.println("Enrollment with id " + id + " not found.");
        }
    }

    public void listEnrollmentsByStudent(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        if (student.isEmpty()) {
            System.out.println("Student with id " + studentId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentRepository.getAll();
        List<Enrollment> studentEnrollments = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .toList();

        if (studentEnrollments.isEmpty()) {
            System.out.println("No enrollments found for student: " + student.get().getName());
        } else {
            System.out.println("Enrollments for " + student.get().getName() + ":");
            studentEnrollments.forEach(System.out::println);
        }
    }

    public void listEnrollmentsByCourse(Long courseId) {
        Optional<Course> course = courseRepository.findById(courseId);
        if (course.isEmpty()) {
            System.out.println("Course with id " + courseId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentRepository.getAll();
        List<Enrollment> courseEnrollments = enrollments.stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .toList();

        if (courseEnrollments.isEmpty()) {
            System.out.println("No enrollments found for course: " + course.get().getName());
        } else {
            System.out.println("Enrollments for " + course.get().getName() + ":");
            courseEnrollments.forEach(System.out::println);
        }
    }

    public void unenrollStudentFromCourse(Long studentId, Long courseId) {
        List<Enrollment> enrollments = enrollmentRepository.getAll();
        Optional<Enrollment> enrollment = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId))
                .findFirst();

        if (enrollment.isEmpty()) {
            System.out.println("No enrollment found for student " + studentId + " in course " + courseId);
            return;
        }

        enrollmentRepository.delete(enrollment.get().getId());
        System.out.println("Student unenrolled from course successfully.");
    }

    public void deleteEnrollment(Long id) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        if (enrollment.isEmpty()) {
            System.out.println("Enrollment with id " + id + " not found.");
            return;
        }
        enrollmentRepository.delete(id);
        System.out.println("Enrollment with id " + id + " deleted successfully.");
    }

}
