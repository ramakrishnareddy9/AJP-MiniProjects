package com.onlinecoursemanagement.service;

import com.onlinecoursemanagement.entity.Student;
import java.util.List;

public interface EnrollmentService {

    void enrollStudent(Long courseId, Long studentId);

    List<Student> getStudentsEnrolledInCourse(Long courseId);

    void unenrollStudent(Long courseId, Long studentId);
}
