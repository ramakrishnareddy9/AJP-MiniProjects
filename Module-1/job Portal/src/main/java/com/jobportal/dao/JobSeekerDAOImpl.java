package com.jobportal.dao;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobSeeker;
import com.jobportal.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class JobSeekerDAOImpl extends AbstractDAO<JobSeeker, Long> implements IJobSeekerDAO {

    @Override
    public void save(JobSeeker seeker) {
        super.save(seeker);
    }

    @Override
    public void update(JobSeeker seeker) {
        super.update(seeker);
    }

    @Override
    public JobSeeker findById(Long id) {
        return super.findById(id, JobSeeker.class);
    }

    @Override
    public JobSeeker findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM JobSeeker j WHERE j.email = :email", JobSeeker.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }

    @Override
    public List<Application> findApplicationsBySeeker(Long seekerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Application a WHERE a.jobSeeker.id = :sid", Application.class)
                    .setParameter("sid", seekerId)
                    .list();
        }
    }

    @Override
    public List<Job> findAllJobs() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Job", Job.class).list();
        }
    }
}
