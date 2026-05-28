<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ page import="com.jobportal.entity.Employer" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8" />
            <title>Post a Job — JobPortal</title>
            <link rel="preconnect" href="https://fonts.googleapis.com" />
            <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700;900&display=swap"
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
                }

                body {
                    font-family: 'Inter', sans-serif;
                    background: var(--bg);
                    color: var(--text);
                    min-height: 100vh;
                    display: flex;
                    flex-direction: column;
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

                main {
                    flex: 1;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                    padding: 3rem 1rem;
                }

                .form-card {
                    background: var(--card);
                    border: 1px solid var(--border);
                    border-radius: 16px;
                    padding: 2.5rem 2rem;
                    width: 100%;
                    max-width: 560px;
                }

                .form-card h2 {
                    font-size: 1.4rem;
                    font-weight: 700;
                    margin-bottom: .3rem;
                }

                .form-card p {
                    color: var(--muted);
                    font-size: .875rem;
                    margin-bottom: 2rem;
                }

                .form-row {
                    display: grid;
                    grid-template-columns: 1fr 1fr;
                    gap: 1rem;
                }

                .form-group {
                    margin-bottom: 1.2rem;
                }

                label {
                    display: block;
                    font-size: .78rem;
                    font-weight: 600;
                    color: var(--muted);
                    margin-bottom: .45rem;
                    letter-spacing: .5px;
                    text-transform: uppercase;
                }

                input,
                textarea {
                    width: 100%;
                    padding: .7rem 1rem;
                    background: var(--surface);
                    border: 1px solid var(--border);
                    border-radius: 8px;
                    color: var(--text);
                    font-size: .95rem;
                    font-family: 'Inter', sans-serif;
                    transition: border-color .2s;
                }

                textarea {
                    resize: vertical;
                    min-height: 100px;
                }

                input:focus,
                textarea:focus {
                    outline: none;
                    border-color: var(--accent2);
                }

                .btn {
                    display: block;
                    width: 100%;
                    padding: .8rem;
                    background: linear-gradient(135deg, var(--accent), var(--accent2));
                    border: none;
                    border-radius: 8px;
                    color: #fff;
                    font-size: 1rem;
                    font-weight: 600;
                    font-family: 'Inter', sans-serif;
                    cursor: pointer;
                    transition: opacity .2s, transform .2s;
                    margin-top: 1.5rem;
                }

                .btn:hover {
                    opacity: .9;
                    transform: translateY(-1px);
                }
            </style>
        </head>

        <body>
            <% Employer employer=(Employer) session.getAttribute("employer"); %>
                <nav>
                    <a class="logo" href="${pageContext.request.contextPath}/index.jsp">Job<span>Portal</span></a>
                    <a class="back" href="${pageContext.request.contextPath}/employer/dashboard">← Back to Dashboard</a>
                </nav>
                <main>
                    <div class="form-card">
                        <h2>Post a New Job</h2>
                        <p>Fill in the details below to create a new job listing for <%= employer.getCompanyName() %>.
                        </p>
                        <form method="post" action="${pageContext.request.contextPath}/employer/postJob">
                            <div class="form-group">
                                <label for="title">Job Title</label>
                                <input type="text" id="title" name="title" placeholder="e.g. Senior Java Developer"
                                    required />
                            </div>
                            <div class="form-row">
                                <div class="form-group">
                                    <label for="location">Location</label>
                                    <input type="text" id="location" name="location" placeholder="e.g. Bangalore" />
                                </div>
                                <div class="form-group">
                                    <label for="salary">Annual Salary (₹)</label>
                                    <input type="number" id="salary" name="salary" placeholder="e.g. 1200000" min="0" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label for="description">Job Description</label>
                                <textarea id="description" name="description"
                                    placeholder="Describe the role, responsibilities, requirements…"></textarea>
                            </div>
                            <button type="submit" class="btn">Publish Job →</button>
                        </form>
                    </div>
                </main>
        </body>

        </html>