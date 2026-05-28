package com.jobportal.service;

import com.jobportal.entity.Application;
import java.util.List;

public interface IApplicationService {
    List<Application> getApplicationsForJob(Long jobId);

    void updateStatus(Long applicationId, String newStatus);
}
