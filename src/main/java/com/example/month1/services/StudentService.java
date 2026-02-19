package com.example.month1.services;

import com.example.month1.interfaces.StudentRepository;
import com.example.month1.models.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student registerStudent(String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Invalid email format.");

        Student newStudent = new Student(null, name, email);
        repository.save(newStudent);
        return newStudent;
    }

    public List<Student> getAllStudents() {
        return repository.getAll();
    }

    public Optional<Student> findStudentById(Long id) {
        return repository.findById(id);
    }

    public Student updateStudent(Long id, String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Invalid email format.");

        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        return repository.update(id, name, email);
    }

    public boolean deleteStudent(Long id) {
        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) return false;

        repository.delete(id);
        return true;
    }
}
