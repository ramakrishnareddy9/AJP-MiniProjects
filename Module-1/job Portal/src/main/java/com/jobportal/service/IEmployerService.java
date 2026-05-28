package com.jobportal.service;

import com.jobportal.entity.Employer;
import com.jobportal.entity.Job;
import java.util.List;

public interface IEmployerService {
    boolean register(String name, String email, String password, String companyName);

    Employer login(String email, String password);

    void postJob(String title, String description, String location, Double salary, Long employerId);

    List<Job> getMyJobs(Long employerId);

    Employer getById(Long id);
}
