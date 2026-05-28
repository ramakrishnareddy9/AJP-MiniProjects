package com.municipalcomplaintmanagementsystem.dao.impl;

import com.municipalcomplaintmanagementsystem.dao.CitizenDAO;
import com.municipalcomplaintmanagementsystem.entity.Citizen;
import com.municipalcomplaintmanagementsystem.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CitizenDAOImpl implements CitizenDAO {

    @Override
    public Citizen save(Citizen entity) {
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
            throw new RuntimeException("Error saving citizen: " + e.getMessage(), e);
        }
    }

    @Override
    public Citizen findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Citizen.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding citizen by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Citizen> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Citizen> query = session.createQuery("FROM Citizen", Citizen.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding all citizens: " + e.getMessage(), e);
        }
    }

    @Override
    public Citizen update(Citizen entity) {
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
            throw new RuntimeException("Error updating citizen: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Citizen citizen = session.get(Citizen.class, id);
            if (citizen != null) {
                session.remove(citizen);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting citizen: " + e.getMessage(), e);
        }
    }

    @Override
    public Citizen findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Citizen> query = session.createQuery(
                    "FROM Citizen c WHERE c.email = :email", Citizen.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } catch (Exception e) {
            throw new RuntimeException("Error finding citizen by email: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Citizen> findByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Citizen> query = session.createQuery(
                    "FROM Citizen c WHERE LOWER(c.name) LIKE LOWER(:name)", Citizen.class);
            query.setParameter("name", "%" + name + "%");
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error finding citizens by name: " + e.getMessage(), e);
        }
    }
}
