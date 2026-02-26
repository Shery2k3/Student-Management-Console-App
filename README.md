# Student Management System

A console-based university management app built with Spring Boot. It handles students, professors, courses, enrollments, test results, grades (with GPA calculation), and attendance tracking, all from an interactive terminal menu with colored output.

![Java 21](https://img.shields.io/badge/Java-21-orange) ![Spring Boot 4.0.2](https://img.shields.io/badge/Spring%20Boot-4.0.2-green) ![H2 Database](https://img.shields.io/badge/Database-H2-blue)

---

## What This Project Actually Does

Think of it as a simplified version of what a university registrar's office might use internally. You run it, and you get a terminal-based dashboard showing how many students, courses, professors, enrollments, and test results are in the system. From there, you navigate numbered menus to do pretty much anything you'd need:

- Register and manage **students** and **professors**
- Create **courses** with credit hours and assign professors to them
- **Enroll** students into courses (and unenroll them)
- Record **test results** (midterms, finals, quizzes, etc.) per enrollment
- Track **attendance** percentages per enrollment
- View **letter grades**, **course grades**, and **cumulative GPA** on a 4.0 scale


---

## Entity Relationship Overview

The data model looks like this:

```
Professor ──┐
             │ teaches (one-to-many)
             ▼
Student ── Enrollment ── Course
             │
             ├── TestResult (many per enrollment)
             └── Attendance (one per enrollment)
```

**Six entities total:**

| Entity | What it stores |
|---|---|
| `Student` | id, name, email |
| `Professor` | id, name, email |
| `Course` | id, name, credit hours, assigned professor |
| `Enrollment` | links a student to a course, holds semester info |
| `TestResult` | test name, score earned, max score — tied to an enrollment |
| `Attendance` | attendance percentage — tied to an enrollment |

A student can be enrolled in multiple courses. Each enrollment can have multiple test results (midterm, final, quizzes, etc.) and one attendance record. A professor can teach multiple courses, but each course has at most one professor.

---

## Grade Calculation — How It Works

This is probably the most interesting part of the codebase.

**Course grade** = simple average of all test result percentages for that enrollment. If a student has a Midterm (85%) and a Final (92%), the course grade is 88.5%.

**Letter grades** follow a standard scale:

| Percentage | Letter | GPA |
|---|---|---|
| 93+ | A | 4.0 |
| 90–92 | A- | 3.7 |
| 87–89 | B+ | 3.3 |
| 83–86 | B | 3.0 |
| 80–82 | B- | 2.7 |
| 77–79 | C+ | 2.3 |
| 73–76 | C | 2.0 |
| 70–72 | C- | 1.7 |
| 67–69 | D+ | 1.3 |
| 63–66 | D | 1.0 |
| 60–62 | D- | 0.7 |
| Below 60 | F | 0.0 |

**Cumulative GPA** is weighted by credit hours:

```
GPA = Σ (grade points × credit hours) / Σ credit hours
```

**Attendance rule:** If a student's attendance drops below **75%** in any course, they automatically get an **F** in that course regardless of their test scores. Harsh, but fair.

---

## Tech Stack

| What | Why                                                                                                            |
|---|----------------------------------------------------------------------------------------------------------------|
| **Spring Boot 4.0.2** | Framework handles dependency injection, lifecycle, data access                                                 |
| **Spring Data JPA** | ORM layer, repositories, entity mapping, queries                                                               |
| **H2 Database** | Embedded file-based database. No setup needed, data persists in `./data/month1db`                              |
| **Lombok** | Less boilerplate. Generates getters, setters, constructors, etc.                                               |
| **Jansi 2.4.0** | ANSI color support in the terminal, makes the console output colorful. (Might not work in IntelliJ's terminal) |
| **Jakarta Validation** | Input validation on entities (email format, non-blank fields, etc.)                                            |
| **Java 21** | Language version                                                                                               |
| **Maven** | Build tool                                                                                                     |

---

## Project Structure

```
src/main/java/com/example/month1/
├── StudentManagementApp.java          # Spring Boot entry point
├── config/
│   └── DataSeeder.java                # Seeds sample data on first run
├── console/
│   ├── ConsoleRunner.java             # Main interactive loop & menu handling
│   └── ConsoleUI.java                 # All the pretty-printing (tables, cards, colors)
├── models/
│   ├── Student.java
│   ├── Professor.java
│   ├── Course.java
│   ├── Enrollment.java
│   ├── TestResult.java
│   └── Attendance.java
├── repositories/                      # Spring Data JPA repositories
│   ├── StudentRepository.java
│   ├── ProfessorRepository.java
│   ├── CourseRepository.java
│   ├── EnrollmentRepository.java
│   ├── TestResultRepository.java
│   └── AttendanceRepository.java
└── services/                          # Business logic
    ├── StudentService.java
    ├── ProfessorService.java
    ├── CourseService.java
    ├── EnrollmentService.java
    ├── TestResultService.java
    └── GradeCalculationService.java
```

---

## Prerequisites

- **Java 21** (or later) installed and on your PATH
- **Maven 3.8+** (or just use the included Maven wrapper: `mvnw` / `mvnw.cmd`)


---

## How to Run

**Clone and run:**

```bash
git clone https://gitlab.com/interns-at-centegy/studentmanagementconsoleapp_shahryar
cd first-spring-boot
```

On Windows:
```cmd
mvnw.cmd spring-boot:run
```

On macOS / Linux:
```bash
./mvnw spring-boot:run
```

Or, if you already have Maven installed globally:
```bash
mvn spring-boot:run
```

The app will start up, seed some sample data (first run only), and drop you into the main menu.

---

## What to Expect When You Run It

### First launch

On the very first run, the `DataSeeder` automatically populates the database with:

- **5 students** — Shahryar Khan, Arsal Naeem, Abdul Wasay, Hasnain Zaidi, Arham Javed
- **3 professors** — Badar Sami, Hussain Saleem, Mukesh Kumar Rathi
- **5 courses** — Intro to CS, Data Structures, Computer Logic Design, OOP Concepts, Operating Systems
- **7 enrollments** — various students in various courses
- **13 test results** — midterms, finals, quizzes, assignments spread across enrollments
- **Attendance records** — some healthy (92%, 88%), some borderline (78%), one failing (60%), one unrecorded

On subsequent runs, the database already has data, so seeding is skipped. Data persists in `./data/month1db`.

### The main menu

You'll see a colored banner saying **STUDENT MANAGEMENT SYSTEM**, followed by a dashboard with stat boxes showing counts of everything in the system. Then the main menu:

```
  [1] Student Management
  [2] Course Management
  [3] Enrollment Management
  [4] Test Results & Grades
  [5] Professor Management
  [6] Attendance Management
  [0] Exit
```

Pick a number, hit Enter. Each sub-menu lets you do CRUD operations (create, read, update, delete) on that entity, plus some extra stuff like viewing GPAs or attendance reports.

### Navigating around

Every sub-menu has a `[0] Back to Main Menu` option. You can always back out. The app validates your input — if you type something that isn't a number where a number is expected, it'll tell you and ask again instead of crashing.

### Some things to try

1. **Check a student's GPA** — go to Test Results & Grades → View Student's Cumulative GPA → pick student ID 1. You'll see a full report card with course grades, letter grades, GPA points per course, attendance status, and the cumulative GPA at the bottom.

2. **See the attendance fail rule in action** — Student ID 3 (Abdul Wasay) has 60% attendance in Data Structures. Despite scoring 92% on the midterm, their letter grade shows **F** because attendance is below 75%.

3. **Enroll a student in a new course** — Enrollment Management → Enroll Student in a Course. It shows you available students and courses so you don't have to guess IDs.

4. **Add a test result** — Test Results & Grades → Add Test Result. It walks you through picking a student, picking their enrollment, and entering the score. Then it immediately shows you the updated course grade.

5. **Professor workload** — Professor Management → View Professor Workload. Shows total credit hours a professor is teaching.

---

## Database

The app uses **H2** in file mode. The database file lives at `./data/month1db.mv.db`. 

If you want to start completely fresh, just delete that file and restart the app — the seeder will recreate everything.

H2 also comes with a web console (enabled in `application.properties`). If you ever want to poke around the raw data, you *could* enable a web server on Spring Boot and visit `/h2-console`, but since this is a pure console app, the terminal menus are the main way to interact with everything.

**Connection details** (if you ever need them):
- URL: `jdbc:h2:file:./data/month1db`
- Username: `sa`
- Password: *(empty)*

---

## Building a JAR

```bash
mvnw.cmd package       # Windows
./mvnw package          # macOS / Linux
```

This produces `target/first-spring-boot-0.0.1-SNAPSHOT.jar`. Run it with:

```bash
java -jar target/first-spring-boot-0.0.1-SNAPSHOT.jar
```

---

## Notes and Quirks

- The console UI uses **box-drawing characters** (┌─┐│└─┘) and **ANSI colors**. If your terminal doesn't support ANSI escape codes, the output will look messy. Windows Terminal, iTerm2, and most modern Linux terminals work fine. Old-school `cmd.exe` might not.

- **Jansi** is included specifically to make ANSI colors work properly on Windows.

- The `DataSeeder` runs with `@Order(1)` and the `ConsoleRunner` runs with `@Order(2)`, so data is always seeded before the menu appears.

- JPA is set to `ddl-auto=update`, meaning the schema is auto-managed. You don't need to run any SQL migrations.

- Deleting a student cascades to their enrollments, which cascades to test results and attendance records. Same idea for courses. So be careful with deletes — they're permanent.

---