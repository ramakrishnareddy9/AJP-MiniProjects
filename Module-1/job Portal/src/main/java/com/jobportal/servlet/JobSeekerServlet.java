package com.jobportal.servlet;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobSeeker;
import com.jobportal.service.IJobSeekerService;
import com.jobportal.service.JobSeekerServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

public class JobSeekerServlet extends HttpServlet {

    private IJobSeekerService seekerService;

    @Override
    public void init() {
        this.seekerService = new JobSeekerServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        if (path == null)
            path = "/dashboard";

        switch (path) {
            case "/register":
                req.getRequestDispatcher("/WEB-INF/views/seeker/register.jsp").forward(req, resp);
                break;
            case "/login":
                req.getRequestDispatcher("/WEB-INF/views/seeker/login.jsp").forward(req, resp);
                break;
            case "/dashboard":
                HttpSession session = req.getSession(false);
                if (session == null || session.getAttribute("seeker") == null) {
                    resp.sendRedirect(req.getContextPath() + "/seeker/login");
                    return;
                }
                List<Job> jobs = seekerService.browseJobs();
                req.setAttribute("jobs", jobs);
                req.getRequestDispatcher("/WEB-INF/views/seeker/dashboard.jsp").forward(req, resp);
                break;
            case "/myApplications":
                HttpSession s2 = req.getSession(false);
                if (s2 == null || s2.getAttribute("seeker") == null) {
                    resp.sendRedirect(req.getContextPath() + "/seeker/login");
                    return;
                }
                JobSeeker seeker = (JobSeeker) s2.getAttribute("seeker");
                List<Application> apps = seekerService.getMyApplications(seeker.getId());
                req.setAttribute("applications", apps);
                req.getRequestDispatcher("/WEB-INF/views/seeker/myApplications.jsp").forward(req, resp);
                break;
            case "/logout":
                HttpSession ls = req.getSession(false);
                if (ls != null)
                    ls.invalidate();
                resp.sendRedirect(req.getContextPath() + "/index.jsp");
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/seeker/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String path = req.getPathInfo();
        if (path == null)
            path = "";

        switch (path) {
            case "/register":
                handleRegister(req, resp);
                break;
            case "/login":
                handleLogin(req, resp);
                break;
            case "/apply":
                handleApply(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/seeker/dashboard");
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String name = req.getParameter("name").trim();
        String email = req.getParameter("email").trim();
        String password = req.getParameter("password");

        boolean success = seekerService.register(name, email, password);
        if (success) {
            req.setAttribute("message", "Registered successfully! Please log in.");
            req.getRequestDispatcher("/WEB-INF/views/seeker/login.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Email already registered.");
            req.getRequestDispatcher("/WEB-INF/views/seeker/register.jsp").forward(req, resp);
        }
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String email = req.getParameter("email").trim();
        String password = req.getParameter("password");

        JobSeeker seeker = seekerService.login(email, password);
        if (seeker != null) {
            req.getSession().setAttribute("seeker", seeker);
            resp.sendRedirect(req.getContextPath() + "/seeker/dashboard");
        } else {
            req.setAttribute("error", "Invalid email or password.");
            req.getRequestDispatcher("/WEB-INF/views/seeker/login.jsp").forward(req, resp);
        }
    }

    private void handleApply(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("seeker") == null) {
            resp.sendRedirect(req.getContextPath() + "/seeker/login");
            return;
        }
        JobSeeker seeker = (JobSeeker) session.getAttribute("seeker");
        Long jobId = Long.parseLong(req.getParameter("jobId"));

        boolean applied = seekerService.applyForJob(jobId, seeker.getId());
        if (!applied) {
            req.setAttribute("error", "You have already applied for this job.");
        }
        List<Job> jobs = seekerService.browseJobs();
        req.setAttribute("jobs", jobs);
        req.getRequestDispatcher("/WEB-INF/views/seeker/dashboard.jsp").forward(req, resp);
    }
}
