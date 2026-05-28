<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.jobportal.entity.JobSeeker, com.jobportal.entity.Application, java.util.List" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8" />
            <title>My Applications — JobPortal</title>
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
                    --red: #f85149;
                    --yellow: #e3b341;
                }

                body {
                    font-family: 'Inter', sans-serif;
                    background: var(--bg);
                    color: var(--text);
                    min-height: 100vh;
                }

                nav {
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    padding: 1rem 2.5rem;
                    background: var(--surface);
                    border-bottom: 1px solid var(--border);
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
                    gap: 1rem;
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

                .btn-ghost {
                    background: transparent;
                    color: var(--muted);
                    border: 1px solid var(--border);
                }

                .btn-ghost:hover {
                    color: var(--text);
                    border-color: var(--text);
                }

                .container {
                    max-width: 900px;
                    margin: 0 auto;
                    padding: 2.5rem 1.5rem;
                }

                h1 {
                    font-size: 1.5rem;
                    font-weight: 700;
                    margin-bottom: .4rem;
                }

                .sub {
                    color: var(--muted);
                    font-size: .875rem;
                    margin-bottom: 2rem;
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                }

                th {
                    text-align: left;
                    padding: .75rem 1rem;
                    font-size: .72rem;
                    text-transform: uppercase;
                    letter-spacing: .6px;
                    color: var(--muted);
                    border-bottom: 1px solid var(--border);
                }

                td {
                    padding: .9rem 1rem;
                    font-size: .9rem;
                    border-bottom: 1px solid rgba(48, 54, 61, .5);
                }

                tr:hover td {
                    background: rgba(255, 255, 255, .02);
                }

                .badge {
                    display: inline-block;
                    padding: .25rem .65rem;
                    border-radius: 20px;
                    font-size: .72rem;
                    font-weight: 600;
                }

                .badge-Applied {
                    background: rgba(88, 166, 255, .15);
                    color: var(--accent2);
                    border: 1px solid rgba(88, 166, 255, .3);
                }

                .badge-Shortlisted {
                    background: rgba(227, 179, 65, .15);
                    color: var(--yellow);
                    border: 1px solid rgba(227, 179, 65, .3);
                }

                .badge-Accepted {
                    background: rgba(63, 185, 80, .15);
                    color: var(--green);
                    border: 1px solid rgba(63, 185, 80, .3);
                }

                .badge-Rejected {
                    background: rgba(248, 81, 73, .15);
                    color: var(--red);
                    border: 1px solid rgba(248, 81, 73, .3);
                }

                .empty {
                    text-align: center;
                    padding: 5rem 2rem;
                    color: var(--muted);
                }

                .empty .icon {
                    font-size: 2.5rem;
                    margin-bottom: 1rem;
                }

                .back-link {
                    font-size: .875rem;
                    color: var(--accent2);
                    text-decoration: none;
                }

                .back-link:hover {
                    text-decoration: underline;
                }
            </style>
        </head>

        <body>
            <% JobSeeker seeker=(JobSeeker) session.getAttribute("seeker"); List<Application> appsList = (List
                <Application>) request.getAttribute("applications");
                    %>
                    <nav>
                        <a class="logo" href="${pageContext.request.contextPath}/index.jsp">Job<span>Portal</span></a>
                        <div class="nav-right">
                            <a href="${pageContext.request.contextPath}/seeker/dashboard"
                                class="btn-sm btn-ghost">Browse Jobs</a>
                            <a href="${pageContext.request.contextPath}/seeker/logout"
                                class="btn-sm btn-ghost">Logout</a>
                        </div>
                    </nav>

                    <div class="container">
                        <h1>My Applications</h1>
                        <p class="sub">Tracking <%= appsList !=null ? appsList.size() : 0 %> application(s) for <%=
                                    seeker.getName() %>
                        </p>

                        <% if (appsList==null || appsList.isEmpty()) { %>
                            <div class="empty">
                                <div class="icon">📋</div>
                                <p>You haven't applied to any jobs yet. <a
                                        href="${pageContext.request.contextPath}/seeker/dashboard"
                                        class="back-link">Browse Jobs →</a></p>
                            </div>
                            <% } else { %>
                                <table>
                                    <thead>
                                        <tr>
                                            <th>#</th>
                                            <th>Job Title</th>
                                            <th>Company</th>
                                            <th>Location</th>
                                            <th>Applied On</th>
                                            <th>Status</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% int i=1; for (Application app : appsList) { %>
                                            <tr>
                                                <td>
                                                    <%= i++ %>
                                                </td>
                                                <td><strong>
                                                        <%= app.getJob().getTitle() %>
                                                    </strong></td>
                                                <td>
                                                    <%= app.getJob().getEmployer().getCompanyName() %>
                                                </td>
                                                <td>
                                                    <%= app.getJob().getLocation() !=null ? app.getJob().getLocation()
                                                        : "—" %>
                                                </td>
                                                <td>
                                                    <%= app.getApplicationDate() %>
                                                </td>
                                                <td><span class="badge badge-<%= app.getStatus() %>">
                                                        <%= app.getStatus() %>
                                                    </span></td>
                                            </tr>
                                            <% } %>
                                    </tbody>
                                </table>
                                <% } %>
                    </div>
        </body>

        </html>