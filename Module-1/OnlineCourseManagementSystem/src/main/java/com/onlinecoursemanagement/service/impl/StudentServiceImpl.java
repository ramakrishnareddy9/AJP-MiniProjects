package com.onlinecoursemanagement.service.impl;

import com.onlinecoursemanagement.entity.Student;
import com.onlinecoursemanagement.repository.StudentRepository;
import com.onlinecoursemanagement.service.StudentService;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(String name, String email) {
        validateStudentData(name, email);
        checkEmailUniqueness(email);
        Student student = new Student(name, email);
        return studentRepository.save(student);
    }

    @Override
    public Student getStudentById(Long id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        return student;
    }

    @Override
    public Student getStudentByEmail(String email) {
        Student student = studentRepository.findByEmail(email);
        if (student == null) {
            throw new RuntimeException("Student not found with email: " + email);
        }
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public void updateStudent(Student student) {
        if (student.getId() == null) {
            throw new IllegalArgumentException("Student ID cannot be null for update");
        }
        studentRepository.update(student);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    private void validateStudentData(String name, String email) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Student email cannot be empty");
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    private void checkEmailUniqueness(String email) {
        Student student = studentRepository.findByEmail(email);
        if (student != null) {
            throw new IllegalArgumentException("Student with email " + email + " already exists");
        }
    }
}
