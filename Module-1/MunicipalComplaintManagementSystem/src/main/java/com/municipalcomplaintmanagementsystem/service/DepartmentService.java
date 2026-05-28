package com.municipalcomplaintmanagementsystem.service;

import com.municipalcomplaintmanagementsystem.entity.Department;
import java.util.List;

public interface DepartmentService {
    Department createDepartment(String name, String description, String headOfDepartment, String contactNumber);

    Department getDepartmentById(Long id);

    Department getDepartmentByName(String name);

    List<Department> getAllDepartments();

    Department updateDepartment(Department department);

    void deleteDepartment(Long id);
}
