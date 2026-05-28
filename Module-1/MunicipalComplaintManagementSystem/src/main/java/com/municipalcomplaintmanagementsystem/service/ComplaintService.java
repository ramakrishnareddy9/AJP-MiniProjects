package com.municipalcomplaintmanagementsystem.service;

import com.municipalcomplaintmanagementsystem.entity.Complaint;
import com.municipalcomplaintmanagementsystem.entity.ComplaintStatus;
import java.util.List;

public interface ComplaintService {
    Complaint submitComplaint(String title, String description, Long citizenId, Long departmentId);

    Complaint getComplaintById(Long id);

    List<Complaint> getAllComplaints();

    List<Complaint> getComplaintsByDepartment(Long departmentId);

    List<Complaint> getComplaintsByCitizen(Long citizenId);

    List<Complaint> getComplaintsByStatus(ComplaintStatus status);

    List<Complaint> getComplaintsByDepartmentAndStatus(Long departmentId, ComplaintStatus status);

    Complaint updateComplaintStatus(Long complaintId, ComplaintStatus status, String resolution);

    void deleteComplaint(Long id);
}
