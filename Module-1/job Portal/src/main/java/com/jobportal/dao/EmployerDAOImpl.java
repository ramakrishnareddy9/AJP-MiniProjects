package com.jobportal.dao;

import com.jobportal.entity.Employer;
import com.jobportal.entity.Job;
import com.jobportal.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class EmployerDAOImpl extends AbstractDAO<Employer, Long> implements IEmployerDAO {

    @Override
    public void save(Employer employer) {
        super.save(employer);
    }

    @Override
    public void update(Employer employer) {
        super.update(employer);
    }

    @Override
    public Employer findById(Long id) {
        return super.findById(id, Employer.class);
    }

    @Override
    public Employer findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Employer e WHERE e.email = :email", Employer.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }

    @Override
    public List<Job> findJobsByEmployer(Long employerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Job j WHERE j.employer.id = :eid", Job.class)
                    .setParameter("eid", employerId)
                    .list();
        }
    }
}
