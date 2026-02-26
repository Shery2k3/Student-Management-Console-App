package com.example.month1.console;

import com.example.month1.models.*;
import com.example.month1.services.*;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import static com.example.month1.console.ConsoleUI.*;

@Component
@Order(2)
@RequiredArgsConstructor
public class ConsoleRunner implements CommandLineRunner {
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final TestResultService testResultService;
    private final GradeCalculationService gradeCalculationService;
    private final ProfessorService professorService;
    private final Scanner scanner = new Scanner(System.in);

    // ================================================================
    //  ENTRY POINT
    // ================================================================

    @Override
    public void run(String @NonNull ... args) throws Exception {
        printBanner("STUDENT MANAGEMENT SYSTEM");
        printDashboard();

        while (true) {
            printMenu("MAIN MENU", new String[][]{
                    {"1", "Student Management"},
                    {"2", "Course Management"},
                    {"3", "Enrollment Management"},
                    {"4", "Test Results & Grades"},
                    {"5", "Professor Management"},
                    {"6", "Attendance Management"},
                    {"0", "Exit"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0":
                    println();
                    warn("Shutting down... Goodbye!");
                    println();
                    return;
                case "1": handleStudentManagement();    break;
                case "2": handleCourseManagement();     break;
                case "3": handleEnrollmentManagement(); break;
                case "4": handleGradeManagement();      break;
                case "5": handleProfessorManagement();  break;
                case "6": handleAttendanceManagement(); break;
                default:  error("Invalid option. Please try again.");
            }
        }
    }

    // ================================================================
    //  DASHBOARD
    // ================================================================

    private void printDashboard() {
        long studentCount    = studentService.getAllStudents().size();
        long courseCount      = courseService.getAllCourses().size();
        long enrollmentCount = enrollmentService.getAllEnrollments().size();
        long professorCount  = professorService.getAllProfessors().size();
        long testResultCount = testResultService.getAllTestResults().size();

        println();
        printSubHeader("Dashboard Overview");
        println();

        printStatBoxes(new String[][]{
                {"Students",    String.valueOf(studentCount),    CYAN},
                {"Courses",     String.valueOf(courseCount),     GREEN},
                {"Professors",  String.valueOf(professorCount),  MAGENTA},
        });
        printStatBoxes(new String[][]{
                {"Enrollments", String.valueOf(enrollmentCount), YELLOW},
                {"Test Results",String.valueOf(testResultCount), BLUE},
        });
    }

    // ================================================================
    //  STUDENT MANAGEMENT
    // ================================================================

    private void handleStudentManagement() {
        while (true) {
            printMenu("STUDENT MANAGEMENT", new String[][]{
                    {"1", "Register Student"},
                    {"2", "List All Students"},
                    {"3", "Find Student by ID"},
                    {"4", "Update Student"},
                    {"5", "Delete Student"},
                    {"0", "Back to Main Menu"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0": return;
                case "1":
                    prompt("Enter student name: ");
                    String name = scanner.nextLine();
                    prompt("Enter student email: ");
                    String email = scanner.nextLine();
                    try {
                        Student created = studentService.registerStudent(name, email);
                        success("Student registered with ID: " + created.getId());
                        printStudentCard(created);
                    } catch (IllegalArgumentException e) {
                        error(e.getMessage());
                    }
                    break;
                case "2":
                    printStudentsTable(studentService.getAllStudents());
                    break;
                case "3":
                    Long findId = readValidLong("Enter Student ID: ");
                    Optional<Student> found = studentService.findStudentById(findId);
                    if (found.isPresent()) {
                        printStudentCard(found.get());
                    } else {
                        error("Student with ID " + findId + " not found.");
                    }
                    break;
                case "4":
                    Long updateId = readValidLong("Enter Student ID to update: ");
                    prompt("Enter new name: ");
                    String newName = scanner.nextLine();
                    prompt("Enter new email: ");
                    String newEmail = scanner.nextLine();
                    try {
                        Student updated = studentService.updateStudent(updateId, newName, newEmail);
                        if (updated != null) {
                            success("Student updated successfully.");
                            printStudentCard(updated);
                        } else {
                            error("Student with ID " + updateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        error(e.getMessage());
                    }
                    break;
                case "5":
                    Long deleteId = readValidLong("Enter Student ID to delete: ");
                    boolean deleted = studentService.deleteStudent(deleteId);
                    if (deleted) success("Student with ID " + deleteId + " deleted.");
                    else error("Student with ID " + deleteId + " not found.");
                    break;
                default: error("Invalid option.");
            }
        }
    }

    // ================================================================
    //  COURSE MANAGEMENT
    // ================================================================

    private void handleCourseManagement() {
        while (true) {
            printMenu("COURSE MANAGEMENT", new String[][]{
                    {"1", "Add Course"},
                    {"2", "List All Courses"},
                    {"3", "Find Course by ID"},
                    {"4", "Update Course"},
                    {"5", "Delete Course"},
                    {"0", "Back to Main Menu"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0": return;
                case "1":
                    prompt("Enter course name: ");
                    String cName = scanner.nextLine();
                    prompt("Enter credit hours: ");
                    int creditHours = Integer.parseInt(scanner.nextLine().trim());
                    Long profId = readValidLong("Enter Professor ID (0 for none): ");
                    try {
                        Course created = courseService.addCourse(cName, creditHours, profId == 0 ? null : profId);
                        success("Course added with ID: " + created.getId());
                        printCourseCard(created);
                    } catch (IllegalArgumentException e) {
                        error(e.getMessage());
                    }
                    break;
                case "2":
                    printCoursesTable(courseService.getAllCourses());
                    break;
                case "3":
                    Long cFindId = readValidLong("Enter Course ID: ");
                    Optional<Course> cFound = courseService.findCourseById(cFindId);
                    if (cFound.isPresent()) {
                        printCourseCard(cFound.get());
                    } else {
                        error("Course with ID " + cFindId + " not found.");
                    }
                    break;
                case "4":
                    Long cUpdateId = readValidLong("Enter Course ID to update: ");
                    prompt("Enter new course name: ");
                    String cNewName = scanner.nextLine();
                    prompt("Enter new credit hours: ");
                    int newCredits = Integer.parseInt(scanner.nextLine().trim());
                    Long newProfId = readValidLong("Enter Professor ID (0 for none): ");
                    try {
                        Course updated = courseService.updateCourse(cUpdateId, cNewName, newCredits, newProfId == 0 ? null : newProfId);
                        if (updated != null) {
                            success("Course updated successfully.");
                            printCourseCard(updated);
                        } else {
                            error("Course with ID " + cUpdateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        error(e.getMessage());
                    }
                    break;
                case "5":
                    Long cDeleteId = readValidLong("Enter Course ID to delete: ");
                    boolean cDeleted = courseService.deleteCourse(cDeleteId);
                    if (cDeleted) success("Course with ID " + cDeleteId + " deleted.");
                    else error("Course with ID " + cDeleteId + " not found.");
                    break;
                default: error("Invalid option.");
            }
        }
    }

    // ================================================================
    //  ENROLLMENT MANAGEMENT
    // ================================================================

    private void handleEnrollmentManagement() {
        while (true) {
            printMenu("ENROLLMENT MANAGEMENT", new String[][]{
                    {"1", "Enroll Student in a Course"},
                    {"2", "List All Enrollments"},
                    {"3", "View Student's Enrollments"},
                    {"4", "View Course's Enrollments"},
                    {"5", "Unenroll Student from Course"},
                    {"6", "Find Enrollment by ID"},
                    {"0", "Back to Main Menu"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0": return;
                case "1": enrollStudentInteractive(); break;
                case "2":
                    printEnrollmentsTable(enrollmentService.getAllEnrollments());
                    break;
                case "3":
                    printStudentsTable(studentService.getAllStudents());
                    Long studentId = readValidLong("Enter Student ID: ");
                    Optional<Student> student = studentService.findStudentById(studentId);
                    if (student.isEmpty()) {
                        error("Student with ID " + studentId + " not found.");
                        break;
                    }
                    List<Enrollment> studentEnrollments = enrollmentService.getEnrollmentsByStudent(studentId);
                    printSubHeader("Enrollments for " + student.get().getName());
                    printEnrollmentsTable(studentEnrollments);
                    break;
                case "4":
                    printCoursesTable(courseService.getAllCourses());
                    Long courseId = readValidLong("Enter Course ID: ");
                    Optional<Course> course = courseService.findCourseById(courseId);
                    if (course.isEmpty()) {
                        error("Course with ID " + courseId + " not found.");
                        break;
                    }
                    List<Enrollment> courseEnrollments = enrollmentService.getEnrollmentsByCourse(courseId);
                    printSubHeader("Enrollments for " + course.get().getName());
                    printEnrollmentsTable(courseEnrollments);
                    break;
                case "5": unenrollStudentInteractive(); break;
                case "6":
                    Long enrollId = readValidLong("Enter Enrollment ID: ");
                    Optional<Enrollment> enrollment = enrollmentService.findEnrollmentById(enrollId);
                    if (enrollment.isPresent()) {
                        printEnrollmentCard(enrollment.get());
                    } else {
                        error("Enrollment with ID " + enrollId + " not found.");
                    }
                    break;
                default: error("Invalid option.");
            }
        }
    }

    private void enrollStudentInteractive() {
        printSubHeader("Available Students");
        printStudentsTable(studentService.getAllStudents());

        Long studentId = readValidLong("Enter Student ID: ");

        printSubHeader("Available Courses");
        printCoursesTable(courseService.getAllCourses());

        Long courseId = readValidLong("Enter Course ID: ");

        try {
            Enrollment result = enrollmentService.enrollStudentInCourse(studentId, courseId);
            if (result != null) {
                success("Enrolled! Enrollment ID: " + result.getId());
                printEnrollmentCard(result);
            } else {
                error("Failed to enroll. Verify that both Student & Course IDs exist.");
            }
        } catch (IllegalArgumentException e) {
            error(e.getMessage());
        }
    }

    private void unenrollStudentInteractive() {
        Long studentId = readValidLong("Enter Student ID: ");

        printSubHeader("Current Enrollments");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            warn("No enrollments found for this student.");
            return;
        }
        printEnrollmentsTable(enrollments);

        Long courseId = readValidLong("Enter Course ID to unenroll from: ");
        boolean unenrollSuccess = enrollmentService.unenrollStudentFromCourse(studentId, courseId);
        if (unenrollSuccess) success("Student unenrolled successfully.");
        else error("No enrollment found for Student " + studentId + " in Course " + courseId + ".");
    }

    // ================================================================
    //  GRADE / TEST RESULT MANAGEMENT
    // ================================================================

    private void handleGradeManagement() {
        while (true) {
            printMenu("TEST RESULTS & GRADES", new String[][]{
                    {"1", "Add Test Result"},
                    {"2", "View Test Results by Enrollment"},
                    {"3", "View All Test Results"},
                    {"4", "View Student's Course Grades"},
                    {"5", "View Student's Cumulative GPA"},
                    {"6", "Delete Test Result"},
                    {"0", "Back to Main Menu"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0": return;
                case "1": addTestResultInteractive(); break;
                case "2":
                    printEnrollmentsTable(enrollmentService.getAllEnrollments());
                    Long enrollmentId = readValidLong("Enter Enrollment ID: ");
                    printTestResultsForEnrollment(enrollmentId);
                    printCourseGrade(enrollmentId);
                    break;
                case "3":
                    printTestResultsTable(testResultService.getAllTestResults());
                    break;
                case "4": viewStudentCourseGrades(); break;
                case "5":
                    printStudentsTable(studentService.getAllStudents());
                    Long gpaSid = readValidLong("Enter Student ID: ");
                    printStudentGPA(gpaSid);
                    break;
                case "6":
                    Long deleteId = readValidLong("Enter Test Result ID to delete: ");
                    boolean deleted = testResultService.deleteTestResult(deleteId);
                    if (deleted) success("Test result deleted.");
                    else error("Test result with ID " + deleteId + " not found.");
                    break;
                default: error("Invalid option.");
            }
        }
    }

    private void addTestResultInteractive() {
        printSubHeader("Select Student");
        printStudentsTable(studentService.getAllStudents());
        Long studentId = readValidLong("Enter Student ID: ");

        printSubHeader("Student's Enrollments");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            warn("No enrollments found for this student.");
            return;
        }
        printEnrollmentsTable(enrollments);

        Long enrollmentId = readValidLong("Enter Enrollment ID: ");

        printSubHeader("Existing Test Results");
        printTestResultsForEnrollment(enrollmentId);

        prompt("Enter test name: ");
        String testName = scanner.nextLine();
        double scoreEarned = readValidDouble("Enter score earned: ");
        double scoreMax = readValidDouble("Enter max score: ");

        try {
            TestResult result = testResultService.addTestResult(enrollmentId, testName, scoreEarned, scoreMax);
            if (result != null) {
                success("Test result added with ID: " + result.getId());
                printCourseGrade(enrollmentId);
            } else {
                error("Enrollment with ID " + enrollmentId + " not found.");
            }
        } catch (IllegalArgumentException e) {
            error(e.getMessage());
        }
    }

    private void viewStudentCourseGrades() {
        printSubHeader("Select Student");
        printStudentsTable(studentService.getAllStudents());
        Long studentId = readValidLong("Enter Student ID: ");
        printStudentGPA(studentId);
    }

    private void printTestResultsForEnrollment(Long enrollmentId) {
        Optional<Enrollment> enrollment = enrollmentService.findEnrollmentById(enrollmentId);
        if (enrollment.isEmpty()) {
            error("Enrollment with ID " + enrollmentId + " not found.");
            return;
        }
        List<TestResult> results = testResultService.getTestResultsByEnrollment(enrollmentId);
        printTestResultsTable(results);
    }

    private void printCourseGrade(Long enrollmentId) {
        Optional<Enrollment> enrollmentOpt = enrollmentService.findEnrollmentById(enrollmentId);
        if (enrollmentOpt.isEmpty()) {
            error("Enrollment with ID " + enrollmentId + " not found.");
            return;
        }
        Enrollment enrollment = enrollmentOpt.get();
        Course course = enrollment.getCourse();
        Student student = enrollment.getStudent();
        if (course == null || student == null) {
            error("Invalid enrollment data.");
            return;
        }

        double courseGrade = gradeCalculationService.calculateCourseGrade(enrollmentId);

        String gradeStr;
        if (courseGrade >= 0) {
            String letterGrade = gradeCalculationService.getLetterGrade(courseGrade);
            gradeStr = String.format("%.1f%% (%s)", courseGrade, letterGrade);
        } else {
            gradeStr = DIM + "No test results yet" + RESET;
        }

        printDetailCard("Course Grade", new String[][]{
                {"Student", student.getName()},
                {"Course",  course.getName() + " (" + course.getCreditHours() + " credits)"},
                {"Grade",   gradeStr}
        });
    }

    private void printStudentGPA(Long studentId) {
        Optional<Student> studentOpt = studentService.findStudentById(studentId);
        if (studentOpt.isEmpty()) {
            error("Student with ID " + studentId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            warn("No enrollments found for " + studentOpt.get().getName() + ".");
            return;
        }

        printSubHeader("GPA Report — " + studentOpt.get().getName());

        String[] headers = {"Course", "Credits", "Grade", "Letter", "GPA Pts", "Attendance", "Status"};
        List<String[]> rows = new ArrayList<>();
        boolean hasGrades = false;

        for (Enrollment enrollment : enrollments) {
            Course course = enrollment.getCourse();
            if (course == null) continue;

            double courseGrade = gradeCalculationService.calculateCourseGrade(enrollment.getId());
            String courseName = course.getName();
            String credits = String.valueOf(course.getCreditHours());

            if (courseGrade >= 0) {
                String letterGrade = gradeCalculationService.getLetterGrade(courseGrade);
                boolean lowAttendance = !gradeCalculationService.isAttendanceSufficient(enrollment);
                if (lowAttendance) letterGrade = "F";
                double gpaPoints = gradeCalculationService.convertToGPA(letterGrade);
                String attendanceStr = enrollment.getAttendancePercentage() != null
                        ? String.format("%.0f%%", enrollment.getAttendancePercentage()) : DIM + "N/A" + RESET;
                String status = lowAttendance ? RED + "FAILED (Low Att.)" + RESET : GREEN + "OK" + RESET;

                rows.add(new String[]{courseName, credits,
                        String.format("%.1f%%", courseGrade), letterGrade,
                        String.format("%.1f", gpaPoints), attendanceStr, status});
                hasGrades = true;
            } else {
                rows.add(new String[]{courseName, credits,
                        DIM + "—" + RESET, DIM + "—" + RESET,
                        DIM + "—" + RESET, DIM + "N/A" + RESET,
                        YELLOW + "Pending" + RESET});
            }
        }

        printTable(headers, rows);

        if (hasGrades) {
            double cumulativeGPA = gradeCalculationService.calculateCumulativeGPA(studentId);
            println();
            println(BOLD + CYAN + "    ★ Cumulative GPA: " + WHITE + String.format("%.2f", cumulativeGPA) + RESET);
        } else {
            println();
            println(DIM + "    Cumulative GPA: N/A (no completed courses with grades)" + RESET);
        }
        println();
    }

    // ================================================================
    //  PROFESSOR MANAGEMENT
    // ================================================================

    private void handleProfessorManagement() {
        while (true) {
            printMenu("PROFESSOR MANAGEMENT", new String[][]{
                    {"1",  "Register Professor"},
                    {"2",  "List All Professors"},
                    {"3",  "Find Professor by ID"},
                    {"4",  "Update Professor"},
                    {"5",  "Delete Professor"},
                    {"6",  "View Professor's Courses"},
                    {"7",  "View Professor's Students"},
                    {"8",  "View Professor Workload"},
                    {"9",  "Assign Professor to Course"},
                    {"10", "Unassign Professor from Course"},
                    {"0",  "Back to Main Menu"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0": return;
                case "1":
                    prompt("Enter professor name: ");
                    String pName = scanner.nextLine();
                    prompt("Enter professor email: ");
                    String pEmail = scanner.nextLine();
                    try {
                        Professor created = professorService.registerProfessor(pName, pEmail);
                        success("Professor registered with ID: " + created.getId());
                        printProfessorCard(created);
                    } catch (IllegalArgumentException e) {
                        error(e.getMessage());
                    }
                    break;
                case "2":
                    printProfessorsTable(professorService.getAllProfessors());
                    break;
                case "3":
                    Long pFindId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> pFound = professorService.findProfessorById(pFindId);
                    if (pFound.isPresent()) printProfessorCard(pFound.get());
                    else error("Professor with ID " + pFindId + " not found.");
                    break;
                case "4":
                    Long pUpdateId = readValidLong("Enter Professor ID to update: ");
                    prompt("Enter new name: ");
                    String pNewName = scanner.nextLine();
                    prompt("Enter new email: ");
                    String pNewEmail = scanner.nextLine();
                    try {
                        Professor updated = professorService.updateProfessor(pUpdateId, pNewName, pNewEmail);
                        if (updated != null) {
                            success("Professor updated.");
                            printProfessorCard(updated);
                        } else {
                            error("Professor with ID " + pUpdateId + " not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        error(e.getMessage());
                    }
                    break;
                case "5":
                    Long pDeleteId = readValidLong("Enter Professor ID to delete: ");
                    boolean pDeleted = professorService.deleteProfessor(pDeleteId);
                    if (pDeleted) success("Professor deleted.");
                    else error("Professor with ID " + pDeleteId + " not found.");
                    break;
                case "6":
                    Long profCoursesId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> profForCourses = professorService.findProfessorById(profCoursesId);
                    if (profForCourses.isEmpty()) {
                        error("Professor with ID " + profCoursesId + " not found.");
                        break;
                    }
                    printSubHeader("Courses taught by " + profForCourses.get().getName());
                    printCoursesTable(professorService.getCoursesByProfessor(profCoursesId));
                    break;
                case "7":
                    Long profStudentsId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> profForStudents = professorService.findProfessorById(profStudentsId);
                    if (profForStudents.isEmpty()) {
                        error("Professor with ID " + profStudentsId + " not found.");
                        break;
                    }
                    printSubHeader("Students under " + profForStudents.get().getName());
                    printStudentsTable(professorService.getStudentsByProfessor(profStudentsId));
                    break;
                case "8":
                    Long profWorkloadId = readValidLong("Enter Professor ID: ");
                    Optional<Professor> profForWorkload = professorService.findProfessorById(profWorkloadId);
                    if (profForWorkload.isEmpty()) {
                        error("Professor with ID " + profWorkloadId + " not found.");
                        break;
                    }
                    int workload = professorService.getProfessorWorkload(profWorkloadId);
                    List<Course> workloadCourses = professorService.getCoursesByProfessor(profWorkloadId);
                    printSubHeader("Workload — " + profForWorkload.get().getName());
                    printCoursesTable(workloadCourses);
                    println(BOLD + CYAN + "    Total Credit Hours: " + WHITE + workload + RESET);
                    println();
                    break;
                case "9":
                    printSubHeader("Available Professors");
                    printProfessorsTable(professorService.getAllProfessors());

                    Long assignProfId = readValidLong("Enter Professor ID: ");

                    printSubHeader("Available Courses");
                    printCoursesTable(courseService.getAllCourses());

                    Long assignCourseId = readValidLong("Enter Course ID: ");

                    Course assigned = professorService.assignProfessorToCourse(assignProfId, assignCourseId);
                    if (assigned != null) {
                        success("Professor assigned to course.");
                        printCourseCard(assigned);
                    } else {
                        error("Failed. Verify both Professor & Course IDs exist.");
                    }
                    break;
                case "10":
                    Long unassignCourseId = readValidLong("Enter Course ID to unassign professor from: ");
                    Course unassigned = professorService.unassignProfessorFromCourse(unassignCourseId);
                    if (unassigned != null) {
                        success("Professor unassigned from course.");
                        printCourseCard(unassigned);
                    } else {
                        error("Course with ID " + unassignCourseId + " not found.");
                    }
                    break;
                default: error("Invalid option.");
            }
        }
    }

    // ================================================================
    //  ATTENDANCE MANAGEMENT
    // ================================================================

    private void handleAttendanceManagement() {
        while (true) {
            printMenu("ATTENDANCE MANAGEMENT", new String[][]{
                    {"1", "Record / Update Attendance"},
                    {"2", "View Attendance for a Student"},
                    {"3", "View Attendance for a Course"},
                    {"0", "Back to Main Menu"}
            });
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0": return;
                case "1": recordAttendanceInteractive(); break;
                case "2": viewStudentAttendanceInteractive(); break;
                case "3": viewCourseAttendanceInteractive(); break;
                default: error("Invalid option.");
            }
        }
    }

    private void recordAttendanceInteractive() {
        printSubHeader("Select Student");
        printStudentsTable(studentService.getAllStudents());

        Long studentId = readValidLong("Enter Student ID: ");

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            warn("No enrollments found for this student.");
            return;
        }

        printSubHeader("Student's Enrollments");
        printEnrollmentsTable(enrollments);

        Long enrollmentId = readValidLong("Enter Enrollment ID: ");
        double percentage = readValidDouble("Enter attendance percentage (0–100): ");

        try {
            Enrollment updated = enrollmentService.updateAttendance(enrollmentId, percentage);
            if (updated != null) {
                success("Attendance updated.");
                printEnrollmentCard(updated);
            } else {
                error("Enrollment with ID " + enrollmentId + " not found.");
            }
        } catch (IllegalArgumentException e) {
            error(e.getMessage());
        }
    }

    private void viewStudentAttendanceInteractive() {
        printStudentsTable(studentService.getAllStudents());
        Long studentId = readValidLong("Enter Student ID: ");
        Optional<Student> studentOpt = studentService.findStudentById(studentId);
        if (studentOpt.isEmpty()) {
            error("Student with ID " + studentId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (enrollments.isEmpty()) {
            warn("No enrollments found for " + studentOpt.get().getName() + ".");
            return;
        }

        printSubHeader("Attendance Report — " + studentOpt.get().getName());

        String[] headers = {"Course", "Attendance", "Status"};
        List<String[]> rows = new ArrayList<>();
        for (Enrollment e : enrollments) {
            String courseName = e.getCourse() != null ? e.getCourse().getName() : "Unknown";
            String attendance = e.getAttendancePercentage() != null
                    ? String.format("%.1f%%", e.getAttendancePercentage()) : DIM + "Not recorded" + RESET;
            String status;
            if (e.getAttendancePercentage() == null) {
                status = DIM + "—" + RESET;
            } else if (e.getAttendancePercentage() < 75.0) {
                status = RED + "⚠ BELOW MINIMUM" + RESET;
            } else {
                status = GREEN + "OK" + RESET;
            }
            rows.add(new String[]{courseName, attendance, status});
        }
        printTable(headers, rows);
    }

    private void viewCourseAttendanceInteractive() {
        printCoursesTable(courseService.getAllCourses());
        Long courseId = readValidLong("Enter Course ID: ");
        Optional<Course> courseOpt = courseService.findCourseById(courseId);
        if (courseOpt.isEmpty()) {
            error("Course with ID " + courseId + " not found.");
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourse(courseId);
        if (enrollments.isEmpty()) {
            warn("No enrollments found for " + courseOpt.get().getName() + ".");
            return;
        }

        printSubHeader("Attendance Report — " + courseOpt.get().getName());

        String[] headers = {"Student", "Attendance", "Status"};
        List<String[]> rows = new ArrayList<>();
        for (Enrollment e : enrollments) {
            String studentName = e.getStudent() != null ? e.getStudent().getName() : "Unknown";
            String attendance = e.getAttendancePercentage() != null
                    ? String.format("%.1f%%", e.getAttendancePercentage()) : DIM + "Not recorded" + RESET;
            String status;
            if (e.getAttendancePercentage() == null) {
                status = DIM + "—" + RESET;
            } else if (e.getAttendancePercentage() < 75.0) {
                status = RED + "⚠ BELOW MINIMUM" + RESET;
            } else {
                status = GREEN + "OK" + RESET;
            }
            rows.add(new String[]{studentName, attendance, status});
        }
        printTable(headers, rows);
    }

    // ================================================================
    //  TABLE PRINTERS
    // ================================================================

    private void printStudentsTable(List<Student> students) {
        String[] headers = {"ID", "Name", "Email"};
        List<String[]> rows = new ArrayList<>();
        for (Student s : students) {
            rows.add(new String[]{
                    String.valueOf(s.getId()),
                    s.getName(),
                    s.getEmail()
            });
        }
        printTable(headers, rows);
    }

    private void printCoursesTable(List<Course> courses) {
        String[] headers = {"ID", "Course Name", "Credits", "Professor"};
        List<String[]> rows = new ArrayList<>();
        for (Course c : courses) {
            rows.add(new String[]{
                    String.valueOf(c.getId()),
                    c.getName(),
                    String.valueOf(c.getCreditHours()),
                    c.getProfessor() != null ? c.getProfessor().getName() : DIM + "Unassigned" + RESET
            });
        }
        printTable(headers, rows);
    }

    private void printProfessorsTable(List<Professor> professors) {
        String[] headers = {"ID", "Name", "Email"};
        List<String[]> rows = new ArrayList<>();
        for (Professor p : professors) {
            rows.add(new String[]{
                    String.valueOf(p.getId()),
                    p.getName(),
                    p.getEmail()
            });
        }
        printTable(headers, rows);
    }

    private void printEnrollmentsTable(List<Enrollment> enrollments) {
        String[] headers = {"Enroll ID", "Student", "Course", "Semester", "Attendance"};
        List<String[]> rows = new ArrayList<>();
        for (Enrollment e : enrollments) {
            String studentName = e.getStudent() != null ? e.getStudent().getName() : "N/A";
            String courseName  = e.getCourse()  != null ? e.getCourse().getName()  : "N/A";
            String semester    = e.getSemester() != null ? e.getSemester() : DIM + "N/A" + RESET;
            String attendance  = e.getAttendancePercentage() != null
                    ? String.format("%.0f%%", e.getAttendancePercentage()) : DIM + "N/A" + RESET;
            rows.add(new String[]{
                    String.valueOf(e.getId()),
                    studentName, courseName, semester, attendance
            });
        }
        printTable(headers, rows);
    }

    private void printTestResultsTable(List<TestResult> results) {
        String[] headers = {"ID", "Enrollment", "Test Name", "Score", "Percentage"};
        List<String[]> rows = new ArrayList<>();
        for (TestResult tr : results) {
            String enrollInfo = tr.getEnrollment() != null ? String.valueOf(tr.getEnrollment().getId()) : "N/A";
            String score = String.format("%.1f / %.1f", tr.getScoreEarned(), tr.getScoreMax());
            String pct = String.format("%.1f%%", tr.getPercentage());
            rows.add(new String[]{
                    String.valueOf(tr.getId()),
                    enrollInfo, tr.getTestName(), score, pct
            });
        }
        printTable(headers, rows);
    }

    // ================================================================
    //  DETAIL CARDS
    // ================================================================

    private void printStudentCard(Student s) {
        printDetailCard("Student Details", new String[][]{
                {"ID",    String.valueOf(s.getId())},
                {"Name",  s.getName()},
                {"Email", s.getEmail()}
        });
    }

    private void printCourseCard(Course c) {
        printDetailCard("Course Details", new String[][]{
                {"ID",        String.valueOf(c.getId())},
                {"Name",      c.getName()},
                {"Credits",   String.valueOf(c.getCreditHours())},
                {"Professor", c.getProfessor() != null ? c.getProfessor().getName() : "Unassigned"}
        });
    }

    private void printProfessorCard(Professor p) {
        printDetailCard("Professor Details", new String[][]{
                {"ID",    String.valueOf(p.getId())},
                {"Name",  p.getName()},
                {"Email", p.getEmail()}
        });
    }

    private void printEnrollmentCard(Enrollment e) {
        String attendance = e.getAttendancePercentage() != null
                ? String.format("%.1f%%", e.getAttendancePercentage()) : "N/A";
        printDetailCard("Enrollment Details", new String[][]{
                {"ID",         String.valueOf(e.getId())},
                {"Student",    e.getStudent() != null ? e.getStudent().getName() + " (ID: " + e.getStudent().getId() + ")" : "N/A"},
                {"Course",     e.getCourse()  != null ? e.getCourse().getName()  + " (ID: " + e.getCourse().getId()  + ")" : "N/A"},
                {"Semester",   e.getSemester() != null ? e.getSemester() : "N/A"},
                {"Attendance", attendance}
        });
    }

    // ================================================================
    //  INPUT UTILITIES
    // ================================================================

    private Long readValidLong(String promptText) {
        while (true) {
            prompt(promptText);
            String input = scanner.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                error("Invalid input. Please enter a valid number.");
            }
        }
    }

    private double readValidDouble(String promptText) {
        while (true) {
            prompt(promptText);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                error("Invalid input. Please enter a valid decimal number.");
            }
        }
    }
}
