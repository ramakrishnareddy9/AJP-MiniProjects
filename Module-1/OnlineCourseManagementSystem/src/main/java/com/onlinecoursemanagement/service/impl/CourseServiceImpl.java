package com.onlinecoursemanagement.service.impl;

import com.onlinecoursemanagement.entity.Course;
import com.onlinecoursemanagement.repository.CourseRepository;
import com.onlinecoursemanagement.service.CourseService;

import java.util.List;

public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course addCourse(String title, String instructor, String description, Integer capacity) {
        validateCourseData(title, instructor, capacity);
        Course course = new Course(title, instructor, description, capacity);
        return courseRepository.save(course);
    }

    @Override
    public Course getCourseById(Long id) {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        return course;
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> getFullCapacityCourses() {
        return courseRepository.findFullCapacityCourses();
    }

    @Override
    public void updateCourse(Course course) {
        if (course.getId() == null) {
            throw new IllegalArgumentException("Course ID cannot be null for update");
        }
        courseRepository.update(course);
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    private void validateCourseData(String title, String instructor, Integer capacity) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty");
        }
        if (capacity == null || capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
    }
}
