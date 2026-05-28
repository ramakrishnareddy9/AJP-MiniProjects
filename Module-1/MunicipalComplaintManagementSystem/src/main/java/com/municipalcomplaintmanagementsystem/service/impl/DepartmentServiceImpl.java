package com.municipalcomplaintmanagementsystem.service.impl;

import com.municipalcomplaintmanagementsystem.dao.DepartmentDAO;
import com.municipalcomplaintmanagementsystem.entity.Department;
import com.municipalcomplaintmanagementsystem.service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentDAO departmentDAO;

    public DepartmentServiceImpl(DepartmentDAO departmentDAO) {
        this.departmentDAO = departmentDAO;
    }

    @Override
    public Department createDepartment(String name, String description, String headOfDepartment, String contactNumber) {
        validateDepartmentInput(name);

        Department existingDepartment = departmentDAO.findByName(name);
        if (existingDepartment != null) {
            throw new IllegalArgumentException("Department with name " + name + " already exists");
        }

        Department department = new Department(name, description, headOfDepartment, contactNumber);
        return departmentDAO.save(department);
    }

    @Override
    public Department getDepartmentById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Department ID cannot be null");
        }
        Department department = departmentDAO.findById(id);
        if (department == null) {
            throw new IllegalArgumentException("Department with ID " + id + " not found");
        }
        return department;
    }

    @Override
    public Department getDepartmentByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be null or empty");
        }
        return departmentDAO.findByName(name);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentDAO.findAll();
    }

    @Override
    public Department updateDepartment(Department department) {
        if (department == null || department.getId() == null) {
            throw new IllegalArgumentException("Department and department ID cannot be null");
        }

        Department existing = departmentDAO.findById(department.getId());
        if (existing == null) {
            throw new IllegalArgumentException("Department with ID " + department.getId() + " not found");
        }

        return departmentDAO.update(department);
    }

    @Override
    public void deleteDepartment(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Department ID cannot be null");
        }
        departmentDAO.delete(id);
    }

    private void validateDepartmentInput(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be null or empty");
        }
    }
}
