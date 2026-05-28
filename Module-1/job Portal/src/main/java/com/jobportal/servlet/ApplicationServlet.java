package com.jobportal.servlet;

import com.jobportal.entity.Application;
import com.jobportal.service.ApplicationServiceImpl;
import com.jobportal.service.IApplicationService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

public class ApplicationServlet extends HttpServlet {

    private IApplicationService applicationService;

    @Override
    public void init() {
        this.applicationService = new ApplicationServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("employer") == null) {
            resp.sendRedirect(req.getContextPath() + "/employer/login");
            return;
        }

        String jobIdParam = req.getParameter("jobId");
        if (jobIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/employer/dashboard");
            return;
        }

        Long jobId = Long.parseLong(jobIdParam);
        List<Application> applications = applicationService.getApplicationsForJob(jobId);
        req.setAttribute("applications", applications);
        req.setAttribute("jobId", jobId);
        req.getRequestDispatcher("/WEB-INF/views/employer/applications.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("employer") == null) {
            resp.sendRedirect(req.getContextPath() + "/employer/login");
            return;
        }

        Long applicationId = Long.parseLong(req.getParameter("applicationId"));
        String newStatus = req.getParameter("status");
        Long jobId = Long.parseLong(req.getParameter("jobId"));

        applicationService.updateStatus(applicationId, newStatus);
        resp.sendRedirect(req.getContextPath() + "/application?jobId=" + jobId);
    }
}
