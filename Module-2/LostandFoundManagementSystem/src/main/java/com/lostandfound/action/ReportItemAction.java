package com.lostandfound.action;

import com.lostandfound.config.ApplicationContext;
import com.lostandfound.dto.ItemReportRequest;
import com.lostandfound.model.ItemType;
import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.ServletActionContext;

public class ReportItemAction extends ActionSupport {

    private String title;
    private String description;
    private String location;
    private String itemType;
    private String reporterName;
    private String reporterEmail;
    private String reporterPhone;

    @Override
    public String execute() {
        String method = ServletActionContext.getRequest().getMethod();
        if (!"POST".equalsIgnoreCase(method)) {
            return INPUT;
        }

        ItemReportRequest request = new ItemReportRequest();
        request.setTitle(title);
        request.setDescription(description);
        request.setLocation(location);
        request.setItemType(ItemType.valueOf(itemType));
        request.setReporterName(reporterName);
        request.setReporterEmail(reporterEmail);
        request.setReporterPhone(reporterPhone);

        ApplicationContext.itemService().reportItem(request);

        ActionContext.getContext().getSession().put("flashMessage", "Item reported successfully. If a match exists, a notification is created.");
        return SUCCESS;
    }

    @Override
    public void validate() {
        String method = ServletActionContext.getRequest().getMethod();
        if (!"POST".equalsIgnoreCase(method)) {
            return;
        }

        require("Title", title);
        require("Description", description);
        require("Location", location);
        require("Item Type", itemType);
        require("Name", reporterName);
        require("Email", reporterEmail);
        require("Phone Number", reporterPhone);
    }

    private void require(String field, String value) {
        if (value == null || value.isBlank()) {
            addActionError(field + " is required");
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getReporterName() {
        return reporterName;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }

    public void setReporterEmail(String reporterEmail) {
        this.reporterEmail = reporterEmail;
    }

    public String getReporterPhone() {
        return reporterPhone;
    }

    public void setReporterPhone(String reporterPhone) {
        this.reporterPhone = reporterPhone;
    }
}
