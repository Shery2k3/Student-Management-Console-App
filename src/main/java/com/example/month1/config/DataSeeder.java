package com.example.month1.config;

import com.example.month1.interfaces.CourseRepository;
import com.example.month1.interfaces.EnrollmentRepository;
import com.example.month1.interfaces.StudentRepository;
import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Student;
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
            EnrollmentRepository enrollmentRepository) {
        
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
            
            System.out.println("✓ Created 5 students");
            
            // Seed Courses
            Course course1 = new Course(null, "Introduction to Programming", 3);
            Course course2 = new Course(null, "Data Structures & Algorithms", 4);
            Course course3 = new Course(null, "Database Management Systems", 3);
            Course course4 = new Course(null, "Web Development", 3);
            Course course5 = new Course(null, "Software Engineering", 4);
            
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
            
            System.out.println("✓ Created 7 enrollments");
            System.out.println("=== Data Seeding Complete ===\n");
        };
    }
}