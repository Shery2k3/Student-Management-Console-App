package com.example.month1.services;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.ProfessorRepository;
import com.example.month1.interfaces.TestResultRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository repository;
    private final EnrollmentRepository enrollmentRepository;
    private final TestResultRepository testResultRepository;
    private final ProfessorRepository professorRepository;

    public CourseService(CourseRepository repository, EnrollmentRepository enrollmentRepository,
                         TestResultRepository testResultRepository, ProfessorRepository professorRepository) {
        this.repository = repository;
        this.enrollmentRepository = enrollmentRepository;
        this.testResultRepository = testResultRepository;
        this.professorRepository = professorRepository;
    }

    public Course addCourse(String name, int creditHours, Long professorId) {
        if (creditHours <= 0) throw new IllegalArgumentException("Credit hours must be positive.");
        if (professorId != null && professorRepository.findById(professorId).isEmpty())
            throw new IllegalArgumentException("Professor with id " + professorId + " does not exist.");

        Course course = new Course(null, name, creditHours, professorId);
        repository.save(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return repository.getAll();
    }

    public Optional<Course> findCourseById(Long id) {
        return repository.findById(id);
    }

    public Course updateCourse(Long id, String name, int creditHours, Long professorId) {
        Optional<Course> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        if (creditHours <= 0) throw new IllegalArgumentException("Credit hours must be positive.");
        if (professorId != null && professorRepository.findById(professorId).isEmpty())
            throw new IllegalArgumentException("Professor with id " + professorId + " does not exist.");

        return repository.update(id, name, creditHours, professorId);
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> course = repository.findById(id);
        if (course.isEmpty()) return false;

        // Cascade: remove all enrollments and their test results for this course
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(id);
        for (Enrollment enrollment : enrollments) {
            List<TestResult> results = testResultRepository.findByEnrollmentId(enrollment.getId());
            results.forEach(r -> testResultRepository.delete(r.getId()));
            enrollmentRepository.delete(enrollment.getId());
        }

        repository.delete(id);
        return true;
    }

}
