package com.jobportal.dao;

import com.jobportal.entity.Job;
import java.util.List;

/**
 * IJobDAO — Interface Segregation Principle (ISP)
 *
 * Contains only operations specific to jobs.
 * Note: Does NOT extend GenericDAO to avoid duplicate implementation.
 */
public interface IJobDAO {
    /** Save a new job. */
    void save(Job job);
    
    /** Update an existing job. */
    void update(Job job);
    
    Job findById(Long id);

    List<Job> findAllOrderedByNewest();
}
