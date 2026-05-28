package com.onlinecoursemanagement.repository;

import com.onlinecoursemanagement.entity.Student;

public interface StudentRepository extends Repository<Student, Long> {

    Student findByEmail(String email);
}
