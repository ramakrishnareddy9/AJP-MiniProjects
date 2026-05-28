package com.onlinecoursemanagement.repository.impl;

import com.onlinecoursemanagement.entity.Course;
import com.onlinecoursemanagement.repository.CourseRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CourseRepositoryImpl implements CourseRepository {

    private final Session session;

    public CourseRepositoryImpl(Session session) {
        this.session = session;
    }

    @Override
    public Course save(Course entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.persist(entity);
            transaction.commit();
            return entity;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error saving course: " + e.getMessage(), e);
        }
    }

    @Override
    public Course findById(Long id) {
        try {
            return session.get(Course.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding course by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Course> findAll() {
        try {
            Query<Course> query = session.createQuery("FROM Course", Course.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error finding all courses: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Course entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.merge(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error updating course: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Course entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.remove(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting course: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(Long id) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Course course = session.get(Course.class, id);
            if (course != null) {
                session.remove(course);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting course by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Course> findFullCapacityCourses() {
        try {
            Query<Course> query = session.createQuery(
                    "FROM Course c WHERE c.enrolledCount >= c.capacity", Course.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error finding full capacity courses: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Course> findByInstructor(String instructor) {
        try {
            Query<Course> query = session.createQuery(
                    "FROM Course c WHERE c.instructor = :instructor", Course.class);
            query.setParameter("instructor", instructor);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error finding courses by instructor: " + e.getMessage(), e);
        }
    }
}
