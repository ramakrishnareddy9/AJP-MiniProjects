<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.jobportal.entity.Application, java.util.List" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8" />
            <title>Applications — JobPortal</title>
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

                .back {
                    font-size: .875rem;
                    color: var(--muted);
                    text-decoration: none;
                }

                .back:hover {
                    color: var(--accent2);
                }

                .container {
                    max-width: 1000px;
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
                    vertical-align: middle;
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

                select {
                    padding: .4rem .6rem;
                    background: var(--surface);
                    border: 1px solid var(--border);
                    border-radius: 6px;
                    color: var(--text);
                    font-family: 'Inter', sans-serif;
                    font-size: .85rem;
                }

                .btn-xs {
                    padding: .35rem .8rem;
                    background: linear-gradient(135deg, var(--accent), var(--accent2));
                    border: none;
                    border-radius: 6px;
                    color: #fff;
                    font-size: .8rem;
                    font-weight: 600;
                    cursor: pointer;
                    font-family: 'Inter', sans-serif;
                }

                .empty {
                    text-align: center;
                    padding: 4rem;
                    color: var(--muted);
                }

                .empty .icon {
                    font-size: 2.5rem;
                    margin-bottom: 1rem;
                }
            </style>
        </head>

        <body>
            <% List<Application> applications = (List<Application>) request.getAttribute("applications");
                    Long jobId = (Long) request.getAttribute("jobId");
                    %>
                    <nav>
                        <a class="logo" href="${pageContext.request.contextPath}/index.jsp">Job<span>Portal</span></a>
                        <a class="back" href="${pageContext.request.contextPath}/employer/dashboard">← Dashboard</a>
                    </nav>

                    <div class="container">
                        <h1>Job Applications</h1>
                        <p class="sub">Review candidates who applied for this position.</p>

                        <% if (applications==null || applications.isEmpty()) { %>
                            <div class="empty">
                                <div class="icon">📭</div>
                                <p>No applications received yet.</p>
                            </div>
                            <% } else { %>
                                <table>
                                    <thead>
                                        <tr>
                                            <th>#</th>
                                            <th>Candidate Name</th>
                                            <th>Email</th>
                                            <th>Applied On</th>
                                            <th>Current Status</th>
                                            <th>Update Status</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% int i=1; for (Application app : applications) { %>
                                            <tr>
                                                <td>
                                                    <%= i++ %>
                                                </td>
                                                <td><strong>
                                                        <%= app.getJobSeeker().getName() %>
                                                    </strong></td>
                                                <td>
                                                    <%= app.getJobSeeker().getEmail() %>
                                                </td>
                                                <td>
                                                    <%= app.getApplicationDate() %>
                                                </td>
                                                <td><span class="badge badge-<%= app.getStatus() %>">
                                                        <%= app.getStatus() %>
                                                    </span></td>
                                                <td>
                                                    <form method="post"
                                                        action="${pageContext.request.contextPath}/application"
                                                        style="display:flex;gap:.5rem;align-items:center;">
                                                        <input type="hidden" name="applicationId"
                                                            value="<%= app.getId() %>" />
                                                        <input type="hidden" name="jobId" value="<%= jobId %>" />
                                                        <select name="status" id="status-<%= app.getId() %>">
                                                            <option value="Applied" <%="Applied"
                                                                .equals(app.getStatus()) ? "selected" : "" %>>Applied
                                                            </option>
                                                            <option value="Shortlisted" <%="Shortlisted"
                                                                .equals(app.getStatus()) ? "selected" : "" %>
                                                                >Shortlisted</option>
                                                            <option value="Accepted" <%="Accepted"
                                                                .equals(app.getStatus()) ? "selected" : "" %>>Accepted
                                                            </option>
                                                            <option value="Rejected" <%="Rejected"
                                                                .equals(app.getStatus()) ? "selected" : "" %>>Rejected
                                                            </option>
                                                        </select>
                                                        <button type="submit" class="btn-xs">Save</button>
                                                    </form>
                                                </td>
                                            </tr>
                                            <% } %>
                                    </tbody>
                                </table>
                                <% } %>
                    </div>
        </body>

        </html>