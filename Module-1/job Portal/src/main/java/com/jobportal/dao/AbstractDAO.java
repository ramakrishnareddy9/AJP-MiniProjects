package com.jobportal.dao;

import com.jobportal.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public abstract class AbstractDAO<T, ID> implements GenericDAO<T, ID> {

    @Override
    public void save(T entity) {
        executeInTransaction(session -> session.save(entity));
    }

    @Override
    public void update(T entity) {
        executeInTransaction(session -> session.update(entity));
    }

    @Override
    public void delete(ID id, Class<T> clazz) {
        executeInTransaction(session -> {
            T entity = session.get(clazz, (java.io.Serializable) id);
            if (entity != null) {
                session.delete(entity);
            }
        });
    }

    @Override
    public T findById(ID id, Class<T> clazz) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(clazz, (java.io.Serializable) id);
        }
    }

    @Override
    public List<T> findAll(Class<T> clazz) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM " + clazz.getSimpleName(), clazz).list();
        }
    }

    protected void executeInTransaction(SessionWork work) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            work.execute(session);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            throw new RuntimeException("Database operation failed", e);
        }
    }

    @FunctionalInterface
    protected interface SessionWork {
        void execute(Session session);
    }
}
