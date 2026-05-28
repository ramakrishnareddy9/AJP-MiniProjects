package com.jobportal.service;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobSeeker;
import java.util.List;

public interface IJobSeekerService {
    boolean register(String name, String email, String password);

    JobSeeker login(String email, String password);

    List<Job> browseJobs();

    boolean applyForJob(Long jobId, Long seekerId);

    List<Application> getMyApplications(Long seekerId);

    JobSeeker getById(Long id);
}
