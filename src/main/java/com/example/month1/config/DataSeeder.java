package com.example.month1.config;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.ProfessorRepository;
import com.example.month1.interfaces.StudentRepository;
import com.example.month1.interfaces.TestResultRepository;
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
            System.out.println("\n=== Seeding Initial Data ===");
            
            // Seed Students
            Student student1 = new Student(null, "Alice Johnson", "alice.johnson@university.edu");
            Student student2 = new Student(null, "Bob Smith", "bob.smith@university.edu");
            Student student3 = new Student(null, "Charlie Davis", "charlie.davis@university.edu");
            Student student4 = new Student(null, "Diana Martinez", "diana.martinez@university.edu");
            Student student5 = new Student(null, "Ethan Brown", "ethan.brown@university.edu");
            
            studentRepository.save(student1);
            studentRepository.save(student2);
            studentRepository.save(student3);
            studentRepository.save(student4);
            studentRepository.save(student5);
            
            System.out.println("Created 5 students");
            
            // Seed Professors
            Professor prof1 = new Professor(null, "Dr. Sarah Williams", "s.williams@university.edu");
            Professor prof2 = new Professor(null, "Dr. James Chen", "j.chen@university.edu");
            Professor prof3 = new Professor(null, "Dr. Maria Garcia", "m.garcia@university.edu");
            
            professorRepository.save(prof1);
            professorRepository.save(prof2);
            professorRepository.save(prof3);
            
            System.out.println("Created 3 professors");
            
            // Seed Courses (with professor assignments)
            Course course1 = new Course(null, "Introduction to Programming", 3, prof1.getId());
            Course course2 = new Course(null, "Data Structures & Algorithms", 4, prof1.getId());
            Course course3 = new Course(null, "Database Management Systems", 3, prof2.getId());
            Course course4 = new Course(null, "Web Development", 3, prof3.getId());
            Course course5 = new Course(null, "Software Engineering", 4, prof2.getId());
            
            courseRepository.save(course1);
            courseRepository.save(course2);
            courseRepository.save(course3);
            courseRepository.save(course4);
            courseRepository.save(course5);
            
            System.out.println("✓ Created 5 courses");
            
            // Seed some Enrollments
            Enrollment enrollment1 = new Enrollment(null, student1.getId(), course1.getId());
            Enrollment enrollment2 = new Enrollment(null, student1.getId(), course2.getId());
            Enrollment enrollment3 = new Enrollment(null, student2.getId(), course1.getId());
            Enrollment enrollment4 = new Enrollment(null, student2.getId(), course3.getId());
            Enrollment enrollment5 = new Enrollment(null, student3.getId(), course2.getId());
            Enrollment enrollment6 = new Enrollment(null, student4.getId(), course4.getId());
            Enrollment enrollment7 = new Enrollment(null, student5.getId(), course5.getId());
            
            enrollmentRepository.save(enrollment1);
            enrollmentRepository.save(enrollment2);
            enrollmentRepository.save(enrollment3);
            enrollmentRepository.save(enrollment4);
            enrollmentRepository.save(enrollment5);
            enrollmentRepository.save(enrollment6);
            enrollmentRepository.save(enrollment7);
            
            System.out.println("Created 7 enrollments");
            
            // Seed Test Results
            // Alice's Intro to Programming (enrollment1) - Multiple tests
            TestResult test1 = new TestResult(null, enrollment1.getId(), "Midterm Exam", 85, 100);
            TestResult test2 = new TestResult(null, enrollment1.getId(), "Final Exam", 92, 100);
            TestResult test3 = new TestResult(null, enrollment1.getId(), "Quizzes", 88, 100);
            TestResult test4 = new TestResult(null, enrollment1.getId(), "Assignments", 95, 100);
            
            // Alice's Data Structures (enrollment2) - Multiple tests
            TestResult test5 = new TestResult(null, enrollment2.getId(), "Midterm Exam", 90, 100);
            TestResult test6 = new TestResult(null, enrollment2.getId(), "Final Exam", 88, 100);
            TestResult test7 = new TestResult(null, enrollment2.getId(), "Programming Projects", 93, 100);
            
            // Bob's Intro to Programming (enrollment3) - Partial completion
            TestResult test8 = new TestResult(null, enrollment3.getId(), "Midterm Exam", 78, 100);
            TestResult test9 = new TestResult(null, enrollment3.getId(), "Quizzes", 82, 100);
            
            // Bob's Database Systems (enrollment4) - Multiple tests
            TestResult test10 = new TestResult(null, enrollment4.getId(), "Midterm Exam", 75, 100);
            TestResult test11 = new TestResult(null, enrollment4.getId(), "Final Exam", 85, 100);
            TestResult test12 = new TestResult(null, enrollment4.getId(), "SQL Projects", 90, 100);
            
            // Charlie's Data Structures (enrollment5) - One test only
            TestResult test13 = new TestResult(null, enrollment5.getId(), "Midterm Exam", 92, 100);
            
            testResultRepository.save(test1);
            testResultRepository.save(test2);
            testResultRepository.save(test3);
            testResultRepository.save(test4);
            testResultRepository.save(test5);
            testResultRepository.save(test6);
            testResultRepository.save(test7);
            testResultRepository.save(test8);
            testResultRepository.save(test9);
            testResultRepository.save(test10);
            testResultRepository.save(test11);
            testResultRepository.save(test12);
            testResultRepository.save(test13);
            
            System.out.println("Created 13 test results");
            System.out.println("=== Data Seeding Complete ===\n");
        };
    }
}