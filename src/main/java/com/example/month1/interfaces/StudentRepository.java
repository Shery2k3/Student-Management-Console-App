package com.example.month1.interfaces;

import com.example.month1.models.Student;

import java.util.List;
import java.util.Optional;

// General structure any student DB implementing it will have

public interface StudentRepository {
    void save(Student student);
    Optional<Student> findById(Long id);
    List<Student> getAll();
    void delete(Long id);
    Student update(Long id, String name, String email);
}
