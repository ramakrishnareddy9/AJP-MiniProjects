package com.AssignmentSubmissionSystem.service.impl;

import com.AssignmentSubmissionSystem.dao.AssignmentDAO;
import com.AssignmentSubmissionSystem.dao.impl.AssignmentDAOImpl;
import com.AssignmentSubmissionSystem.model.Assignment;
import com.AssignmentSubmissionSystem.service.AssignmentService;

import java.util.List;

public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentDAO assignmentDAO;

    public AssignmentServiceImpl() {
        this.assignmentDAO = new AssignmentDAOImpl();
    }

    @Override
    public void submitAssignment(Assignment assignment) {
        // Additional business logic can be added here if needed
        assignmentDAO.save(assignment);
    }

    @Override
    public List<Assignment> getAllAssignments() {
        return assignmentDAO.findAll();
    }
}
