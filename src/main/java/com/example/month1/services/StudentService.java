package com.example.month1.services;

import com.example.month1.repositories.StudentRepository;
import com.example.month1.models.Student;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final Validator validator;

    public StudentService(StudentRepository repository, Validator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional
    public Student registerStudent(String name, String email) {
        Student newStudent = new Student(null, name, email);
        validate(newStudent);
        return repository.save(newStudent);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Optional<Student> findStudentById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Student updateStudent(Long id, String name, String email) {
        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        Student student = existing.get();
        student.setName(name);
        student.setEmail(email);
        validate(student);
        return repository.save(student);
    }

    @Transactional
    public boolean deleteStudent(Long id) {
        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) return false;

        // JPA cascade handles deletion of enrollments and their test results automatically
        repository.delete(existing.get());
        return true;
    }

    private void validate(Student student) {
        Set<ConstraintViolation<Student>> violations = validator.validate(student);
        if (!violations.isEmpty()) {
            String message = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException(message);
        }
    }
}
