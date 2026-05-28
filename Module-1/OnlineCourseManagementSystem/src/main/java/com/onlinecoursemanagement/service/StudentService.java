package com.onlinecoursemanagement.service;

import com.onlinecoursemanagement.entity.Student;
import java.util.List;

public interface StudentService {

    Student addStudent(String name, String email);

    Student getStudentById(Long id);

    Student getStudentByEmail(String email);

    List<Student> getAllStudents();

    void updateStudent(Student student);

    void deleteStudent(Long id);
}
