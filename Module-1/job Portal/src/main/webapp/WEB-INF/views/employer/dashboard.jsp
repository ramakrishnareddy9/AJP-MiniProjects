<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.jobportal.entity.Employer, com.jobportal.entity.Job, java.util.List" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8" />
            <title>Employer Dashboard — JobPortal</title>
            <link rel="preconnect" href="https://fonts.googleapis.com" />
            <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;900&display=swap"
                rel="stylesheet" />
            <style>
                *,
                *::before,
                *::after {
                    box-sizing: border-box;
                    margin: 0;
                    padding: 0;
                }

                :root {
                    --bg: #0d1117;
                    --surface: #161b22;
                    --card: #1c2330;
                    --accent: #6e40c9;
                    --accent2: #58a6ff;
                    --text: #e6edf3;
                    --muted: #8b949e;
                    --border: #30363d;
                    --green: #3fb950;
                }

                body {
                    font-family: 'Inter', sans-serif;
                    background: var(--bg);
                    color: var(--text);
                    min-height: 100vh;
                }

                /* NAV */
                nav {
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    padding: 1rem 2.5rem;
                    background: var(--surface);
                    border-bottom: 1px solid var(--border);
                    position: sticky;
                    top: 0;
                    z-index: 50;
                }

                .logo {
                    font-size: 1.2rem;
                    font-weight: 900;
                    text-decoration: none;
                    color: var(--text);
                }

                .logo span {
                    color: var(--accent2);
                }

                .nav-right {
                    display: flex;
                    align-items: center;
                    gap: 1rem;
                }

                .nav-user {
                    font-size: .875rem;
                    color: var(--muted);
                }

                .btn-sm {
                    padding: .4rem 1rem;
                    border-radius: 6px;
                    font-size: .85rem;
                    font-weight: 600;
                    text-decoration: none;
                    border: none;
                    cursor: pointer;
                }

                .btn-accent {
                    background: linear-gradient(135deg, var(--accent), var(--accent2));
                    color: #fff;
                }

                .btn-ghost {
                    background: transparent;
                    color: var(--muted);
                    border: 1px solid var(--border);
                }

                .btn-ghost:hover {
                    color: var(--text);
                    border-color: var(--text);
                }

                /* LAYOUT */
                .container {
                    max-width: 1100px;
                    margin: 0 auto;
                    padding: 2.5rem 1.5rem;
                }

                .page-header {
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    margin-bottom: 2rem;
                }

                .page-header h1 {
                    font-size: 1.6rem;
                    font-weight: 700;
                }

                .page-header p {
                    color: var(--muted);
                    font-size: .875rem;
                    margin-top: .3rem;
                }

                /* STATS */
                .stats {
                    display: flex;
                    gap: 1rem;
                    margin-bottom: 2.5rem;
                    flex-wrap: wrap;
                }

                .stat-card {
                    background: var(--card);
                    border: 1px solid var(--border);
                    border-radius: 12px;
                    padding: 1.2rem 1.5rem;
                    flex: 1;
                    min-width: 160px;
                }

                .stat-card .stat-num {
                    font-size: 2rem;
                    font-weight: 900;
                    color: var(--accent2);
                }

                .stat-card .stat-lbl {
                    color: var(--muted);
                    font-size: .8rem;
                    margin-top: .2rem;
                }

                /* TABLE */
                .section-title {
                    font-size: 1rem;
                    font-weight: 600;
                    margin-bottom: 1rem;
                    color: var(--muted);
                    text-transform: uppercase;
                    letter-spacing: .8px;
                    font-size: .78rem;
                }

                .jobs-table {
                    width: 100%;
                    border-collapse: collapse;
                }

                .jobs-table th {
                    text-align: left;
                    padding: .75rem 1rem;
                    font-size: .75rem;
                    text-transform: uppercase;
                    letter-spacing: .6px;
                    color: var(--muted);
                    border-bottom: 1px solid var(--border);
                }

                .jobs-table td {
                    padding: .9rem 1rem;
                    font-size: .9rem;
                    border-bottom: 1px solid rgba(48, 54, 61, .5);
                }

                .jobs-table tr:hover td {
                    background: rgba(255, 255, 255, .02);
                }

                .badge {
                    display: inline-block;
                    padding: .25rem .6rem;
                    border-radius: 20px;
                    font-size: .75rem;
                    font-weight: 600;
                }

                .badge-active {
                    background: rgba(63, 185, 80, .15);
                    color: var(--green);
                    border: 1px solid rgba(63, 185, 80, .3);
                }

                .empty {
                    text-align: center;
                    padding: 4rem 2rem;
                    color: var(--muted);
                }

                .empty .icon {
                    font-size: 3rem;
                    margin-bottom: 1rem;
                }

                a.link {
                    color: var(--accent2);
                    text-decoration: none;
                    font-weight: 500;
                    font-size: .85rem;
                }

                a.link:hover {
                    text-decoration: underline;
                }
            </style>
        </head>

        <body>
            <% Employer employer=(Employer) session.getAttribute("employer"); List<Job> jobs = (List<Job>)
                    request.getAttribute("jobs");
                    %>
                    <nav>
                        <a class="logo" href="${pageContext.request.contextPath}/index.jsp">Job<span>Portal</span></a>
                        <div class="nav-right">
                            <span class="nav-user">👤 <%= employer.getCompanyName() %></span>
                            <a href="${pageContext.request.contextPath}/employer/postJob" class="btn-sm btn-accent">+
                                Post Job</a>
                            <a href="${pageContext.request.contextPath}/employer/logout"
                                class="btn-sm btn-ghost">Logout</a>
                        </div>
                    </nav>

                    <div class="container">
                        <div class="page-header">
                            <div>
                                <h1>Dashboard</h1>
                                <p>Manage your job listings and review applicants</p>
                            </div>
                        </div>

                        <div class="stats">
                            <div class="stat-card">
                                <div class="stat-num">
                                    <%= jobs !=null ? jobs.size() : 0 %>
                                </div>
                                <div class="stat-lbl">Total Job Listings</div>
                            </div>
                            <div class="stat-card">
                                <div class="stat-num">
                                    <%= employer.getName() %>
                                </div>
                                <div class="stat-lbl">Account Name</div>
                            </div>
                        </div>

                        <div class="section-title">Your Job Listings</div>

                        <% if (jobs==null || jobs.isEmpty()) { %>
                            <div class="empty">
                                <div class="icon">📭</div>
                                <p>No jobs posted yet. <a href="${pageContext.request.contextPath}/employer/postJob"
                                        class="link">Post your first job →</a></p>
                            </div>
                            <% } else { %>
                                <table class="jobs-table">
                                    <thead>
                                        <tr>
                                            <th>#</th>
                                            <th>Job Title</th>
                                            <th>Location</th>
                                            <th>Salary</th>
                                            <th>Status</th>
                                            <th>Applicants</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% int idx=1; for (Job job : jobs) { %>
                                            <tr>
                                                <td>
                                                    <%= idx++ %>
                                                </td>
                                                <td><strong>
                                                        <%= job.getTitle() %>
                                                    </strong></td>
                                                <td>
                                                    <%= job.getLocation() !=null ? job.getLocation() : "—" %>
                                                </td>
                                                <td>
                                                    <%= job.getSalary() !=null ? "₹" + String.format("%,.0f",
                                                        job.getSalary()) : "—" %>
                                                </td>
                                                <td><span class="badge badge-active">Active</span></td>
                                                <td>
                                                    <a class="link"
                                                        href="${pageContext.request.contextPath}/application?jobId=<%= job.getId() %>">
                                                        View Applications →
                                                    </a>
                                                </td>
                                            </tr>
                                            <% } %>
                                    </tbody>
                                </table>
                                <% } %>
                    </div>
        </body>

        </html>