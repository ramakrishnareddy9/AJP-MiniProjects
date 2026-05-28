package com.jobportal.service;

import com.jobportal.dao.ApplicationDAOImpl;
import com.jobportal.dao.IApplicationDAO;
import com.jobportal.dao.IJobDAO;
import com.jobportal.dao.IJobSeekerDAO;
import com.jobportal.dao.JobDAOImpl;
import com.jobportal.dao.JobSeekerDAOImpl;
import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobSeeker;

import java.util.List;

public class JobSeekerServiceImpl implements IJobSeekerService {

    private final IJobSeekerDAO seekerDAO;
    private final IApplicationDAO applicationDAO;
    private final IJobDAO jobDAO;

    public JobSeekerServiceImpl() {
        this.seekerDAO = new JobSeekerDAOImpl();
        this.applicationDAO = new ApplicationDAOImpl();
        this.jobDAO = new JobDAOImpl();
    }

    public JobSeekerServiceImpl(IJobSeekerDAO seekerDAO, IApplicationDAO applicationDAO, IJobDAO jobDAO) {
        this.seekerDAO = seekerDAO;
        this.applicationDAO = applicationDAO;
        this.jobDAO = jobDAO;
    }

    @Override
    public boolean register(String name, String email, String password) {
        if (seekerDAO.findByEmail(email) != null) {
            return false;
        }
        JobSeeker seeker = new JobSeeker(name, email, password);
        seekerDAO.save(seeker);
        return true;
    }

    @Override
    public JobSeeker login(String email, String password) {
        JobSeeker seeker = seekerDAO.findByEmail(email);
        if (seeker != null && seeker.getPassword().equals(password)) {
            return seeker;
        }
        return null;
    }

    @Override
    public List<Job> browseJobs() {
        return seekerDAO.findAllJobs();
    }

    @Override
    public boolean applyForJob(Long jobId, Long seekerId) {
        List<Application> existing = applicationDAO.findByJobSeeker(seekerId);
        boolean alreadyApplied = existing.stream()
                .anyMatch(a -> a.getJob().getId().equals(jobId));
        if (alreadyApplied) {
            return false;
        }
        JobSeeker seeker = seekerDAO.findById(seekerId);
        Job job = jobDAO.findById(jobId);
        if (job == null) {
            throw new IllegalArgumentException("Job not found: " + jobId);
        }
        Application application = new Application(job, seeker);
        applicationDAO.save(application);
        return true;
    }

    @Override
    public List<Application> getMyApplications(Long seekerId) {
        return applicationDAO.findByJobSeeker(seekerId);
    }

    @Override
    public JobSeeker getById(Long id) {
        return seekerDAO.findById(id);
    }
}
