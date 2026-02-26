package com.example.month1.services;

import com.example.month1.repositories.CourseRepository;
import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.ProfessorRepository;
import com.example.month1.repositories.TestResultRepository;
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
        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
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

        Course course = existing.get();
        course.setName(name);
        course.setCreditHours(creditHours);
        course.setProfessorId(professorId);
        return repository.save(course);
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> course = repository.findById(id);
        if (course.isEmpty()) return false;

        // Cascade: remove all enrollments and their test results for this course
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(id);
        for (Enrollment enrollment : enrollments) {
            List<TestResult> results = testResultRepository.findByEnrollmentId(enrollment.getId());
            results.forEach(r -> testResultRepository.deleteById(r.getId()));
            enrollmentRepository.deleteById(enrollment.getId());
        }

        repository.deleteById(id);
        return true;
    }

}
