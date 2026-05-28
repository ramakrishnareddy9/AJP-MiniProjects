package com.jobportal.dao;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobSeeker;
import java.util.List;

/**
 * IJobSeekerDAO — Interface Segregation Principle (ISP)
 *
 * Contains only operations specific to job seekers.
 * Note: Does NOT extend GenericDAO to avoid duplicate implementation.
 */
public interface IJobSeekerDAO {
    /** Save a new job seeker. */
    void save(JobSeeker seeker);
    
    /** Update an existing job seeker. */
    void update(JobSeeker seeker);
    
    /** Find job seeker by id. */
    JobSeeker findById(Long id);
    
    JobSeeker findByEmail(String email);

    List<Application> findApplicationsBySeeker(Long seekerId);

    List<Job> findAllJobs();
}
