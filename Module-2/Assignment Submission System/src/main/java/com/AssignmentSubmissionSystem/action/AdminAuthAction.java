package com.AssignmentSubmissionSystem.action;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.action.SessionAware;
import org.apache.struts2.interceptor.parameter.StrutsParameter;

import java.util.Map;

public class AdminAuthAction extends ActionSupport implements SessionAware {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    private String username;
    private String password;
    private Map<String, Object> session;

    public String getUsername() {
        return username;
    }

    @StrutsParameter(depth = 0)
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    @StrutsParameter(depth = 0)
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public void withSession(Map<String, Object> session) {
        this.session = session;
    }

    public String showLogin() {
        if (session != null && Boolean.TRUE.equals(session.get("adminAuthenticated"))) {
            return SUCCESS;
        }
        return INPUT;
    }

    public String login() {
        if (username == null || username.trim().isEmpty()) {
            addFieldError("username", "Username is required.");
        }
        if (password == null || password.trim().isEmpty()) {
            addFieldError("password", "Password is required.");
        }
        if (hasFieldErrors()) {
            return INPUT;
        }

        if (ADMIN_USERNAME.equals(username.trim()) && ADMIN_PASSWORD.equals(password)) {
            if (session == null) {
                addActionError("Session is not available. Please try again.");
                return INPUT;
            }
            session.put("adminAuthenticated", true);
            session.put("adminUsername", ADMIN_USERNAME);
            return SUCCESS;
        }

        addActionError("Invalid admin username or password.");
        return INPUT;
    }

    public String logout() {
        if (session != null) {
            session.remove("adminAuthenticated");
            session.remove("adminUsername");
        }
        addActionMessage("You have been logged out.");
        return SUCCESS;
    }
}
