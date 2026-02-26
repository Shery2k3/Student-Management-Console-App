package com.example.month1.config;

import com.example.month1.repositories.CourseRepository;
import com.example.month1.repositories.EnrollmentRepository;
import com.example.month1.repositories.ProfessorRepository;
import com.example.month1.repositories.StudentRepository;
import com.example.month1.repositories.TestResultRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Professor;
import com.example.month1.models.Student;
import com.example.month1.models.TestResult;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
public class DataSeeder {

    @Bean
    @Order(1) // Runs before ConsoleRunner
    CommandLineRunner seedData(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository,
            TestResultRepository testResultRepository,
            ProfessorRepository professorRepository) {
        
        return args -> {
            // Only seed if the database is empty (avoid duplicates on restart)
            if (studentRepository.count() > 0) {
                System.out.println("\n=== Database already has data, skipping seed ===\n");
                return;
            }

            System.out.println("\n=== Seeding Initial Data ===");
            
            // Seed Students
            Student student1 = studentRepository.save(new Student(null, "Alice Johnson", "alice.johnson@university.edu"));
            Student student2 = studentRepository.save(new Student(null, "Bob Smith", "bob.smith@university.edu"));
            Student student3 = studentRepository.save(new Student(null, "Charlie Davis", "charlie.davis@university.edu"));
            Student student4 = studentRepository.save(new Student(null, "Diana Martinez", "diana.martinez@university.edu"));
            Student student5 = studentRepository.save(new Student(null, "Ethan Brown", "ethan.brown@university.edu"));

            System.out.println("Created 5 students");
            
            // Seed Professors
            Professor prof1 = professorRepository.save(new Professor(null, "Dr. Sarah Williams", "s.williams@university.edu"));
            Professor prof2 = professorRepository.save(new Professor(null, "Dr. James Chen", "j.chen@university.edu"));
            Professor prof3 = professorRepository.save(new Professor(null, "Dr. Maria Garcia", "m.garcia@university.edu"));

            System.out.println("Created 3 professors");
            
            // Seed Courses (with professor assignments)
            Course course1 = courseRepository.save(new Course(null, "Introduction to Programming", 3, prof1.getId()));
            Course course2 = courseRepository.save(new Course(null, "Data Structures & Algorithms", 4, prof1.getId()));
            Course course3 = courseRepository.save(new Course(null, "Database Management Systems", 3, prof2.getId()));
            Course course4 = courseRepository.save(new Course(null, "Web Development", 3, prof3.getId()));
            Course course5 = courseRepository.save(new Course(null, "Software Engineering", 4, prof2.getId()));

            System.out.println("Created 5 courses");
            
            // Seed some Enrollments
            Enrollment enrollment1 = enrollmentRepository.save(new Enrollment(null, student1.getId(), course1.getId()));
            Enrollment enrollment2 = enrollmentRepository.save(new Enrollment(null, student1.getId(), course2.getId()));
            Enrollment enrollment3 = enrollmentRepository.save(new Enrollment(null, student2.getId(), course1.getId()));
            Enrollment enrollment4 = enrollmentRepository.save(new Enrollment(null, student2.getId(), course3.getId()));
            Enrollment enrollment5 = enrollmentRepository.save(new Enrollment(null, student3.getId(), course2.getId()));
            Enrollment enrollment6 = enrollmentRepository.save(new Enrollment(null, student4.getId(), course4.getId()));
            Enrollment enrollment7 = enrollmentRepository.save(new Enrollment(null, student5.getId(), course5.getId()));

            System.out.println("Created 7 enrollments");
            
            // Seed Test Results
            // Alice's Intro to Programming (enrollment1) - Multiple tests
            testResultRepository.save(new TestResult(null, enrollment1.getId(), "Midterm Exam", 85, 100));
            testResultRepository.save(new TestResult(null, enrollment1.getId(), "Final Exam", 92, 100));
            testResultRepository.save(new TestResult(null, enrollment1.getId(), "Quizzes", 88, 100));
            testResultRepository.save(new TestResult(null, enrollment1.getId(), "Assignments", 95, 100));

            // Alice's Data Structures (enrollment2) - Multiple tests
            testResultRepository.save(new TestResult(null, enrollment2.getId(), "Midterm Exam", 90, 100));
            testResultRepository.save(new TestResult(null, enrollment2.getId(), "Final Exam", 88, 100));
            testResultRepository.save(new TestResult(null, enrollment2.getId(), "Programming Projects", 93, 100));

            // Bob's Intro to Programming (enrollment3) - Partial completion
            testResultRepository.save(new TestResult(null, enrollment3.getId(), "Midterm Exam", 78, 100));
            testResultRepository.save(new TestResult(null, enrollment3.getId(), "Quizzes", 82, 100));

            // Bob's Database Systems (enrollment4) - Multiple tests
            testResultRepository.save(new TestResult(null, enrollment4.getId(), "Midterm Exam", 75, 100));
            testResultRepository.save(new TestResult(null, enrollment4.getId(), "Final Exam", 85, 100));
            testResultRepository.save(new TestResult(null, enrollment4.getId(), "SQL Projects", 90, 100));

            // Charlie's Data Structures (enrollment5) - One test only
            testResultRepository.save(new TestResult(null, enrollment5.getId(), "Midterm Exam", 92, 100));

            System.out.println("Created 13 test results");
            System.out.println("=== Data Seeding Complete ===\n");
        };
    }
}