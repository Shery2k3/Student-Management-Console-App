package com.example.month1.repositories;

import com.example.month1.interfaces.StudentRepository;
import com.example.month1.models.Student;
import org.springframework.stereotype.Repository;

import java.util.*;

// Bean with current in-memory implementation of the Student Repository
@Repository
public class InMemStudentRepository implements StudentRepository {
    private final Map<Long, Student> store = new HashMap<>();
    private Long currentId = 1L;

    @Override
    public void save(Student student) {
        if (student.getId() == null) {
            student.setId(currentId++);
        }
        store.put(student.getId(), student);
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Student> getAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }

    @Override
    public Student update(Long id, String name, String email) {
        Student student = new Student(id, name, email);
        store.put(id, student);
        return student;
    }
}