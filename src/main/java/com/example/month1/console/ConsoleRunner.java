package com.example.month1.console;

import com.example.month1.services.CourseService;
import com.example.month1.services.EnrollmentService;
import com.example.month1.services.StudentService;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleRunner implements CommandLineRunner {
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final Scanner scanner;

    public ConsoleRunner(StudentService service, StudentService studentService, CourseService courseService, EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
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

                default:
                    System.out.println("Invalid option. ");
            }

        }
    }

    private void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Student Management.");
        System.out.println("2. Course Management.");
        System.out.println("3. Enrollments");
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
                    int creditHours = scanner.nextInt();
                    courseService.addCourse(name, creditHours);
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
                    courseService.updateCourse(updateId, newName, newCreditHours);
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
            System.out.println("1. Enroll Student in a Course.");
            System.out.println("2. List All Enrollments.");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    System.out.print("Enter Student ID: ");
                    Long studentId = Long.parseLong(scanner.nextLine());
                    System.out.print("Enter course ID: ");
                    Long courseId = Long.parseLong(scanner.nextLine());
                    enrollmentService.enrollStudentInCourse(studentId, courseId);
                    break;
                case "2":
                    enrollmentService.listAllEnrollments();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
