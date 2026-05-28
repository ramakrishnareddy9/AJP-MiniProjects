package com.jobportal.service;

import com.jobportal.dao.ApplicationDAOImpl;
import com.jobportal.dao.IApplicationDAO;
import com.jobportal.entity.Application;

import java.util.List;

public class ApplicationServiceImpl implements IApplicationService {

    private final IApplicationDAO applicationDAO;

    public ApplicationServiceImpl() {
        this.applicationDAO = new ApplicationDAOImpl();
    }

    public ApplicationServiceImpl(IApplicationDAO applicationDAO) {
        this.applicationDAO = applicationDAO;
    }

    @Override
    public List<Application> getApplicationsForJob(Long jobId) {
        return applicationDAO.findByJob(jobId);
    }

    @Override
    public void updateStatus(Long applicationId, String newStatus) {
        if (!newStatus.matches("Applied|Shortlisted|Accepted|Rejected")) {
            throw new IllegalArgumentException("Invalid status: " + newStatus);
        }
        applicationDAO.updateStatus(applicationId, newStatus);
    }
}
