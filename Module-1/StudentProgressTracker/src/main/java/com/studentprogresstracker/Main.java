package com.studentprogresstracker;

import com.studentprogresstracker.controller.StudentController;
import com.studentprogresstracker.report.FileReportGenerator;
import com.studentprogresstracker.repository.InMemoryStudentRepository;
import com.studentprogresstracker.repository.StudentRepository;
import com.studentprogresstracker.service.StudentService;
import com.studentprogresstracker.service.StudentServiceImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StudentRepository repository = new InMemoryStudentRepository();
        StudentService service = new StudentServiceImpl(repository);
        FileReportGenerator reportGen = new FileReportGenerator();
        Scanner scanner = new Scanner(System.in);
        StudentController controller = new StudentController(service, reportGen, scanner);
        controller.run();
        scanner.close();
    }
}
