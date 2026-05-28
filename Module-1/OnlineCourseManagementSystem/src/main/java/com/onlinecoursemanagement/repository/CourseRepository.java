package com.onlinecoursemanagement.repository;

import com.onlinecoursemanagement.entity.Course;
import java.util.List;

public interface CourseRepository extends Repository<Course, Long> {

    List<Course> findFullCapacityCourses();

    List<Course> findByInstructor(String instructor);
}
