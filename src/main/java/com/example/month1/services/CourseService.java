package com.example.month1.services;

import com.example.month1.repositories.CourseRepository;
import com.example.month1.repositories.ProfessorRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Professor;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository repository;
    private final ProfessorRepository professorRepository;
    private final Validator validator;

    public CourseService(CourseRepository repository, ProfessorRepository professorRepository, Validator validator) {
        this.repository = repository;
        this.professorRepository = professorRepository;
        this.validator = validator;
    }

    @Transactional
    public Course addCourse(String name, int creditHours, Long professorId) {
        Professor professor = null;
        if (professorId != null) {
            professor = professorRepository.findById(professorId)
                    .orElseThrow(() -> new IllegalArgumentException("Professor with id " + professorId + " does not exist."));
        }

        Course course = new Course(null, name, creditHours, professor);
        validate(course);
        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAllWithProfessor();
    }

    public Optional<Course> findCourseById(Long id) {
        return repository.findByIdWithProfessor(id);
    }

    @Transactional
    public Course updateCourse(Long id, String name, int creditHours, Long professorId) {
        Optional<Course> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        Professor professor = null;
        if (professorId != null) {
            professor = professorRepository.findById(professorId)
                    .orElseThrow(() -> new IllegalArgumentException("Professor with id " + professorId + " does not exist."));
        }

        Course course = existing.get();
        course.setName(name);
        course.setCreditHours(creditHours);
        course.setProfessor(professor);
        validate(course);
        return repository.save(course);
    }

    @Transactional
    public boolean deleteCourse(Long id) {
        Optional<Course> course = repository.findById(id);
        if (course.isEmpty()) return false;

        // JPA cascade delete here
        repository.delete(course.get());
        return true;
    }

    private void validate(Course course) {
        Set<ConstraintViolation<Course>> violations = validator.validate(course);
        if (!violations.isEmpty()) {
            String message = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException(message);
        }
    }
}
