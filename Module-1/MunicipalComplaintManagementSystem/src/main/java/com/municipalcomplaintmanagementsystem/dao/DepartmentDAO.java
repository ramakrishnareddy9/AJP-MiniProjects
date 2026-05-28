package com.municipalcomplaintmanagementsystem.dao;

import com.municipalcomplaintmanagementsystem.entity.Department;

public interface DepartmentDAO extends GenericDAO<Department, Long> {
    Department findByName(String name);
}
