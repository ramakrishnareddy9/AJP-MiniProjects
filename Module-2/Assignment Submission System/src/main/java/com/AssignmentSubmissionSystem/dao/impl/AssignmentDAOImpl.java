package com.AssignmentSubmissionSystem.dao.impl;

import com.AssignmentSubmissionSystem.dao.AssignmentDAO;
import com.AssignmentSubmissionSystem.model.Assignment;
import com.AssignmentSubmissionSystem.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AssignmentDAOImpl implements AssignmentDAO {

    @Override
    public void save(Assignment assignment) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(assignment);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Error saving assignment to database", e);
        }
    }

    @Override
    public List<Assignment> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.setDefaultReadOnly(true);
            return session.createQuery("from Assignment a order by a.id desc", Assignment.class)
                    .setCacheable(false)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error fetching assignments from database", e);
        }
    }
}
