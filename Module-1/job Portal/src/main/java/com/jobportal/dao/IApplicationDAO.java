package com.jobportal.dao;

import com.jobportal.entity.Application;
import java.util.List;

/**
 * IApplicationDAO — Interface Segregation Principle (ISP)
 *
 * Contains only operations specific to job applications.
 * Note: Does NOT extend GenericDAO to avoid duplicate implementation.
 */
public interface IApplicationDAO {
    /** Save a new application. */
    void save(Application application);
    
    /** Update an existing application. */
    void update(Application application);
    
    List<Application> findByJob(Long jobId);

    List<Application> findByJobSeeker(Long seekerId);

    void updateStatus(Long applicationId, String newStatus);
}
