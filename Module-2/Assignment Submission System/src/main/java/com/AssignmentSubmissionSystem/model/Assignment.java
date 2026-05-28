package com.AssignmentSubmissionSystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "assignments")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(name = "student_id_number", nullable = false, length = 20)
    private String studentId;

    @Column(name = "course_name", nullable = false)
    private String courseName;

    @Column(name = "assignment_title", nullable = false)
    private String assignmentTitle;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    public Assignment() {
    }

    public Assignment(String studentName, String studentId, String courseName, String assignmentTitle, String content) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.courseName = courseName;
        this.assignmentTitle = assignmentTitle;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getAssignmentTitle() {
        return assignmentTitle;
    }

    public void setAssignmentTitle(String assignmentTitle) {
        this.assignmentTitle = assignmentTitle;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
