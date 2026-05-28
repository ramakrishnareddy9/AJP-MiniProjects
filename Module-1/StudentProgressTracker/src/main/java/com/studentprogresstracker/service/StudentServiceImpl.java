package com.studentprogresstracker.service;

import com.studentprogresstracker.model.Student;
import com.studentprogresstracker.repository.StudentRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository must not be null.");
        }
        this.repository = repository;
    }

    @Override
    public Student registerStudent(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be blank.");
        }
        if (repository.exists(name)) {
            throw new IllegalStateException(
                    "Student '" + name.trim() + "' is already registered.");
        }
        Student student = new Student(name.trim());
        repository.save(student);
        return student;
    }

    @Override
    public void addScore(String name, double score) {
        Student student = findOrThrow(name);
        student.addScore(score);
    }

    @Override
    public double getAverageScore(String name) {
        return findOrThrow(name).getAverageScore();
    }

    @Override
    public Optional<Student> findStudent(String name) {
        return repository.findByName(name);
    }

    @Override
    public List<Student> getAllStudentsSortedByPerformance() {
        return repository.findAll()
                .stream()
                .sorted(Comparator
                        .comparingDouble(Student::getAverageScore).reversed()
                        .thenComparing(Student::getName))
                .collect(Collectors.toList());
    }

    @Override
    public int getTotalStudents() {
        return repository.count();
    }

    private Student findOrThrow(String name) {
        return repository.findByName(name)
                .orElseThrow(() -> new IllegalStateException(
                        "Student '" + name + "' not found. Register them first."));
    }
}
