package com.onlinecoursemanagement.service.impl;

import com.onlinecoursemanagement.entity.Course;
import com.onlinecoursemanagement.entity.Enrollment;
import com.onlinecoursemanagement.entity.Student;
import com.onlinecoursemanagement.repository.CourseRepository;
import com.onlinecoursemanagement.repository.EnrollmentRepository;
import com.onlinecoursemanagement.repository.StudentRepository;
import com.onlinecoursemanagement.service.EnrollmentService;

import java.util.List;

public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository,
            CourseRepository courseRepository,
            StudentRepository studentRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public void enrollStudent(Long courseId, Long studentId) {
        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new RuntimeException("Course not found with id: " + courseId);
        }

        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new RuntimeException("Student not found with id: " + studentId);
        }

        Enrollment existingEnrollment = enrollmentRepository.findByCourseIdAndStudentId(courseId, studentId);
        if (existingEnrollment != null) {
            throw new IllegalStateException("Student is already enrolled in this course");
        }

        if (course.isFull()) {
            throw new IllegalStateException("Course has reached full capacity");
        }

        Enrollment enrollment = new Enrollment(course, student);
        enrollmentRepository.save(enrollment);

        course.incrementEnrolledCount();
        courseRepository.update(course);
    }

    @Override
    public List<Student> getStudentsEnrolledInCourse(Long courseId) {
        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new RuntimeException("Course not found with id: " + courseId);
        }

        return enrollmentRepository.findStudentsByCourseId(courseId);
    }

    @Override
    public void unenrollStudent(Long courseId, Long studentId) {
        Enrollment enrollment = enrollmentRepository.findByCourseIdAndStudentId(courseId, studentId);
        if (enrollment == null) {
            throw new RuntimeException(
                    "Enrollment not found for course " + courseId + " and student " + studentId);
        }

        enrollmentRepository.delete(enrollment);

        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new RuntimeException("Course not found with id: " + courseId);
        }
        course.decrementEnrolledCount();
        courseRepository.update(course);
    }
}
