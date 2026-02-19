package com.example.month1.console;

import com.example.month1.services.CourseService;
import com.example.month1.services.EnrollmentService;
import com.example.month1.services.GradeCalculationService;
import com.example.month1.services.ProfessorService;
import com.example.month1.services.StudentService;
import com.example.month1.services.TestResultService;
import com.example.month1.models.Professor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@Order(2) // Runs after DataSeeder
public class ConsoleRunner implements CommandLineRunner {
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final TestResultService testResultService;
    private final GradeCalculationService gradeCalculationService;
    private final ProfessorService professorService;
    private final Scanner scanner;

    public ConsoleRunner(StudentService studentService, CourseService courseService, EnrollmentService enrollmentService,
                         TestResultService testResultService, GradeCalculationService gradeCalculationService,
                         ProfessorService professorService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
        this.testResultService = testResultService;
        this.gradeCalculationService = gradeCalculationService;
        this.professorService = professorService;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void run(String @NonNull ... args) throws Exception {
//        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Student Management Console App ===");

        while (true) {
            showMainMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    System.out.println("Exiting...");
                    return;

                case "1":
                    handleStudentManagement();
                    break;

                case "2":
                    handleCourseManagement();
                    break;

                case "3":
                    handleEnrollmentManagement();
                    break;

                case "4":
                    handleGradeManagement();
                    break;

                case "5":
                    handleProfessorManagement();
                    break;

                default:
                    System.out.println("Invalid option. ");
            }

        }
    }

