package com.municipalcomplaintmanagementsystem.service.impl;

import com.municipalcomplaintmanagementsystem.dao.CitizenDAO;
import com.municipalcomplaintmanagementsystem.dao.ComplaintDAO;
import com.municipalcomplaintmanagementsystem.dao.DepartmentDAO;
import com.municipalcomplaintmanagementsystem.entity.Citizen;
import com.municipalcomplaintmanagementsystem.entity.Complaint;
import com.municipalcomplaintmanagementsystem.entity.ComplaintStatus;
import com.municipalcomplaintmanagementsystem.entity.Department;
import com.municipalcomplaintmanagementsystem.service.ComplaintService;

import java.util.List;

public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintDAO complaintDAO;
    private final CitizenDAO citizenDAO;
    private final DepartmentDAO departmentDAO;

    public ComplaintServiceImpl(ComplaintDAO complaintDAO, CitizenDAO citizenDAO, DepartmentDAO departmentDAO) {
        this.complaintDAO = complaintDAO;
        this.citizenDAO = citizenDAO;
        this.departmentDAO = departmentDAO;
    }

    @Override
    public Complaint submitComplaint(String title, String description, Long citizenId, Long departmentId) {
        validateComplaintInput(title, description, citizenId, departmentId);

        Citizen citizen = citizenDAO.findById(citizenId);
        if (citizen == null) {
            throw new IllegalArgumentException("Citizen with ID " + citizenId + " not found");
        }

        Department department = departmentDAO.findById(departmentId);
        if (department == null) {
            throw new IllegalArgumentException("Department with ID " + departmentId + " not found");
        }

        Complaint complaint = new Complaint(title, description, citizen, department);
        return complaintDAO.save(complaint);
    }

    @Override
    public Complaint getComplaintById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Complaint ID cannot be null");
        }
        Complaint complaint = complaintDAO.findById(id);
        if (complaint == null) {
            throw new IllegalArgumentException("Complaint with ID " + id + " not found");
        }
        return complaint;
    }

    @Override
    public List<Complaint> getAllComplaints() {
        return complaintDAO.findAll();
    }

    @Override
    public List<Complaint> getComplaintsByDepartment(Long departmentId) {
        if (departmentId == null) {
            throw new IllegalArgumentException("Department ID cannot be null");
        }
        return complaintDAO.findByDepartmentId(departmentId);
    }

    @Override
    public List<Complaint> getComplaintsByCitizen(Long citizenId) {
        if (citizenId == null) {
            throw new IllegalArgumentException("Citizen ID cannot be null");
        }
        return complaintDAO.findByCitizenId(citizenId);
    }

    @Override
    public List<Complaint> getComplaintsByStatus(ComplaintStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return complaintDAO.findByStatus(status);
    }

    @Override
    public List<Complaint> getComplaintsByDepartmentAndStatus(Long departmentId, ComplaintStatus status) {
        if (departmentId == null) {
            throw new IllegalArgumentException("Department ID cannot be null");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return complaintDAO.findByDepartmentIdAndStatus(departmentId, status);
    }

    @Override
    public Complaint updateComplaintStatus(Long complaintId, ComplaintStatus status, String resolution) {
        if (complaintId == null) {
            throw new IllegalArgumentException("Complaint ID cannot be null");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        Complaint complaint = complaintDAO.findById(complaintId);
        if (complaint == null) {
            throw new IllegalArgumentException("Complaint with ID " + complaintId + " not found");
        }

        complaint.setStatus(status);
        if (resolution != null && !resolution.trim().isEmpty()) {
            complaint.setResolution(resolution);
        }

        return complaintDAO.update(complaint);
    }

    @Override
    public void deleteComplaint(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Complaint ID cannot be null");
        }
        complaintDAO.delete(id);
    }

    private void validateComplaintInput(String title, String description, Long citizenId, Long departmentId) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        if (citizenId == null) {
            throw new IllegalArgumentException("Citizen ID cannot be null");
        }
        if (departmentId == null) {
            throw new IllegalArgumentException("Department ID cannot be null");
        }
    }
}
