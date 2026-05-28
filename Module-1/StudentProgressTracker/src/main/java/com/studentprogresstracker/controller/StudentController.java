package com.studentprogresstracker.controller;

import com.studentprogresstracker.model.Student;
import com.studentprogresstracker.report.ReportGenerator;
import com.studentprogresstracker.service.StudentService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentController {

    private final StudentService service;
    private final ReportGenerator reportGenerator;
    private final Scanner scanner;

    private static final String DEFAULT_REPORT_PATH = "StudentPerformanceReport.txt";

    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String GREEN = "\u001B[32m";
    private static final String CYAN = "\u001B[36m";
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";

    public StudentController(StudentService service,
            ReportGenerator reportGenerator,
            Scanner scanner) {
        this.service = service;
        this.reportGenerator = reportGenerator;
        this.scanner = scanner;
    }

    public void run() {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleRegisterStudent();
                    break;
                case "2":
                    handleAddScore();
                    break;
                case "3":
                    handleViewStudent();
                    break;
                case "4":
                    handleViewAllStudents();
                    break;
                case "5":
                    handleGenerateReport();
                    break;
                case "6":
                    running = false;
                    goodbye();
                    break;
                default:
                    printError("Invalid option. Please choose 1–6.");
            }
        }
    }

    private void handleRegisterStudent() {
        System.out.print(CYAN + "\n  Enter student name: " + RESET);
        String name = scanner.nextLine().trim();
        try {
            Student s = service.registerStudent(name);
            printSuccess("Student '" + s.getName() + "' registered successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            printError(e.getMessage());
        }
    }

    private void handleAddScore() {
        System.out.print(CYAN + "\n  Enter student name: " + RESET);
        String name = scanner.nextLine().trim();

        System.out.print(CYAN + "  Enter score (0–100): " + RESET);
        String raw = scanner.nextLine().trim();
        try {
            double score = Double.parseDouble(raw);
            service.addScore(name, score);
            printSuccess("Score " + score + " added for '" + name + "'.");
        } catch (NumberFormatException e) {
            printError("Invalid number: '" + raw + "'. Please enter a numeric value.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            printError(e.getMessage());
        }
    }

    private void handleViewStudent() {
        System.out.print(CYAN + "\n  Enter student name: " + RESET);
        String name = scanner.nextLine().trim();

        Optional<Student> opt = service.findStudent(name);
        if (opt.isEmpty()) {
            printError("Student '" + name + "' not found.");
            return;
        }
        Student s = opt.get();
        System.out.println();
        System.out.println(BOLD + "  ── Student Details ─────────────────────" + RESET);
        System.out.printf("  Name    : %s%n", s.getName());
        System.out.printf("  Scores  : %s%n", s.getScores());
        System.out.printf("  Average : %.2f%n", s.getAverageScore());
        System.out.printf("  Max     : %.2f%n", s.getMaxScore());
        System.out.printf("  Min     : %.2f%n", s.getMinScore());
        System.out.printf("  Grade   : %s%n", s.getGrade());
        System.out.println(BOLD + "  ─────────────────────────────────────────" + RESET);
    }

    private void handleViewAllStudents() {
        List<Student> students = service.getAllStudentsSortedByPerformance();
        if (students.isEmpty()) {
            printError("No students registered yet.");
            return;
        }
        System.out.println();
        System.out.println(BOLD + "  ── All Students (Best → Worst) ──────────" + RESET);
        System.out.printf("  %-4s  %-20s  %-8s  %s%n", "Rank", "Name", "Average", "Grade");
        System.out.println("  " + "-".repeat(42));
        int rank = 1;
        for (Student s : students) {
            System.out.printf("  %-4d  %-20s  %-8.2f  %s%n",
                    rank++, s.getName(), s.getAverageScore(), s.getGrade());
        }
        System.out.println(BOLD + "  ─────────────────────────────────────────" + RESET);
        System.out.printf("  Total students: %d%n%n", service.getTotalStudents());
    }

    private void handleGenerateReport() {
        List<Student> students = service.getAllStudentsSortedByPerformance();
        if (students.isEmpty()) {
            printError("No students to report on. Register and score students first.");
            return;
        }
        System.out.print(CYAN
                + "\n  Enter report file path (press Enter for default '"
                + DEFAULT_REPORT_PATH + "'): " + RESET);
        String path = scanner.nextLine().trim();
        if (path.isEmpty())
            path = DEFAULT_REPORT_PATH;

        try {
            reportGenerator.generate(students, path);
            printSuccess("Report saved to: " + path);
        } catch (IOException e) {
            printError("Failed to write report: " + e.getMessage());
        }
    }

    private void printBanner() {
        System.out.println();
        System.out.println(BOLD + CYAN + "  ╔══════════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + CYAN + "  ║      STUDENT PROGRESS TRACKER v1.0          ║" + RESET);
        System.out.println(BOLD + CYAN + "  ║  Subjects: AJP | SE | CNS | CSA | PDC | CP  ║" + RESET);
        System.out.println(BOLD + CYAN + "  ╚══════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    private void printMenu() {
        System.out.println(YELLOW + "\n  ┌─ MENU ───────────────────────────────────┐" + RESET);
        System.out.println(YELLOW + "  │  1. Register New Student                  │" + RESET);
        System.out.println(YELLOW + "  │  2. Add Test Score                        │" + RESET);
        System.out.println(YELLOW + "  │  3. View Student Details                  │" + RESET);
        System.out.println(YELLOW + "  │  4. View All Students (Sorted)            │" + RESET);
        System.out.println(YELLOW + "  │  5. Generate Performance Report File      │" + RESET);
        System.out.println(YELLOW + "  │  6. Exit                                  │" + RESET);
        System.out.println(YELLOW + "  └───────────────────────────────────────────┘" + RESET);
        System.out.print("  " + BOLD + "Choice: " + RESET);
    }

    private void printSuccess(String msg) {
        System.out.println(GREEN + "\n  ✔ " + msg + RESET);
    }

    private void printError(String msg) {
        System.out.println(RED + "\n  ✘ ERROR: " + msg + RESET);
    }

    private void goodbye() {
        System.out.println(CYAN + "\n  Goodbye! Keep tracking progress. 🎓\n" + RESET);
    }
}
