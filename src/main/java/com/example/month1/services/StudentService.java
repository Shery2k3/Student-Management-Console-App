package com.example.month1.services;

import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.StudentRepository;
import com.example.month1.repositories.TestResultRepository;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
import com.example.month1.models.TestResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final EnrollmentRepository enrollmentRepository;
    private final TestResultRepository testResultRepository;

    public StudentService(StudentRepository repository, EnrollmentRepository enrollmentRepository,
                          TestResultRepository testResultRepository) {
        this.repository = repository;
        this.enrollmentRepository = enrollmentRepository;
        this.testResultRepository = testResultRepository;
    }

    public Student registerStudent(String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Invalid email format.");

        Student newStudent = new Student(null, name, email);
        return repository.save(newStudent);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Optional<Student> findStudentById(Long id) {
        return repository.findById(id);
    }

    public Student updateStudent(Long id, String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Invalid email format.");

        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        Student student = existing.get();
        student.setName(name);
        student.setEmail(email);
        return repository.save(student);
    }

    public boolean deleteStudent(Long id) {
        Optional<Student> existing = repository.findById(id);
        if (existing.isEmpty()) return false;

        // Cascade: remove all enrollments and their test results for this student
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(id);
        for (Enrollment enrollment : enrollments) {
            List<TestResult> results = testResultRepository.findByEnrollmentId(enrollment.getId());
            results.forEach(r -> testResultRepository.deleteById(r.getId()));
            enrollmentRepository.deleteById(enrollment.getId());
        }

        repository.deleteById(id);
        return true;
    }
}
