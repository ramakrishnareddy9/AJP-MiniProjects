package com.onlinecoursemanagement.repository.impl;

import com.onlinecoursemanagement.entity.Enrollment;
import com.onlinecoursemanagement.entity.Student;
import com.onlinecoursemanagement.repository.EnrollmentRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    private final Session session;

    public EnrollmentRepositoryImpl(Session session) {
        this.session = session;
    }

    @Override
    public Enrollment save(Enrollment entity) {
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
            throw new RuntimeException("Error saving enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public Enrollment findById(Long id) {
        try {
            return session.get(Enrollment.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding enrollment by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Enrollment> findAll() {
        try {
            Query<Enrollment> query = session.createQuery("FROM Enrollment", Enrollment.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error finding all enrollments: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Enrollment entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.merge(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error updating enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Enrollment entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.remove(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(Long id) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Enrollment enrollment = session.get(Enrollment.class, id);
            if (enrollment != null) {
                session.remove(enrollment);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting enrollment by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Student> findStudentsByCourseId(Long courseId) {
        try {
            Query<Enrollment> query = session.createQuery(
                    "FROM Enrollment e JOIN FETCH e.student WHERE e.course.id = :courseId",
                    Enrollment.class);
            query.setParameter("courseId", courseId);
            return query.getResultList().stream()
                    .map(Enrollment::getStudent)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error finding students by course id: " + e.getMessage(), e);
        }
    }

    @Override
    public Enrollment findByCourseIdAndStudentId(Long courseId, Long studentId) {
        try {
            Query<Enrollment> query = session.createQuery(
                    "FROM Enrollment e WHERE e.course.id = :courseId AND e.student.id = :studentId",
                    Enrollment.class);
            query.setParameter("courseId", courseId);
            query.setParameter("studentId", studentId);
            List<Enrollment> results = query.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } catch (Exception e) {
            throw new RuntimeException("Error finding enrollment by course and student: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        try {
            Query<Enrollment> query = session.createQuery(
                    "FROM Enrollment e JOIN FETCH e.course WHERE e.student.id = :studentId",
                    Enrollment.class);
            query.setParameter("studentId", studentId);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error finding enrollments by student id: " + e.getMessage(), e);
        }
    }
}
