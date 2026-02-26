package com.example.month1.services;

import com.example.month1.repositories.ProfessorRepository;
import com.example.month1.repositories.CourseRepository;
import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Professor;
import com.example.month1.models.Student;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProfessorService {
    private final ProfessorRepository repository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final Validator validator;

    public ProfessorService(ProfessorRepository repository, CourseRepository courseRepository,
                            EnrollmentRepository enrollmentRepository, Validator validator) {
        this.repository = repository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.validator = validator;
    }

    @Transactional
    public Professor registerProfessor(String name, String email) {
        Professor newProf = new Professor(null, name, email);
        validate(newProf);
        return repository.save(newProf);
    }

    public List<Professor> getAllProfessors() {
        return repository.findAll();
    }

    public Optional<Professor> findProfessorById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Professor updateProfessor(Long id, String name, String email) {
        Optional<Professor> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        Professor professor = existing.get();
        professor.setName(name);
        professor.setEmail(email);
        validate(professor);
        return repository.save(professor);
    }

    @Transactional
    public boolean deleteProfessor(Long id) {
        Optional<Professor> existing = repository.findById(id);
        if (existing.isEmpty()) return false;

        // Unassign this professor from all their courses before deleting
        List<Course> assignedCourses = courseRepository.findByProfessor(existing.get());
        for (Course course : assignedCourses) {
            course.setProfessor(null);
            courseRepository.save(course);
        }

        repository.deleteById(id);
        return true;
    }

    /**
     * Get all courses taught by a specific professor.
     */
    public List<Course> getCoursesByProfessor(Long professorId) {
        Optional<Professor> professor = repository.findById(professorId);
        return professor.map(courseRepository::findByProfessor).orElse(List.of());
    }

    /**
     * Get all distinct students enrolled in any course taught by this professor.
     */
    public List<Student> getStudentsByProfessor(Long professorId) {
        List<Course> courses = getCoursesByProfessor(professorId);

        List<Student> students = new ArrayList<>();
        List<Long> seenStudentIds = new ArrayList<>();

        for (Course course : courses) {
            List<Enrollment> enrollments = enrollmentRepository.findByCourseId(course.getId());
            for (Enrollment enrollment : enrollments) {
                Student student = enrollment.getStudent();
                if (!seenStudentIds.contains(student.getId())) {
                    seenStudentIds.add(student.getId());
                    students.add(student);
                }
            }
        }
        return students;
    }

    /**
     * Get total credit hours (workload) a professor is teaching.
     */
    public int getProfessorWorkload(Long professorId) {
        return getCoursesByProfessor(professorId).stream()
                .mapToInt(Course::getCreditHours)
                .sum();
    }

    /**
     * Assign a professor to a course. Returns the updated course, or null if not found.
     */
    @Transactional
    public Course assignProfessorToCourse(Long professorId, Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) return null;

        Optional<Professor> profOpt = repository.findById(professorId);
        if (profOpt.isEmpty()) return null;

        Course course = courseOpt.get();
        course.setProfessor(profOpt.get());
        return courseRepository.save(course);
    }

    /**
     * Unassign a professor from a course (sets professor to null).
     */
    @Transactional
    public Course unassignProfessorFromCourse(Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) return null;

        Course course = courseOpt.get();
        course.setProfessor(null);
        return courseRepository.save(course);
    }

    private void validate(Professor professor) {
        Set<ConstraintViolation<Professor>> violations = validator.validate(professor);
        if (!violations.isEmpty()) {
            String message = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException(message);
        }
    }
}
