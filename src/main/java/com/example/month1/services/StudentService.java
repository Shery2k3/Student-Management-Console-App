package com.example.month1.services;

import com.example.month1.interfaces.StudentRepository;
import com.example.month1.models.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// FIXME: The services should verify beforehand if the student is valid and exists.

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void registerStudent (String name, String email) {
        if (!email.contains("@")) {
            System.out.println("Invalid email format");
            return;
        }
        Student newStudent = new Student(null, name, email);
        repository.save(newStudent);
        System.out.println("New student created with id: " + newStudent.getId());

    }

    public void listAllStudents() {
        List<Student> students = repository.getAll();
        if (students.isEmpty())
            System.out.println("No students found.");
        else
            students.forEach(System.out::println);
    }

    public void findStudentById(Long id) {
        Optional<Student> student = repository.findById(id);
        if (student.isPresent()) {
            System.out.println("Student found: " + student.get());
        } else {
            System.out.println("Student with id " + id + " not found.");
        }
    }

    public void updateStudent(Long id, String name, String email) {
        Optional<Student> existingStudent = repository.findById(id);
        if (existingStudent.isEmpty()) {
            System.out.println("Student with id " + id + "not found.");
            return;
        }

        if (!email.contains("@")) {
            System.out.println("Invalid email format.");
            return;
        }

        Student student = existingStudent.get();

        Student updated = repository.update(id, name, email);
        System.out.println("Updated student: " + updated);
        return;

    }

    public void deleteStudent(Long id) {
        Optional<Student> existingStudent = repository.findById(id);

        if (existingStudent.isEmpty()) {
            System.out.println("Student with id " + id + " not found.");
            return;
        }

        repository.delete(id);
        System.out.println("Student with id " + id + " deleted.");
        return;
    }
}
