package com.onlinecoursemanagement.repository.impl;

import com.onlinecoursemanagement.entity.Student;
import com.onlinecoursemanagement.repository.StudentRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private final Session session;

    public StudentRepositoryImpl(Session session) {
        this.session = session;
    }

    @Override
    public Student save(Student entity) {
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
            throw new RuntimeException("Error saving student: " + e.getMessage(), e);
        }
    }

    @Override
    public Student findById(Long id) {
        try {
            return session.get(Student.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding student by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Student> findAll() {
        try {
            Query<Student> query = session.createQuery("FROM Student", Student.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error finding all students: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Student entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.merge(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error updating student: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Student entity) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.remove(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting student: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(Long id) {
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Student student = session.get(Student.class, id);
            if (student != null) {
                session.remove(student);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting student by id: " + e.getMessage(), e);
        }
    }

    @Override
    public Student findByEmail(String email) {
        try {
            Query<Student> query = session.createQuery(
                    "FROM Student s WHERE s.email = :email", Student.class);
            query.setParameter("email", email);
            List<Student> results = query.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } catch (Exception e) {
            throw new RuntimeException("Error finding student by email: " + e.getMessage(), e);
        }
    }
}
