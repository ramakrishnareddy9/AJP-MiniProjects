package com.jobportal.dao;

import com.jobportal.entity.Employer;
import com.jobportal.entity.Job;
import java.util.List;

/**
 * IEmployerDAO — Interface Segregation Principle (ISP)
 *
 * Note: Does NOT extend GenericDAO to avoid duplicate implementation.
 */
public interface IEmployerDAO {
    /** Save a new employer. */
    void save(Employer employer);
    
    /** Update an existing employer. */
    void update(Employer employer);
    
    /** Find employer by id. */
    Employer findById(Long id);
    
    Employer findByEmail(String email);

    List<Job> findJobsByEmployer(Long employerId);
}
