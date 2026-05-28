package com.jobportal.dao;

import com.jobportal.entity.Application;
import com.jobportal.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ApplicationDAOImpl extends AbstractDAO<Application, Long> implements IApplicationDAO {

    @Override
    public void save(Application application) {
        super.save(application);
    }

    @Override
    public void update(Application application) {
        super.update(application);
    }

    @Override
    public List<Application> findByJob(Long jobId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Application a WHERE a.job.id = :jid", Application.class)
                    .setParameter("jid", jobId)
                    .list();
        }
    }

    @Override
    public List<Application> findByJobSeeker(Long seekerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Application a WHERE a.jobSeeker.id = :sid", Application.class)
                    .setParameter("sid", seekerId)
                    .list();
        }
    }

    @Override
    public void updateStatus(Long applicationId, String newStatus) {
        executeInTransaction(session -> {
            Application app = session.get(Application.class, applicationId);
            if (app != null) {
                app.setStatus(newStatus);
                session.update(app);
            }
        });
    }
}
