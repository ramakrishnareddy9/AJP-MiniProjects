package com.studentprogresstracker.service;

import com.studentprogresstracker.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student registerStudent(String name);

    void addScore(String name, double score);

    double getAverageScore(String name);

    Optional<Student> findStudent(String name);

    List<Student> getAllStudentsSortedByPerformance();

    int getTotalStudents();
}
