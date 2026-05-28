package com.AssignmentSubmissionSystem.action;

import com.AssignmentSubmissionSystem.model.Assignment;
import com.AssignmentSubmissionSystem.service.AssignmentService;
import com.AssignmentSubmissionSystem.service.impl.AssignmentServiceImpl;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.interceptor.parameter.StrutsParameter;

public class AssignmentAction extends ActionSupport {

    private String studentName;
    private String studentId;
    private String courseName;
    private String assignmentTitle;
    private String content;

    private AssignmentService assignmentService;

    public AssignmentAction() {
        this.assignmentService = new AssignmentServiceImpl();
    }

    public String getStudentName() { return studentName; }
    @StrutsParameter(depth = 0)
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentId() { return studentId; }
    @StrutsParameter(depth = 0)
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getCourseName() { return courseName; }
    @StrutsParameter(depth = 0)
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getAssignmentTitle() { return assignmentTitle; }
    @StrutsParameter(depth = 0)
    public void setAssignmentTitle(String assignmentTitle) { this.assignmentTitle = assignmentTitle; }

    public String getContent() { return content; }
    @StrutsParameter(depth = 0)
    public void setContent(String content) { this.content = content; }

    @Override
    public void validate() {
        // Enforce all fields mandatory
        if (studentName == null || studentName.trim().isEmpty()) {
            addFieldError("studentName", "Student Name is required.");
        }
        if (studentId == null || studentId.trim().isEmpty()) {
            addFieldError("studentId", "Student ID is required.");
        } else {
            // Validate Student ID format: ^\d{3}[A-Za-z]{2}\d{2}[A-Za-z]\d{2}$
            // Example allowed: 231FA04C74
            if (!studentId.matches("^\\d{3}[A-Za-z]{2}\\d{2}[A-Za-z]\\d{2}$")) {
                addFieldError("studentId", "Student ID must follow predefined format (e.g., 231FA04C74).");
            }
        }
        if (courseName == null || courseName.trim().isEmpty()) {
            addFieldError("courseName", "Course Name is required.");
        }
        if (assignmentTitle == null || assignmentTitle.trim().isEmpty()) {
            addFieldError("assignmentTitle", "Assignment Title is required.");
        }
        if (content == null || content.trim().isEmpty()) {
            addFieldError("content", "Assignment Content is required.");
        } else {
            // Check minimum word limit of 300 words
            // Split by whitespace to approximate word count
            String[] words = content.trim().split("\\s+");
            if (words.length < 300) {
                addFieldError("content", "Assignment must be at least 300 words. (Current: " + words.length + " words)");
            }
        }
    }

    public String execute() {
        try {
            Assignment assignment = new Assignment(studentName, studentId, courseName, assignmentTitle, content);
            assignmentService.submitAssignment(assignment);
            return SUCCESS;
        } catch (Exception e) {
            addActionError("Error submitting assignment: " + e.getMessage());
            return INPUT;
        }
    }
}
