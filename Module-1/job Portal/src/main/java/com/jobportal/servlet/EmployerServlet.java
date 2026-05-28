package com.jobportal.servlet;

import com.jobportal.entity.Employer;
import com.jobportal.entity.Job;
import com.jobportal.service.EmployerServiceImpl;
import com.jobportal.service.IEmployerService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

public class EmployerServlet extends HttpServlet {

    private IEmployerService employerService;

    @Override
    public void init() {
        this.employerService = new EmployerServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        if (path == null)
            path = "/dashboard";

        switch (path) {
            case "/register":
                req.getRequestDispatcher("/WEB-INF/views/employer/register.jsp").forward(req, resp);
                break;
            case "/login":
                req.getRequestDispatcher("/WEB-INF/views/employer/login.jsp").forward(req, resp);
                break;
            case "/dashboard":
                HttpSession session = req.getSession(false);
                if (session == null || session.getAttribute("employer") == null) {
                    resp.sendRedirect(req.getContextPath() + "/employer/login");
                    return;
                }
                Employer employer = (Employer) session.getAttribute("employer");
                List<Job> jobs = employerService.getMyJobs(employer.getId());
                req.setAttribute("jobs", jobs);
                req.getRequestDispatcher("/WEB-INF/views/employer/dashboard.jsp").forward(req, resp);
                break;
            case "/postJob":
                req.getRequestDispatcher("/WEB-INF/views/employer/postJob.jsp").forward(req, resp);
                break;
            case "/logout":
                HttpSession ls = req.getSession(false);
                if (ls != null)
                    ls.invalidate();
                resp.sendRedirect(req.getContextPath() + "/index.jsp");
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/employer/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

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
            case "/postJob":
                handlePostJob(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/employer/dashboard");
        }
    }

    private void handleRegister(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String name = req.getParameter("name").trim();
        String email = req.getParameter("email").trim();
        String password = req.getParameter("password");
        String companyName = req.getParameter("companyName").trim();

        boolean success = employerService.register(name, email, password, companyName);
        if (success) {
            req.setAttribute("message", "Registration successful! Please login.");
            req.getRequestDispatcher("/WEB-INF/views/employer/login.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Email already registered. Try logging in.");
            req.getRequestDispatcher("/WEB-INF/views/employer/register.jsp").forward(req, resp);
        }
    }

    private void handleLogin(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String email = req.getParameter("email").trim();
        String password = req.getParameter("password");

        Employer employer = employerService.login(email, password);
        if (employer != null) {
            req.getSession().setAttribute("employer", employer);
            resp.sendRedirect(req.getContextPath() + "/employer/dashboard");
        } else {
            req.setAttribute("error", "Invalid email or password.");
            req.getRequestDispatcher("/WEB-INF/views/employer/login.jsp").forward(req, resp);
        }
    }

    private void handlePostJob(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("employer") == null) {
            resp.sendRedirect(req.getContextPath() + "/employer/login");
            return;
        }
        Employer employer = (Employer) session.getAttribute("employer");
        String title = req.getParameter("title").trim();
        String description = req.getParameter("description").trim();
        String location = req.getParameter("location").trim();
        Double salary = Double.parseDouble(req.getParameter("salary"));

        employerService.postJob(title, description, location, salary, employer.getId());
        resp.sendRedirect(req.getContextPath() + "/employer/dashboard");
    }
}
