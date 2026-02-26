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
            Student student1 = studentRepository.save(new Student(null, "Shahryar Khan", "shahryar.khan@karachiuniversity.edu"));
            Student student2 = studentRepository.save(new Student(null, "Arsal Naeem", "arsal.naeem@karachiuniversity.edu"));
            Student student3 = studentRepository.save(new Student(null, "Abdul Wasay", "abdul.wasay@karachiuniversity.edu"));
            Student student4 = studentRepository.save(new Student(null, "Hasnain Zaidi", "hasnain.zaidi@karachiuniversity.edu"));
            Student student5 = studentRepository.save(new Student(null, "Arham Javed", "arham.javed@karachiuniversity.edu"));

            System.out.println("Created 5 students");
            
            // Seed Professors
            Professor prof1 = professorRepository.save(new Professor(null, "Badar Sami", "badar.sami@karachiuniversity.edu"));
            Professor prof2 = professorRepository.save(new Professor(null, "Hussain Saleem", "hussain.saleem@karachiuniversity.edu"));
            Professor prof3 = professorRepository.save(new Professor(null, "Mukesh Kumar Rathi", "m.kumar@karachiuniversity.edu"));

            System.out.println("Created 3 professors");
            
            // Seed Courses (with professor entity references)
            Course course1 = courseRepository.save(new Course(null, "Introduction to Computer Science", 3, prof1));
            Course course2 = courseRepository.save(new Course(null, "Data Structures & Algorithms", 4, prof1));
            Course course3 = courseRepository.save(new Course(null, "Computer Logic Design", 3, prof2));
            Course course4 = courseRepository.save(new Course(null, "Object Oriented Concepts", 3, prof3));
            Course course5 = courseRepository.save(new Course(null, "Operating System", 4, prof3));

            System.out.println("Created 5 courses");
            
            // Seed some Enrollments (with entity references)
            Enrollment enrollment1 = enrollmentRepository.save(new Enrollment(null, student1, course1));
            Enrollment enrollment2 = enrollmentRepository.save(new Enrollment(null, student1, course2));
            Enrollment enrollment3 = enrollmentRepository.save(new Enrollment(null, student2, course1));
            Enrollment enrollment4 = enrollmentRepository.save(new Enrollment(null, student2, course3));
            Enrollment enrollment5 = enrollmentRepository.save(new Enrollment(null, student3, course2));
            Enrollment enrollment6 = enrollmentRepository.save(new Enrollment(null, student4, course4));
            Enrollment enrollment7 = enrollmentRepository.save(new Enrollment(null, student5, course5));

            System.out.println("Created 7 enrollments");

            // set attendance percentages
            enrollment1.setAttendancePercentage(92.0);
            enrollment2.setAttendancePercentage(88.5);
            enrollment3.setAttendancePercentage(78.0);
            enrollment4.setAttendancePercentage(95.0);
            enrollment5.setAttendancePercentage(60.0); // below 75% - will cause a fail
            enrollment6.setAttendancePercentage(82.0);
            // enrollment7 left as null - "not recorded"
            enrollmentRepository.save(enrollment1);
            enrollmentRepository.save(enrollment2);
            enrollmentRepository.save(enrollment3);
            enrollmentRepository.save(enrollment4);
            enrollmentRepository.save(enrollment5);
            enrollmentRepository.save(enrollment6);

            System.out.println("Set attendance percentages for enrollments");

            // Seed Test Results (with enrollment entity references)
            // Alice's Intro to Programming (enrollment1) - Multiple tests
            testResultRepository.save(new TestResult(null, enrollment1, "Midterm Exam", 85, 100));
            testResultRepository.save(new TestResult(null, enrollment1, "Final Exam", 92, 100));
            testResultRepository.save(new TestResult(null, enrollment1, "Quizzes", 88, 100));
            testResultRepository.save(new TestResult(null, enrollment1, "Assignments", 95, 100));

            // Alice's Data Structures (enrollment2) - Multiple tests
            testResultRepository.save(new TestResult(null, enrollment2, "Midterm Exam", 90, 100));
            testResultRepository.save(new TestResult(null, enrollment2, "Final Exam", 88, 100));
            testResultRepository.save(new TestResult(null, enrollment2, "Programming Projects", 93, 100));

            // Bob's Intro to Programming (enrollment3) - Partial completion
            testResultRepository.save(new TestResult(null, enrollment3, "Midterm Exam", 78, 100));
            testResultRepository.save(new TestResult(null, enrollment3, "Quizzes", 82, 100));

            // Bob's Database Systems (enrollment4) - Multiple tests
            testResultRepository.save(new TestResult(null, enrollment4, "Midterm Exam", 75, 100));
            testResultRepository.save(new TestResult(null, enrollment4, "Final Exam", 85, 100));
            testResultRepository.save(new TestResult(null, enrollment4, "SQL Projects", 90, 100));

            // Charlie's Data Structures (enrollment5) - One test only
            testResultRepository.save(new TestResult(null, enrollment5, "Midterm Exam", 92, 100));

            System.out.println("Created 13 test results");
            System.out.println("=== Data Seeding Complete ===\n");
        };
    }
}