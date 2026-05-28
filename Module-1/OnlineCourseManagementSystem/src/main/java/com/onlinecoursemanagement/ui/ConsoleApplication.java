package com.onlinecoursemanagement.ui;

import com.onlinecoursemanagement.entity.Course;
import com.onlinecoursemanagement.entity.Student;
import com.onlinecoursemanagement.repository.CourseRepository;
import com.onlinecoursemanagement.repository.EnrollmentRepository;
import com.onlinecoursemanagement.repository.StudentRepository;
import com.onlinecoursemanagement.repository.impl.CourseRepositoryImpl;
import com.onlinecoursemanagement.repository.impl.EnrollmentRepositoryImpl;
import com.onlinecoursemanagement.repository.impl.StudentRepositoryImpl;
import com.onlinecoursemanagement.service.CourseService;
import com.onlinecoursemanagement.service.EnrollmentService;
import com.onlinecoursemanagement.service.StudentService;
import com.onlinecoursemanagement.service.impl.CourseServiceImpl;
import com.onlinecoursemanagement.service.impl.EnrollmentServiceImpl;
import com.onlinecoursemanagement.service.impl.StudentServiceImpl;
import com.onlinecoursemanagement.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {

    private final Scanner scanner;
    private final CourseService courseService;
    private final StudentService studentService;
    private final EnrollmentService enrollmentService;
    private final Session session;

    public ConsoleApplication() {
        this.scanner = new Scanner(System.in);
        this.session = HibernateUtil.getSessionFactory().openSession();

        CourseRepository courseRepository = new CourseRepositoryImpl(session);
        StudentRepository studentRepository = new StudentRepositoryImpl(session);
        EnrollmentRepository enrollmentRepository = new EnrollmentRepositoryImpl(session);

        this.courseService = new CourseServiceImpl(courseRepository);
        this.studentService = new StudentServiceImpl(studentRepository);
        this.enrollmentService = new EnrollmentServiceImpl(enrollmentRepository, courseRepository, studentRepository);
    }

    public void start() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   ONLINE COURSE MANAGEMENT SYSTEM                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1 -> handleCourseManagement();
                    case 2 -> handleStudentManagement();
                    case 3 -> handleEnrollmentManagement();
                    case 4 -> handleReports();
                    case 5 -> {
                        running = false;
                        System.out.println("\nThank you for using the Course Management System!");
                    }
                    default -> System.out.println("\nInvalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }

        cleanup();
    }

    private void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    MAIN MENU                           ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Course Management                                  ║");
        System.out.println("║  2. Student Management                                 ║");
        System.out.println("║  3. Enrollment Management                              ║");
        System.out.println("║  4. Reports                                            ║");
        System.out.println("║  5. Exit                                               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    private void handleCourseManagement() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              COURSE MANAGEMENT                         ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Course                                     ║");
        System.out.println("║  2. View All Courses                                   ║");
        System.out.println("║  3. View Course Details                                ║");
        System.out.println("║  4. Delete Course                                      ║");
        System.out.println("║  5. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> addNewCourse();
            case 2 -> viewAllCourses();
            case 3 -> viewCourseDetails();
            case 4 -> deleteCourse();
            case 5 -> {
            }
            default -> System.out.println("\nInvalid choice.");
        }
    }

    private void addNewCourse() {
        System.out.println("\n--- Add New Course ---");
        String title = getStringInput("Enter course title: ");
        String instructor = getStringInput("Enter instructor name: ");
        String description = getStringInput("Enter course description: ");
        Integer capacity = getIntInput("Enter course capacity: ");

        Course course = courseService.addCourse(title, instructor, description, capacity);
        System.out.println("\n✓ Course added successfully!");
        System.out.println("  Course ID: " + course.getId());
        System.out.println("  Title: " + course.getTitle());
    }

    private void viewAllCourses() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              ALL COURSES                                   ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════╣");

        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("║  No courses available.                                                     ║");
        } else {
            System.out.printf("║ %-4s | %-25s | %-20s | %-6s | %-6s ║%n",
                    "ID", "Title", "Instructor", "Enroll", "Capac.");
            System.out.println("╠════════════════════════════════════════════════════════════════════════════╣");

            for (Course course : courses) {
                String title = truncate(course.getTitle(), 25);
                String instructor = truncate(course.getInstructor(), 20);
                System.out.printf("║ %-4d | %-25s | %-20s | %-6d | %-6d ║%n",
                        course.getId(), title, instructor,
                        course.getEnrolledCount(), course.getCapacity());
            }
        }

        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
    }

    private void viewCourseDetails() {
        Long courseId = getLongInput("Enter course ID: ");
        Course course = courseService.getCourseById(courseId);

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                  COURSE DETAILS                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("  ID: " + course.getId());
        System.out.println("  Title: " + course.getTitle());
        System.out.println("  Instructor: " + course.getInstructor());
        System.out.println("  Description: " + course.getDescription());
        System.out.println("  Capacity: " + course.getCapacity());
        System.out.println("  Enrolled: " + course.getEnrolledCount());
        System.out.println("  Available Seats: " + (course.getCapacity() - course.getEnrolledCount()));
        System.out.println("  Status: " + (course.isFull() ? "FULL" : "OPEN"));
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    private void deleteCourse() {
        Long courseId = getLongInput("Enter course ID to delete: ");
        String confirm = getStringInput("Are you sure? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            courseService.deleteCourse(courseId);
            System.out.println("\n✓ Course deleted successfully!");
        } else {
            System.out.println("\nDeletion cancelled.");
        }
    }

    private void handleStudentManagement() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              STUDENT MANAGEMENT                        ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Add New Student                                    ║");
        System.out.println("║  2. View All Students                                  ║");
        System.out.println("║  3. View Student Details                               ║");
        System.out.println("║  4. Delete Student                                     ║");
        System.out.println("║  5. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> addNewStudent();
            case 2 -> viewAllStudents();
            case 3 -> viewStudentDetails();
            case 4 -> deleteStudent();
            case 5 -> {
            }
            default -> System.out.println("\nInvalid choice.");
        }
    }

    private void addNewStudent() {
        System.out.println("\n--- Add New Student ---");
        String name = getStringInput("Enter student name: ");
        String email = getStringInput("Enter student email: ");

        Student student = studentService.addStudent(name, email);
        System.out.println("\n✓ Student added successfully!");
        System.out.println("  Student ID: " + student.getId());
        System.out.println("  Name: " + student.getName());
        System.out.println("  Email: " + student.getEmail());
    }

    private void viewAllStudents() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        ALL STUDENTS                              ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");

        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("║  No students available.                                          ║");
        } else {
            System.out.printf("║ %-4s | %-25s | %-30s ║%n", "ID", "Name", "Email");
            System.out.println("╠══════════════════════════════════════════════════════════════════╣");

            for (Student student : students) {
                String name = truncate(student.getName(), 25);
                String email = truncate(student.getEmail(), 30);
                System.out.printf("║ %-4d | %-25s | %-30s ║%n",
                        student.getId(), name, email);
            }
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
    }

    private void viewStudentDetails() {
        Long studentId = getLongInput("Enter student ID: ");
        Student student = studentService.getStudentById(studentId);

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                  STUDENT DETAILS                       ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("  ID: " + student.getId());
        System.out.println("  Name: " + student.getName());
        System.out.println("  Email: " + student.getEmail());
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    private void deleteStudent() {
        Long studentId = getLongInput("Enter student ID to delete: ");
        String confirm = getStringInput("Are you sure? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            studentService.deleteStudent(studentId);
            System.out.println("\n✓ Student deleted successfully!");
        } else {
            System.out.println("\nDeletion cancelled.");
        }
    }

    private void handleEnrollmentManagement() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║            ENROLLMENT MANAGEMENT                       ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Enroll Student in Course                           ║");
        System.out.println("║  2. Unenroll Student from Course                       ║");
        System.out.println("║  3. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> enrollStudent();
            case 2 -> unenrollStudent();
            case 3 -> {
            }
            default -> System.out.println("\nInvalid choice.");
        }
    }

    private void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");
        Long courseId = getLongInput("Enter course ID: ");
        Long studentId = getLongInput("Enter student ID: ");

        enrollmentService.enrollStudent(courseId, studentId);
        System.out.println("\n✓ Student enrolled successfully!");
        System.out.println("  Course capacity has been updated.");
    }

    private void unenrollStudent() {
        System.out.println("\n--- Unenroll Student from Course ---");
        Long courseId = getLongInput("Enter course ID: ");
        Long studentId = getLongInput("Enter student ID: ");

        enrollmentService.unenrollStudent(courseId, studentId);
        System.out.println("\n✓ Student unenrolled successfully!");
        System.out.println("  Course capacity has been updated.");
    }

    private void handleReports() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                     REPORTS                            ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Students Enrolled in a Course                      ║");
        System.out.println("║  2. Courses at Full Capacity                           ║");
        System.out.println("║  3. Back to Main Menu                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> viewStudentsInCourse();
            case 2 -> viewFullCapacityCourses();
            case 3 -> {
            }
            default -> System.out.println("\nInvalid choice.");
        }
    }

    private void viewStudentsInCourse() {
        Long courseId = getLongInput("Enter course ID: ");
        Course course = courseService.getCourseById(courseId);
        List<Student> students = enrollmentService.getStudentsEnrolledInCourse(courseId);

        System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║              STUDENTS ENROLLED IN COURSE                         ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        System.out.println("  Course: " + course.getTitle());
        System.out.println("  Instructor: " + course.getInstructor());
        System.out.println("  Total Enrolled: " + students.size());
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");

        if (students.isEmpty()) {
            System.out.println("║  No students enrolled in this course.                            ║");
        } else {
            System.out.printf("║ %-4s | %-25s | %-30s ║%n", "ID", "Name", "Email");
            System.out.println("╠══════════════════════════════════════════════════════════════════╣");

            for (Student student : students) {
                String name = truncate(student.getName(), 25);
                String email = truncate(student.getEmail(), 30);
                System.out.printf("║ %-4d | %-25s | %-30s ║%n",
                        student.getId(), name, email);
            }
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
    }

    private void viewFullCapacityCourses() {
        List<Course> fullCourses = courseService.getFullCapacityCourses();

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         COURSES AT FULL CAPACITY                           ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════╣");

        if (fullCourses.isEmpty()) {
            System.out.println("║  No courses at full capacity.                                              ║");
        } else {
            System.out.printf("║ %-4s | %-25s | %-20s | %-6s | %-6s ║%n",
                    "ID", "Title", "Instructor", "Enroll", "Capac.");
            System.out.println("╠════════════════════════════════════════════════════════════════════════════╣");

            for (Course course : fullCourses) {
                String title = truncate(course.getTitle(), 25);
                String instructor = truncate(course.getInstructor(), 20);
                System.out.printf("║ %-4d | %-25s | %-20s | %-6d | %-6d ║%n",
                        course.getId(), title, instructor,
                        course.getEnrolledCount(), course.getCapacity());
            }
        }

        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private String truncate(String str, int length) {
        if (str == null)
            return "";
        return str.length() > length ? str.substring(0, length - 3) + "..." : str;
    }

    private void cleanup() {
        if (session != null && session.isOpen()) {
            session.close();
        }
        if (scanner != null) {
            scanner.close();
        }
        HibernateUtil.shutdown();
    }
}
