package com.AssignmentSubmissionSystem.action;

import com.AssignmentSubmissionSystem.model.Assignment;
import com.AssignmentSubmissionSystem.service.AssignmentService;
import com.AssignmentSubmissionSystem.service.impl.AssignmentServiceImpl;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.action.SessionAware;

import java.util.List;
import java.util.Map;

public class AdminAction extends ActionSupport implements SessionAware {

    private final AssignmentService assignmentService;
    private List<Assignment> assignments;
    private Map<String, Object> session;

    public AdminAction() {
        this.assignmentService = new AssignmentServiceImpl();
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public int getTotalAssignments() {
        return assignments == null ? 0 : assignments.size();
    }

    public String getAdminUsername() {
        if (session == null) {
            return "admin";
        }
        Object value = session.get("adminUsername");
        return value == null ? "admin" : String.valueOf(value);
    }

    @Override
    public void withSession(Map<String, Object> session) {
        this.session = session;
    }

    public String viewAll() {
        if (session == null || !Boolean.TRUE.equals(session.get("adminAuthenticated"))) {
            addActionError("Please login as admin to access this page.");
            return LOGIN;
        }

        try {
            assignments = assignmentService.getAllAssignments();
            return SUCCESS;
        } catch (Exception e) {
            addActionError("Unable to fetch assignments: " + e.getMessage());
            return SUCCESS;
        }
    }
}
