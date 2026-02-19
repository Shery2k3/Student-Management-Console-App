package com.example.month1.services;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.ProfessorRepository;
import com.example.month1.interfaces.StudentRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Professor;
import com.example.month1.models.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProfessorService {
    private final ProfessorRepository repository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;

    public ProfessorService(ProfessorRepository repository, CourseRepository courseRepository,
                            EnrollmentRepository enrollmentRepository, StudentRepository studentRepository) {
        this.repository = repository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
    }

    // --- CRUD ---

    public Professor registerProfessor(String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Email is not valid.");

        Professor newProf = new Professor(null, name, email);
        repository.save(newProf);
        return newProf;
    }

    public List<Professor> getAllProfessors() {
        return repository.getAll();
    }

    public Optional<Professor> findProfessorById(Long id) {
        return repository.findById(id);
    }

    public Professor updateProfessor(Long id, String name, String email) {
        if (!email.contains("@")) throw new IllegalArgumentException("Email is not valid.");

        Optional<Professor> existing = repository.findById(id);
        if (existing.isEmpty()) return null;

        return repository.update(id, name, email);
    }

    public boolean deleteProfessor(Long id) {
        Optional<Professor> existing = repository.findById(id);
        if (existing.isEmpty()) return false;

        // Cascade: unassign this professor from all their courses
        List<Course> assignedCourses = getCoursesByProfessor(id);
        for (Course course : assignedCourses) {
            courseRepository.update(course.getId(), course.getName(), course.getCreditHours(), null);
        }

        repository.delete(id);
        return true;
    }

    // --- Extended functionality ---

    /**
     * Get all courses taught by a specific professor.
     */
    public List<Course> getCoursesByProfessor(Long professorId) {
        return courseRepository.getAll().stream()
                .filter(c -> professorId.equals(c.getProfessorId()))
                .collect(Collectors.toList());
    }

    /**
     * Get all distinct students enrolled in any course taught by this professor.
     */
    public List<Student> getStudentsByProfessor(Long professorId) {
        List<Course> courses = getCoursesByProfessor(professorId);
        List<Long> courseIds = courses.stream().map(Course::getId).toList();

        List<Enrollment> enrollments = enrollmentRepository.getAll().stream()
                .filter(e -> courseIds.contains(e.getCourseId()))
                .toList();

        // Deduplicate student IDs
        List<Long> studentIds = enrollments.stream()
                .map(Enrollment::getStudentId)
                .distinct()
                .toList();

        List<Student> students = new ArrayList<>();
        for (Long sid : studentIds) {
            studentRepository.findById(sid).ifPresent(students::add);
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
    public Course assignProfessorToCourse(Long professorId, Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) return null;

        Optional<Professor> profOpt = repository.findById(professorId);
        if (profOpt.isEmpty()) return null;

        Course course = courseOpt.get();
        return courseRepository.update(courseId, course.getName(), course.getCreditHours(), professorId);
    }

    /**
     * Unassign a professor from a course (sets professorId to null).
     */
    public Course unassignProfessorFromCourse(Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) return null;

        Course course = courseOpt.get();
        return courseRepository.update(courseId, course.getName(), course.getCreditHours(), null);
    }

}
