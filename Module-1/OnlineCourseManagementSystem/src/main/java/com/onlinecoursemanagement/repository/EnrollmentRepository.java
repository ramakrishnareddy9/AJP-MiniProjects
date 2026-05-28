package com.onlinecoursemanagement.repository;

import com.onlinecoursemanagement.entity.Enrollment;
import com.onlinecoursemanagement.entity.Student;
import java.util.List;

public interface EnrollmentRepository extends Repository<Enrollment, Long> {

    List<Student> findStudentsByCourseId(Long courseId);

    Enrollment findByCourseIdAndStudentId(Long courseId, Long studentId);

    List<Enrollment> findByStudentId(Long studentId);
}
