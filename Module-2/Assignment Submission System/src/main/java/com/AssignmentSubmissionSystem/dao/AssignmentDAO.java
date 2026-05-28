package com.AssignmentSubmissionSystem.dao;

import com.AssignmentSubmissionSystem.model.Assignment;

import java.util.List;

public interface AssignmentDAO {
    void save(Assignment assignment);
    List<Assignment> findAll();
}