    private void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollments");
        System.out.println("4. Test Results & Grades");
        System.out.println("5. Professor Management");
        System.out.println("0. Exit");
        System.out.println("Select an option");
    }

    private void handleStudentManagement() {
        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Register student");
            System.out.println("2. List all students");
            System.out.println("3. Find Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Back to Main Menu");

//            Scanner scanner = new Scanner(System.in);

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    System.out.print("Enter student's name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student's email: ");
                    String email = scanner.nextLine();
                    studentService.registerStudent(name, email);
                    break;
                case "2":
                    studentService.listAllStudents();
                    break;
                case "3":
                    System.out.print("Enter Student ID: ");
                    Long findId = Long.parseLong(scanner.nextLine());
                    studentService.findStudentById(findId);
                    break;
                case "4":
                    System.out.print("Enter Student ID to update: ");
                    Long updateId = Long.parseLong(scanner.nextLine());
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    studentService.updateStudent(updateId, newName, newEmail);
                    break;
                case "5":
                    System.out.print("Enter Student ID to delete: ");
                    Long deleteId = Long.parseLong(scanner.nextLine());
                    studentService.deleteStudent(deleteId);
                    break;

                default:
                    System.out.println("Invalid option.");

            }
        }
    }

    private void handleCourseManagement() {
        while (true) {
            System.out.println("\n=== COURSE MANAGEMENT ===");
            System.out.println("1. Add course");
            System.out.println("2. List all courses");
            System.out.println("3. Find Course By ID");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    System.out.print("Enter course name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter course's credit hours: ");
                    int creditHours = Integer.parseInt(scanner.nextLine());
                    Long profId = readValidLong("Enter professor ID (0 for none): ");
                    courseService.addCourse(name, creditHours, profId == 0 ? null : profId);
                    break;
                case "2":
                    courseService.listAllCourses();
                    break;
                case "3":
                    System.out.print("Enter course ID: ");
                    Long findId = Long.parseLong(scanner.nextLine());
                    courseService.findCourseById(findId);
                    break;
                case "4":
                    System.out.print("Enter course ID to update: ");
                    Long updateId = Long.parseLong(scanner.nextLine());
                    System.out.print("Enter course name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new credit hours: ");
                    int newCreditHours = Integer.parseInt(scanner.nextLine());
                    Long newProfId = readValidLong("Enter professor ID (0 for none): ");
                    courseService.updateCourse(updateId, newName, newCreditHours, newProfId == 0 ? null : newProfId);
                    break;
                case "5":
                    System.out.print("Enter course ID to delete: ");
                    Long deleteId = Long.parseLong(scanner.nextLine());
                    courseService.deleteCourse(deleteId);
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void handleEnrollmentManagement() {
        while (true) {
            System.out.println("\n=== ENROLLMENT MANAGEMENT ===");
            System.out.println("1. Enroll Student in a Course");
            System.out.println("2. List All Enrollments");
            System.out.println("3. View Student's Enrollments");
            System.out.println("4. View Course's Enrollments");
            System.out.println("5. Unenroll Student from Course");
            System.out.println("6. Find Enrollment by ID");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    enrollStudentInteractive();
                    break;
                case "2":
                    enrollmentService.listAllEnrollments();
                    break;
                case "3":
                    System.out.print("Enter Student ID: ");
                    Long studentId = Long.parseLong(scanner.nextLine());
                    enrollmentService.listEnrollmentsByStudent(studentId);
                    break;
                case "4":
                    System.out.print("Enter Course ID: ");
                    Long courseId = Long.parseLong(scanner.nextLine());
                    enrollmentService.listEnrollmentsByCourse(courseId);
                    break;
                case "5":
                    unenrollStudentInteractive();
                    break;
                case "6":
                    System.out.print("Enter Enrollment ID: ");
                    Long id = Long.parseLong(scanner.nextLine());
                    enrollmentService.findEnrollmentById(id);
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void enrollStudentInteractive() {
        System.out.println("\n--- All the available students ---");
        studentService.listAllStudents();
        
        System.out.print("\nEnter Student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine());
        
        System.out.println("\n--- All the available courses ---");
        courseService.listAllCourses();
        
        System.out.print("\nEnter Course ID: ");
        Long courseId = Long.parseLong(scanner.nextLine());
        
        enrollmentService.enrollStudentInCourse(studentId, courseId);
    }

    private void unenrollStudentInteractive() {
        System.out.print("Enter Student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine());
        
        System.out.println("\n--- This student's current enrollments ---");
        enrollmentService.listEnrollmentsByStudent(studentId);
        
        System.out.print("\nEnter Course ID to unenroll from: ");
        Long courseId = Long.parseLong(scanner.nextLine());
        
        enrollmentService.unenrollStudentFromCourse(studentId, courseId);
    }

    private void handleGradeManagement() {
        while (true) {
            System.out.println("\n=== TEST RESULTS & GRADES ===");
            System.out.println("1. Add Test Result");
            System.out.println("2. View Test Results by Enrollment");
            System.out.println("3. View All Test Results");
            System.out.println("4. View Student's Course Grades");
            System.out.println("5. View Student's Cumulative GPA");
            System.out.println("6. Delete Test Result");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    addTestResultInteractive();
                    break;
                case "2":
                    System.out.print("Enter Enrollment ID: ");
                    Long enrollmentId = Long.parseLong(scanner.nextLine());
                    testResultService.listTestResultsByEnrollment(enrollmentId);
                    gradeCalculationService.displayCourseGrade(enrollmentId);
                    break;
                case "3":
                    testResultService.listAllTestResults();
                    break;
                case "4":
                    viewStudentCourseGrades();
                    break;
                case "5":
                    System.out.print("Enter Student ID: ");
                    Long studentId = Long.parseLong(scanner.nextLine());
                    gradeCalculationService.displayStudentGPA(studentId);
                    break;
                case "6":
                    System.out.print("Enter Test Result ID to delete: ");
                    Long deleteId = Long.parseLong(scanner.nextLine());
                    testResultService.deleteTestResult(deleteId);
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addTestResultInteractive() {
        System.out.println("\n--- All Students ---");
        studentService.listAllStudents();
        
        System.out.print("\nEnter Student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine());
        
        System.out.println("\n--- Student's Enrollments ---");
        enrollmentService.listEnrollmentsByStudent(studentId);
        
        System.out.print("\nEnter Enrollment ID: ");
        Long enrollmentId = Long.parseLong(scanner.nextLine());
        
        System.out.println("\n--- Existing Test Results ---");
        testResultService.listTestResultsByEnrollment(enrollmentId);
        
        System.out.print("\nEnter test name: ");
        String testName = scanner.nextLine();
        
        System.out.print("Enter score earned: ");
        double scoreEarned = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter max score: ");
        double scoreMax = Double.parseDouble(scanner.nextLine());
        
        testResultService.addTestResult(enrollmentId, testName, scoreEarned, scoreMax);
        
        // Show updated course grade
        System.out.println();
        gradeCalculationService.displayCourseGrade(enrollmentId);
    }

    private void viewStudentCourseGrades() {
        System.out.println("\n--- All Students ---");
        studentService.listAllStudents();
        
        System.out.print("\nEnter Student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine());
        
        gradeCalculationService.displayStudentGPA(studentId);
    }

    private void handleProfessorManagement() {
        while (true) {
            System.out.println("\n=== PROFESSOR MANAGEMENT ===");
            System.out.println("1. Register Professor");
            System.out.println("2. List All Professors");
            System.out.println("3. Find Professor By ID");
            System.out.println("4. Update Professor");
            System.out.println("5. Delete Professor");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    System.out.print("Enter professor name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter professor email: ");
                    String email = scanner.nextLine();
                    try {
                        Professor created = professorService.registerProfessor(name, email);
                        System.out.println("Professor registered with id: " + created.getId());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "2":
                    java.util.List<Professor> professors = professorService.getAllProfessors();
                    if (professors.isEmpty()) {
                        System.out.println("No professors found.");
                    } else {
                        professors.forEach(System.out::println);
                    }
                    break;
                case "3":
                    Long findId = readValidLong("Enter Professor ID: ");
                    java.util.Optional<Professor> found = professorService.findProfessorById(findId);
                    if (found.isPresent()) {
                        System.out.println("Professor found: " + found.get());
                    } else {
                        System.out.println("Professor with id " + findId + " not found.");
                    }
                    break;
                case "4":
                    Long updateId = readValidLong("Enter Professor ID to update: ");
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    try {
                        Professor updated = professorService.updateProfessor(updateId, newName, newEmail);
                        if (updated != null) {
                            System.out.println("Updated professor: " + updated);
                        } else {
                            System.out.println("Professor with id " + updateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "5":
                    Long deleteId = readValidLong("Enter Professor ID to delete: ");
                    boolean deleted = professorService.deleteProfessor(deleteId);
                    if (deleted) {
                        System.out.println("Professor with id " + deleteId + " deleted successfully.");
                    } else {
                        System.out.println("Professor with id " + deleteId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private Long readValidLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Need a valid number.");
            }
        }
    }

    private double readValidDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Need a valid decimal number.");
            }
        }
    }
}
