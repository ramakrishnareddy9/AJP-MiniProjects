package com.lostandfound.action;

import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.ServletActionContext;

import java.util.Map;

public class AdminAuthAction extends ActionSupport {

    private String password;

    @Override
    public String execute() {
        if ("GET".equalsIgnoreCase(ServletActionContext.getRequest().getMethod())) {
            return INPUT;
        }

        if ("1234567890".equals(password)) {
            Map<String, Object> session = ActionContext.getContext().getSession();
            session.put("isAdmin", true);
            session.put("flashMessage", "Admin login successful.");
            return SUCCESS;
        } else {
            addActionError("Invalid admin password.");
            return INPUT;
        }
    }

    public String logout() {
        Map<String, Object> session = ActionContext.getContext().getSession();
        session.remove("isAdmin");
        session.put("flashMessage", "Admin properly logged out.");
        return SUCCESS;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
