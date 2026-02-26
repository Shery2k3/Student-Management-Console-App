package com.example.month1.console;

import com.example.month1.models.Course;
import com.example.month1.models.Enrollment;
import com.example.month1.models.Professor;
import com.example.month1.models.Student;
import com.example.month1.models.TestResult;
import com.example.month1.services.CourseService;
import com.example.month1.services.EnrollmentService;
import com.example.month1.services.GradeCalculationService;
import com.example.month1.services.ProfessorService;
import com.example.month1.services.StudentService;
import com.example.month1.services.TestResultService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
@Order(2) // Runs after DataSeeder
@RequiredArgsConstructor
public class ConsoleRunner implements CommandLineRunner {
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final TestResultService testResultService;
    private final GradeCalculationService gradeCalculationService;
    private final ProfessorService professorService;
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String @NonNull ... args) throws Exception {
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
                case "6":
                    handleAttendanceManagement();
                    break;
                default:
                    System.out.println("Invalid option.");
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
        System.out.println("6. Attendance Management");
        System.out.println("0. Exit");
        System.out.println("Select an option");
    }

    // ==================== STUDENT MANAGEMENT ====================

    private void handleStudentManagement() {
        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Register Student");
            System.out.println("2. List All Students");
            System.out.println("3. Find Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    System.out.print("Enter student's name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student's email: ");
                    String email = scanner.nextLine();
                    try {
                        Student created = studentService.registerStudent(name, email);
                        System.out.println("New student created with id: " + created.getId());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "2":
                    List<Student> students = studentService.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        students.forEach(System.out::println);
                    }
                    break;
                case "3":
                    Long findId = readValidLong("Enter Student ID: ");
                    Optional<Student> found = studentService.findStudentById(findId);
                    if (found.isPresent()) {
                        System.out.println("Student found: " + found.get());
                    } else {
                        System.out.println("Student with id " + findId + " not found.");
                    }
                    break;
                case "4":
                    Long updateId = readValidLong("Enter Student ID to update: ");
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    try {
                        Student updated = studentService.updateStudent(updateId, newName, newEmail);
                        if (updated != null) {
                            System.out.println("Updated student: " + updated);
                        } else {
                            System.out.println("Student with id " + updateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "5":
                    Long deleteId = readValidLong("Enter Student ID to delete: ");
                    boolean deleted = studentService.deleteStudent(deleteId);
                    if (deleted) {
                        System.out.println("Student with id " + deleteId + " deleted.");
                    } else {
                        System.out.println("Student with id " + deleteId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ==================== COURSE MANAGEMENT ====================

    private void handleCourseManagement() {
        while (true) {
            System.out.println("\n=== COURSE MANAGEMENT ===");
            System.out.println("1. Add Course");
            System.out.println("2. List All Courses");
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
                    String cName = scanner.nextLine();
                    System.out.print("Enter course's credit hours: ");
                    int creditHours = Integer.parseInt(scanner.nextLine());
                    Long profId = readValidLong("Enter professor ID (0 for none): ");
                    try {
                        Course created = courseService.addCourse(cName, creditHours, profId == 0 ? null : profId);
                        System.out.println("Course added with id: " + created.getId());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "2":
                    List<Course> courses = courseService.getAllCourses();
                    if (courses.isEmpty()) {
                        System.out.println("No courses found.");
                    } else {
                        courses.forEach(System.out::println);
                    }
                    break;
                case "3":
                    Long cFindId = readValidLong("Enter course ID: ");
                    Optional<Course> cFound = courseService.findCourseById(cFindId);
                    if (cFound.isPresent()) {
                        System.out.println("Course found: " + cFound.get());
                    } else {
                        System.out.println("Course with id " + cFindId + " not found.");
                    }
                    break;
                case "4":
                    Long cUpdateId = readValidLong("Enter course ID to update: ");
                    System.out.print("Enter course name: ");
                    String cNewName = scanner.nextLine();
                    System.out.print("Enter new credit hours: ");
                    int newCreditHours = Integer.parseInt(scanner.nextLine());
                    Long newProfId = readValidLong("Enter professor ID (0 for none): ");
                    try {
                        Course updated = courseService.updateCourse(cUpdateId, cNewName, newCreditHours, newProfId == 0 ? null : newProfId);
                        if (updated != null) {
                            System.out.println("Updated course: " + updated);
                        } else {
                            System.out.println("Course with id " + cUpdateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "5":
                    Long cDeleteId = readValidLong("Enter course ID to delete: ");
                    boolean cDeleted = courseService.deleteCourse(cDeleteId);
                    if (cDeleted) {
                        System.out.println("Course with id " + cDeleteId + " deleted successfully.");
                    } else {
                        System.out.println("Course with id " + cDeleteId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ==================== ENROLLMENT MANAGEMENT ====================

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
                    List<Enrollment> allEnrollments = enrollmentService.getAllEnrollments();
                    if (allEnrollments.isEmpty()) {
                        System.out.println("No enrollments yet.");
                    } else {
                        allEnrollments.forEach(System.out::println);
                    }
                    break;
                case "3":
                    Long studentId = readValidLong("Enter Student ID: ");
                    Optional<Student> student = studentService.findStudentById(studentId);
                    if (student.isEmpty()) {
                        System.out.println("Student with id " + studentId + " not found.");
                        break;
                    }
                    List<Enrollment> studentEnrollments = enrollmentService.getEnrollmentsByStudent(studentId);
                    if (studentEnrollments.isEmpty()) {
                        System.out.println("No enrollments found for student: " + student.get().getName());
                    } else {
                        System.out.println("Enrollments for " + student.get().getName() + ":");
                        studentEnrollments.forEach(System.out::println);
                    }
                    break;
                case "4":
                    Long courseId = readValidLong("Enter Course ID: ");
                    Optional<Course> course = courseService.findCourseById(courseId);
                    if (course.isEmpty()) {
                        System.out.println("Course with id " + courseId + " not found.");
                        break;
                    }
                    List<Enrollment> courseEnrollments = enrollmentService.getEnrollmentsByCourse(courseId);
                    if (courseEnrollments.isEmpty()) {
                        System.out.println("No enrollments found for course: " + course.get().getName());
                    } else {
                        System.out.println("Enrollments for " + course.get().getName() + ":");
                        courseEnrollments.forEach(System.out::println);
                    }
                    break;
                case "5":
                    unenrollStudentInteractive();
                    break;
                case "6":
                    Long enrollId = readValidLong("Enter Enrollment ID: ");
                    Optional<Enrollment> enrollment = enrollmentService.findEnrollmentById(enrollId);
                    if (enrollment.isPresent()) {
                        System.out.println("Enrollment found: " + enrollment.get());
                    } else {
                        System.out.println("Enrollment with id " + enrollId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void enrollStudentInteractive() {
        System.out.println("\n--- All the available students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }

        Long studentId = readValidLong("\nEnter Student ID: ");

        System.out.println("\n--- All the available courses ---");
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            courses.forEach(System.out::println);
        }

        Long courseId = readValidLong("\nEnter Course ID: ");

        try {
            Enrollment result = enrollmentService.enrollStudentInCourse(studentId, courseId);
            if (result != null) {
                System.out.println("Student with id: " + studentId + " enrolled in course id: " + courseId + " (enrollment id: " + result.getId() + ")");
            } else {
                System.out.println("Failed to enroll. Check that both student and course IDs exist.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void unenrollStudentInteractive() {
        Long studentId = readValidLong("Enter Student ID: ");

        System.out.println("\n--- This student's current enrollments ---");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }
        enrollments.forEach(System.out::println);

        Long courseId = readValidLong("\nEnter Course ID to unenroll from: ");

        boolean success = enrollmentService.unenrollStudentFromCourse(studentId, courseId);
        if (success) {
            System.out.println("Student unenrolled from course successfully.");
        } else {
            System.out.println("No enrollment found for student " + studentId + " in course " + courseId);
        }
    }

    // ==================== GRADE MANAGEMENT ====================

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
                    Long enrollmentId = readValidLong("Enter Enrollment ID: ");
                    printTestResultsByEnrollment(enrollmentId);
                    printCourseGrade(enrollmentId);
                    break;
                case "3":
                    List<TestResult> allResults = testResultService.getAllTestResults();
                    if (allResults.isEmpty()) {
                        System.out.println("No test results found.");
                    } else {
                        allResults.forEach(System.out::println);
                    }
                    break;
                case "4":
                    viewStudentCourseGrades();
                    break;
                case "5":
                    Long gpaSid = readValidLong("Enter Student ID: ");
                    printStudentGPA(gpaSid);
                    break;
                case "6":
                    Long deleteId = readValidLong("Enter Test Result ID to delete: ");
                    boolean deleted = testResultService.deleteTestResult(deleteId);
                    if (deleted) {
                        System.out.println("Test result with id " + deleteId + " deleted successfully.");
                    } else {
                        System.out.println("Test result with id " + deleteId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addTestResultInteractive() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }

        Long studentId = readValidLong("\nEnter Student ID: ");

        System.out.println("\n--- Student's Enrollments ---");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }
        enrollments.forEach(System.out::println);

        Long enrollmentId = readValidLong("\nEnter Enrollment ID: ");

        System.out.println("\n--- Existing Test Results ---");
        printTestResultsByEnrollment(enrollmentId);

        System.out.print("\nEnter test name: ");
        String testName = scanner.nextLine();

        double scoreEarned = readValidDouble("Enter score earned: ");
        double scoreMax = readValidDouble("Enter max score: ");

        try {
            TestResult result = testResultService.addTestResult(enrollmentId, testName, scoreEarned, scoreMax);
            if (result != null) {
                System.out.println("Test result added with id: " + result.getId());
            } else {
                System.out.println("Enrollment with id " + enrollmentId + " not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
        printCourseGrade(enrollmentId);
    }

    private void viewStudentCourseGrades() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }

        Long studentId = readValidLong("\nEnter Student ID: ");
        printStudentGPA(studentId);
    }

    private void printTestResultsByEnrollment(Long enrollmentId) {
        Optional<Enrollment> enrollment = enrollmentService.findEnrollmentById(enrollmentId);
        if (enrollment.isEmpty()) {
            System.out.println("Enrollment with id " + enrollmentId + " not found.");
            return;
        }
        List<TestResult> results = testResultService.getTestResultsByEnrollment(enrollmentId);
        if (results.isEmpty()) {
            System.out.println("No test results found for this enrollment.");
        } else {
            System.out.println("Test results for enrollment " + enrollmentId + ":");
            results.forEach(System.out::println);
        }
    }

    private void printCourseGrade(Long enrollmentId) {
        Optional<Enrollment> enrollmentOpt = enrollmentService.findEnrollmentById(enrollmentId);
        if (enrollmentOpt.isEmpty()) {
            System.out.println("Enrollment with id " + enrollmentId + " not found.");
            return;
        }
        Enrollment enrollment = enrollmentOpt.get();

        Course course = enrollment.getCourse();
        Student student = enrollment.getStudent();

        if (course == null || student == null) {
            System.out.println("Invalid enrollment data.");
            return;
        }

        double courseGrade = gradeCalculationService.calculateCourseGrade(enrollmentId);

        System.out.println("\n=== Course Grade ===");
        System.out.println("Student: " + student.getName());
        System.out.println("Course: " + course.getName() + " (" + course.getCreditHours() + " credits)");

        if (courseGrade >= 0) {
            String letterGrade = gradeCalculationService.getLetterGrade(courseGrade);
            System.out.printf("Grade: %.1f%% (%s)%n", courseGrade, letterGrade);
        } else {
            System.out.println("Grade: No test results yet");
        }
        System.out.println();
    }

    private void printStudentGPA(Long studentId) {
        Optional<Student> studentOpt = studentService.findStudentById(studentId);
        if (studentOpt.isEmpty()) {
            System.out.println("Student with id " + studentId + " not found.");
            return;
        }

        System.out.println("\n=== GPA Report for " + studentOpt.get().getName() + " ===");

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        System.out.println("\nCourse Grades:");
        System.out.println("-------------------------------------------------------------");

        boolean hasGrades = false;

        for (Enrollment enrollment : enrollments) {
            Course course = enrollment.getCourse();
            if (course != null) {
                double courseGrade = gradeCalculationService.calculateCourseGrade(enrollment.getId());
                String courseName = course.getName();
                int credits = course.getCreditHours();

                if (courseGrade >= 0) {
                    String letterGrade = gradeCalculationService.getLetterGrade(courseGrade);
                    if (!gradeCalculationService.isAttendanceSufficient(enrollment)) {
                        letterGrade = "F";
                    }
                    double gpaPoints = gradeCalculationService.convertToGPA(letterGrade);
                    String attendanceStr = enrollment.getAttendancePercentage() != null
                            ? String.format("%.0f%%", enrollment.getAttendancePercentage()) : "N/A";
                    String attendanceWarn = !gradeCalculationService.isAttendanceSufficient(enrollment)
                            ? " [LOW ATTENDANCE - FAILED]" : "";
                    System.out.printf("%s (%d credits): %.1f%% (%s) - %.1f GPA pts | Attendance: %s%s%n",
                            courseName, credits, courseGrade, letterGrade, gpaPoints, attendanceStr, attendanceWarn);
                    hasGrades = true;
                } else {
                    System.out.printf("%s (%d credits): No grade yet%n", courseName, credits);
                }
            }
        }

        System.out.println("-------------------------------------------------------------");

        if (hasGrades) {
            double cumulativeGPA = gradeCalculationService.calculateCumulativeGPA(studentId);
            System.out.printf("Cumulative GPA: %.2f%n", cumulativeGPA);
        } else {
            System.out.println("Cumulative GPA: N/A (no completed courses with grades)");
        }
        System.out.println();
    }

    // ==================== PROFESSOR MANAGEMENT ====================

    private void handleProfessorManagement() {
        while (true) {
            System.out.println("\n=== PROFESSOR MANAGEMENT ===");
            System.out.println("1. Register Professor");
            System.out.println("2. List All Professors");
            System.out.println("3. Find Professor By ID");
            System.out.println("4. Update Professor");
            System.out.println("5. Delete Professor");
            System.out.println("6. View Professor's Courses");
            System.out.println("7. View Professor's Students");
            System.out.println("8. View Professor Workload");
            System.out.println("9. Assign Professor to Course");
            System.out.println("10. Unassign Professor from Course");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    System.out.print("Enter professor name: ");
                    String pName = scanner.nextLine();
                    System.out.print("Enter professor email: ");
                    String pEmail = scanner.nextLine();
                    try {
                        Professor created = professorService.registerProfessor(pName, pEmail);
                        System.out.println("Professor registered with id: " + created.getId());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "2":
                    List<Professor> professors = professorService.getAllProfessors();
                    if (professors.isEmpty()) {
                        System.out.println("No professors found.");
                    } else {
                        professors.forEach(System.out::println);
                    }
                    break;
                case "3":
                    Long pFindId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> pFound = professorService.findProfessorById(pFindId);
                    if (pFound.isPresent()) {
                        System.out.println("Professor found: " + pFound.get());
                    } else {
                        System.out.println("Professor with id " + pFindId + " not found.");
                    }
                    break;
                case "4":
                    Long pUpdateId = readValidLong("Enter Professor ID to update: ");
                    System.out.print("Enter new name: ");
                    String pNewName = scanner.nextLine();
                    System.out.print("Enter new email: ");
                    String pNewEmail = scanner.nextLine();
                    try {
                        Professor updated = professorService.updateProfessor(pUpdateId, pNewName, pNewEmail);
                        if (updated != null) {
                            System.out.println("Updated professor: " + updated);
                        } else {
                            System.out.println("Professor with id " + pUpdateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "5":
                    Long pDeleteId = readValidLong("Enter Professor ID to delete: ");
                    boolean pDeleted = professorService.deleteProfessor(pDeleteId);
                    if (pDeleted) {
                        System.out.println("Professor with id " + pDeleteId + " deleted successfully.");
                    } else {
                        System.out.println("Professor with id " + pDeleteId + " not found.");
                    }
                    break;
                case "6":
                    Long profCoursesId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> profForCourses = professorService.findProfessorById(profCoursesId);
                    if (profForCourses.isEmpty()) {
                        System.out.println("Professor with id " + profCoursesId + " not found.");
                        break;
                    }
                    List<Course> profCourses = professorService.getCoursesByProfessor(profCoursesId);
                    if (profCourses.isEmpty()) {
                        System.out.println("No courses assigned to " + profForCourses.get().getName() + ".");
                    } else {
                        System.out.println("Courses taught by " + profForCourses.get().getName() + ":");
                        profCourses.forEach(System.out::println);
                    }
                    break;
                case "7":
                    Long profStudentsId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> profForStudents = professorService.findProfessorById(profStudentsId);
                    if (profForStudents.isEmpty()) {
                        System.out.println("Professor with id " + profStudentsId + " not found.");
                        break;
                    }
                    List<Student> profStudents = professorService.getStudentsByProfessor(profStudentsId);
                    if (profStudents.isEmpty()) {
                        System.out.println("No students enrolled under " + profForStudents.get().getName() + ".");
                    } else {
                        System.out.println("Students under " + profForStudents.get().getName() + ":");
                        profStudents.forEach(System.out::println);
                    }
                    break;
                case "8":
                    Long profWorkloadId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> profForWorkload = professorService.findProfessorById(profWorkloadId);
                    if (profForWorkload.isEmpty()) {
                        System.out.println("Professor with id " + profWorkloadId + " not found.");
                        break;
                    }
                    int workload = professorService.getProfessorWorkload(profWorkloadId);
                    List<Course> workloadCourses = professorService.getCoursesByProfessor(profWorkloadId);
                    System.out.println("\n--- Workload for " + profForWorkload.get().getName() + " ---");
                    if (workloadCourses.isEmpty()) {
                        System.out.println("No courses assigned.");
                    } else {
                        workloadCourses.forEach(c -> System.out.println("  " + c.getName() + " (" + c.getCreditHours() + " credits)"));
                    }
                    System.out.println("Total credit hours: " + workload);
                    break;
                case "9":
                    System.out.println("\n--- Available Professors ---");
                    List<Professor> allProfs = professorService.getAllProfessors();
                    if (allProfs.isEmpty()) {
                        System.out.println("No professors found.");
                        break;
                    }
                    allProfs.forEach(System.out::println);

                    Long assignProfId = readValidLong("\nEnter Professor ID: ");

                    System.out.println("\n--- Available Courses ---");
                    List<Course> allCourses = courseService.getAllCourses();
                    if (allCourses.isEmpty()) {
                        System.out.println("No courses found.");
                        break;
                    }
                    allCourses.forEach(System.out::println);

                    Long assignCourseId = readValidLong("\nEnter Course ID: ");

                    Course assigned = professorService.assignProfessorToCourse(assignProfId, assignCourseId);
                    if (assigned != null) {
                        System.out.println("Professor assigned to course: " + assigned);
                    } else {
                        System.out.println("Failed to assign. Check that both professor and course IDs exist.");
                    }
                    break;
                case "10":
                    Long unassignCourseId = readValidLong("Enter Course ID to unassign professor from: ");
                    Course unassigned = professorService.unassignProfessorFromCourse(unassignCourseId);
                    if (unassigned != null) {
                        System.out.println("Professor unassigned. Updated course: " + unassigned);
                    } else {
                        System.out.println("Course with id " + unassignCourseId + " not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ==================== ATTENDANCE MANAGEMENT ====================

    private void handleAttendanceManagement() {
        while (true) {
            System.out.println("\n=== ATTENDANCE MANAGEMENT ===");
            System.out.println("1. Record/Update Attendance");
            System.out.println("2. View Attendance for a Student");
            System.out.println("3. View Attendance for a Course");
            System.out.println("0. Back to Main Menu");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    return;
                case "1":
                    recordAttendanceInteractive();
                    break;
                case "2":
                    viewStudentAttendanceInteractive();
                    break;
                case "3":
                    viewCourseAttendanceInteractive();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void recordAttendanceInteractive() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.forEach(System.out::println);

        Long studentId = readValidLong("\nEnter Student ID: ");

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }

        System.out.println("\n--- Student's Enrollments ---");
        enrollments.forEach(System.out::println);

        Long enrollmentId = readValidLong("\nEnter Enrollment ID: ");
        double percentage = readValidDouble("Enter attendance percentage (0-100): ");

        try {
            Enrollment updated = enrollmentService.updateAttendance(enrollmentId, percentage);
            if (updated != null) {
                System.out.println("Attendance updated: " + updated);
            } else {
                System.out.println("Enrollment with id " + enrollmentId + " not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewStudentAttendanceInteractive() {
        Long studentId = readValidLong("Enter Student ID: ");
        Optional<Student> studentOpt = studentService.findStudentById(studentId);
        if (studentOpt.isEmpty()) {
            System.out.println("Student with id " + studentId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for " + studentOpt.get().getName());
            return;
        }

        System.out.println("\n=== Attendance Report for " + studentOpt.get().getName() + " ===");
        System.out.println("-------------------------------------------------------------");
        for (Enrollment e : enrollments) {
            String courseName = e.getCourse() != null ? e.getCourse().getName() : "Unknown";
            String attendance = e.getAttendancePercentage() != null
                    ? String.format("%.1f%%", e.getAttendancePercentage())
                    : "Not recorded";
            String warning = (e.getAttendancePercentage() != null && e.getAttendancePercentage() < 75.0)
                    ? " ⚠ BELOW MINIMUM" : "";
            System.out.printf("  %s: %s%s%n", courseName, attendance, warning);
        }
        System.out.println("-------------------------------------------------------------");
    }

    private void viewCourseAttendanceInteractive() {
        Long courseId = readValidLong("Enter Course ID: ");
        Optional<Course> courseOpt = courseService.findCourseById(courseId);
        if (courseOpt.isEmpty()) {
            System.out.println("Course with id " + courseId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourse(courseId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for " + courseOpt.get().getName());
            return;
        }

        System.out.println("\n=== Attendance Report for " + courseOpt.get().getName() + " ===");
        System.out.println("-------------------------------------------------------------");
        for (Enrollment e : enrollments) {
            String studentName = e.getStudent() != null ? e.getStudent().getName() : "Unknown";
            String attendance = e.getAttendancePercentage() != null
                    ? String.format("%.1f%%", e.getAttendancePercentage())
                    : "Not recorded";
            String warning = (e.getAttendancePercentage() != null && e.getAttendancePercentage() < 75.0)
                    ? " ⚠ BELOW MINIMUM" : "";
            System.out.printf("  %s: %s%s%n", studentName, attendance, warning);
        }
        System.out.println("-------------------------------------------------------------");
    }

    // ==================== UTILITY ====================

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
