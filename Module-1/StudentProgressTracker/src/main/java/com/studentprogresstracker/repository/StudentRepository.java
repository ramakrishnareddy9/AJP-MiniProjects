package com.studentprogresstracker.repository;

import com.studentprogresstracker.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    void save(Student student);

    Optional<Student> findByName(String name);

    List<Student> findAll();

    boolean exists(String name);

    int count();
}
