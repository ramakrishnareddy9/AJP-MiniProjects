package com.jobportal.dao;

import com.jobportal.entity.Job;
import com.jobportal.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class JobDAOImpl extends AbstractDAO<Job, Long> implements IJobDAO {

    @Override
    public void save(Job job) {
        super.save(job);
    }

    @Override
    public void update(Job job) {
        super.update(job);
    }

    @Override
    public Job findById(Long id) {
        return super.findById(id, Job.class);
    }

    @Override
    public List<Job> findAllOrderedByNewest() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Job j ORDER BY j.id DESC", Job.class).list();
        }
    }
}
