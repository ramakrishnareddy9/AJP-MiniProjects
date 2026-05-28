package com.onlinecoursemanagement.service;

import com.onlinecoursemanagement.entity.Course;
import java.util.List;

public interface CourseService {

    Course addCourse(String title, String instructor, String description, Integer capacity);

    Course getCourseById(Long id);

    List<Course> getAllCourses();

    List<Course> getFullCapacityCourses();

    void updateCourse(Course course);

    void deleteCourse(Long id);
}
