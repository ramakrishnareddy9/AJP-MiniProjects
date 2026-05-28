package com.jobportal.service;

import com.jobportal.dao.EmployerDAOImpl;
import com.jobportal.dao.IEmployerDAO;
import com.jobportal.dao.IJobDAO;
import com.jobportal.dao.JobDAOImpl;
import com.jobportal.entity.Employer;
import com.jobportal.entity.Job;

import java.util.List;

public class EmployerServiceImpl implements IEmployerService {

    private final IEmployerDAO employerDAO;
    private final IJobDAO jobDAO;

    public EmployerServiceImpl() {
        this.employerDAO = new EmployerDAOImpl();
        this.jobDAO = new JobDAOImpl();
    }

    public EmployerServiceImpl(IEmployerDAO employerDAO, IJobDAO jobDAO) {
        this.employerDAO = employerDAO;
        this.jobDAO = jobDAO;
    }

    @Override
    public boolean register(String name, String email, String password, String companyName) {
        if (employerDAO.findByEmail(email) != null) {
            return false;
        }
        Employer employer = new Employer(name, email, password, companyName);
        employerDAO.save(employer);
        return true;
    }

    @Override
    public Employer login(String email, String password) {
        Employer employer = employerDAO.findByEmail(email);
        if (employer != null && employer.getPassword().equals(password)) {
            return employer;
        }
        return null;
    }

    @Override
    public void postJob(String title, String description, String location, Double salary, Long employerId) {
        Employer employer = employerDAO.findById(employerId);
        if (employer == null) {
            throw new IllegalArgumentException("Employer not found: " + employerId);
        }
        Job job = new Job(title, description, location, salary, employer);
        jobDAO.save(job);
    }

    @Override
    public List<Job> getMyJobs(Long employerId) {
        return employerDAO.findJobsByEmployer(employerId);
    }

    @Override
    public Employer getById(Long id) {
        return employerDAO.findById(id);
    }
}
