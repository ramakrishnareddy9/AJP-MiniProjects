package com.municipalcomplaintmanagementsystem.dao.impl;

import com.municipalcomplaintmanagementsystem.dao.ComplaintDAO;
import com.municipalcomplaintmanagementsystem.entity.Complaint;
import com.municipalcomplaintmanagementsystem.entity.ComplaintStatus;
import com.municipalcomplaintmanagementsystem.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ComplaintDAOImpl implements ComplaintDAO {

    @Override
    public Complaint save(Complaint entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(entity);
            transaction.commit();
            return entity;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error saving complaint: " + e.getMessage(), e);
        }
    }

    @Override
    public Complaint findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Complaint.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding complaint by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Complaint> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Complaint> query = session.createQuery(
                    "FROM Complaint c ORDER BY c.dateSubmitted DESC", Complaint.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding all complaints: " + e.getMessage(), e);
        }
    }

    @Override
    public Complaint update(Complaint entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(entity);
            transaction.commit();
            return entity;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error updating complaint: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Complaint complaint = session.get(Complaint.class, id);
            if (complaint != null) {
                session.remove(complaint);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting complaint: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Complaint> findByDepartmentId(Long departmentId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Complaint> query = session.createQuery(
                    "FROM Complaint c WHERE c.department.id = :departmentId ORDER BY c.dateSubmitted DESC",
                    Complaint.class);
            query.setParameter("departmentId", departmentId);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding complaints by department: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Complaint> findByCitizenId(Long citizenId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Complaint> query = session.createQuery(
                    "FROM Complaint c WHERE c.citizen.id = :citizenId ORDER BY c.dateSubmitted DESC",
                    Complaint.class);
            query.setParameter("citizenId", citizenId);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding complaints by citizen: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Complaint> findByStatus(ComplaintStatus status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Complaint> query = session.createQuery(
                    "FROM Complaint c WHERE c.status = :status ORDER BY c.dateSubmitted DESC",
                    Complaint.class);
            query.setParameter("status", status);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding complaints by status: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Complaint> findByDepartmentIdAndStatus(Long departmentId, ComplaintStatus status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Complaint> query = session.createQuery(
                    "FROM Complaint c WHERE c.department.id = :departmentId AND c.status = :status ORDER BY c.dateSubmitted DESC",
                    Complaint.class);
            query.setParameter("departmentId", departmentId);
            query.setParameter("status", status);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding complaints by department and status: " + e.getMessage(), e);
        }
    }
}
