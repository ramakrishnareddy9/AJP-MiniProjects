package com.AssignmentSubmissionSystem.service;

import com.AssignmentSubmissionSystem.model.Assignment;

import java.util.List;

public interface AssignmentService {
    void submitAssignment(Assignment assignment);
    List<Assignment> getAllAssignments();
}
