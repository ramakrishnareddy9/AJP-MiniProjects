<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.jobportal.entity.JobSeeker, com.jobportal.entity.Job, java.util.List" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8" />
            <title>Browse Jobs — JobPortal</title>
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
                    font-family: 'Inter', sans-serif;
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

                .container {
                    max-width: 1100px;
                    margin: 0 auto;
                    padding: 2.5rem 1.5rem;
                }

                .page-header {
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

                /* JOB GRID */
                .job-grid {
                    display: grid;
                    grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
                    gap: 1.25rem;
                }

                .job-card {
                    background: var(--card);
                    border: 1px solid var(--border);
                    border-radius: 14px;
                    padding: 1.5rem;
                    transition: transform .2s, border-color .2s, box-shadow .2s;
                }

                .job-card:hover {
                    transform: translateY(-4px);
                    border-color: var(--accent);
                    box-shadow: 0 6px 24px rgba(110, 64, 201, .2);
                }

                .job-company {
                    font-size: .78rem;
                    color: var(--muted);
                    font-weight: 500;
                    margin-bottom: .6rem;
                }

                .job-title {
                    font-size: 1.05rem;
                    font-weight: 700;
                    margin-bottom: .5rem;
                }

                .job-meta {
                    display: flex;
                    gap: .75rem;
                    flex-wrap: wrap;
                    margin-bottom: 1.2rem;
                }

                .chip {
                    padding: .2rem .6rem;
                    border-radius: 20px;
                    font-size: .72rem;
                    font-weight: 600;
                    background: rgba(88, 166, 255, .1);
                    color: var(--accent2);
                    border: 1px solid rgba(88, 166, 255, .25);
                }

                .job-card form {
                    margin-top: .5rem;
                }

                .apply-btn {
                    width: 100%;
                    padding: .6rem;
                    background: linear-gradient(135deg, var(--accent), var(--accent2));
                    border: none;
                    border-radius: 8px;
                    color: #fff;
                    font-size: .9rem;
                    font-weight: 600;
                    cursor: pointer;
                    font-family: 'Inter', sans-serif;
                    transition: opacity .2s;
                }

                .apply-btn:hover {
                    opacity: .85;
                }

                .empty {
                    text-align: center;
                    padding: 5rem 2rem;
                    color: var(--muted);
                }

                .empty .icon {
                    font-size: 3rem;
                    margin-bottom: 1rem;
                }

                .alert {
                    padding: .75rem 1rem;
                    border-radius: 8px;
                    font-size: .875rem;
                    margin-bottom: 1.5rem;
                }

                .alert-error {
                    background: rgba(248, 81, 73, .12);
                    border: 1px solid rgba(248, 81, 73, .3);
                    color: var(--red);
                }
            </style>
        </head>

        <body>
            <% JobSeeker seeker=(JobSeeker) session.getAttribute("seeker"); List<Job> jobs = (List<Job>)
                    request.getAttribute("jobs");
                    %>
                    <nav>
                        <a class="logo" href="${pageContext.request.contextPath}/index.jsp">Job<span>Portal</span></a>
                        <div class="nav-right">
                            <span class="nav-user">👤 <%= seeker.getName() %></span>
                            <a href="${pageContext.request.contextPath}/seeker/myApplications"
                                class="btn-sm btn-ghost">My Applications</a>
                            <a href="${pageContext.request.contextPath}/seeker/logout"
                                class="btn-sm btn-ghost">Logout</a>
                        </div>
                    </nav>

                    <div class="container">
                        <div class="page-header">
                            <h1>Browse Open Positions</h1>
                            <p>
                                <%= jobs !=null ? jobs.size() : 0 %> jobs available right now
                            </p>
                        </div>

                        <% if(request.getAttribute("error") !=null) { %>
                            <div class="alert alert-error">${error}</div>
                            <% } %>

                                <% if (jobs==null || jobs.isEmpty()) { %>
                                    <div class="empty">
                                        <div class="icon">🔍</div>
                                        <p>No jobs posted yet. Check back later!</p>
                                    </div>
                                    <% } else { %>
                                        <div class="job-grid">
                                            <% for (Job job : jobs) { %>
                                                <div class="job-card">
                                                    <div class="job-company">🏢 <%= job.getEmployer().getCompanyName()
                                                            %>
                                                    </div>
                                                    <div class="job-title">
                                                        <%= job.getTitle() %>
                                                    </div>
                                                    <div class="job-meta">
                                                        <% if (job.getLocation() !=null && !job.getLocation().isEmpty())
                                                            { %>
                                                            <span class="chip">📍 <%= job.getLocation() %></span>
                                                            <% } %>
                                                                <% if (job.getSalary() !=null) { %>
                                                                    <span class="chip">💰 ₹<%= String.format("%,.0f",
                                                                            job.getSalary()) %></span>
                                                                    <% } %>
                                                    </div>
                                                    <% if (job.getDescription() !=null &&
                                                        !job.getDescription().isEmpty()) { %>
                                                        <p
                                                            style="color:var(--muted);font-size:.82rem;line-height:1.6;margin-bottom:1rem;">
                                                            <%= job.getDescription().length()> 100 ?
                                                                job.getDescription().substring(0,100) + "…" :
                                                                job.getDescription() %>
                                                        </p>
                                                        <% } %>
                                                            <form method="post"
                                                                action="${pageContext.request.contextPath}/seeker/apply">
                                                                <input type="hidden" name="jobId"
                                                                    value="<%= job.getId() %>" />
                                                                <button type="submit" class="apply-btn">Apply Now
                                                                    →</button>
                                                            </form>
                                                </div>
                                                <% } %>
                                        </div>
                                        <% } %>
                    </div>
        </body>

        </html>