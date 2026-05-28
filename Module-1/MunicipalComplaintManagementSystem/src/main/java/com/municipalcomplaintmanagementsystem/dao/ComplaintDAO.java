package com.municipalcomplaintmanagementsystem.dao;

import com.municipalcomplaintmanagementsystem.entity.Complaint;
import com.municipalcomplaintmanagementsystem.entity.ComplaintStatus;
import java.util.List;

public interface ComplaintDAO extends GenericDAO<Complaint, Long> {
    List<Complaint> findByDepartmentId(Long departmentId);

    List<Complaint> findByCitizenId(Long citizenId);

    List<Complaint> findByStatus(ComplaintStatus status);

    List<Complaint> findByDepartmentIdAndStatus(Long departmentId, ComplaintStatus status);
}
