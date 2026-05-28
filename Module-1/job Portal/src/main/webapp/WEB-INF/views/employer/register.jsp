<%@ page contentType="text/html;charset=UTF-8" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8" />
        <title>Employer Register — JobPortal</title>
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
                --red: #f85149;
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
                background: rgba(22, 27, 34, .85);
                backdrop-filter: blur(12px);
                border-bottom: 1px solid var(--border);
            }

            .logo {
                font-size: 1.3rem;
                font-weight: 900;
                text-decoration: none;
                color: var(--text);
            }

            .logo span {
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
                max-width: 440px;
            }

            .form-card h2 {
                font-size: 1.5rem;
                font-weight: 700;
                margin-bottom: .4rem;
            }

            .form-card p {
                color: var(--muted);
                font-size: .875rem;
                margin-bottom: 2rem;
            }

            .form-group {
                margin-bottom: 1.2rem;
            }

            label {
                display: block;
                font-size: .8rem;
                font-weight: 600;
                color: var(--muted);
                margin-bottom: .4rem;
                letter-spacing: .5px;
                text-transform: uppercase;
            }

            input {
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

            input:focus {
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

            .link-row {
                text-align: center;
                margin-top: 1.5rem;
                font-size: .875rem;
                color: var(--muted);
            }

            .link-row a {
                color: var(--accent2);
                text-decoration: none;
                font-weight: 600;
            }

            .alert {
                padding: .75rem 1rem;
                border-radius: 8px;
                font-size: .875rem;
                margin-bottom: 1.2rem;
            }

            .alert-error {
                background: rgba(248, 81, 73, .12);
                border: 1px solid rgba(248, 81, 73, .3);
                color: #f85149;
            }

            .alert-success {
                background: rgba(63, 185, 80, .12);
                border: 1px solid rgba(63, 185, 80, .3);
                color: #3fb950;
            }
        </style>
    </head>

    <body>
        <nav>
            <a class="logo" href="${pageContext.request.contextPath}/index.jsp">Job<span>Portal</span></a>
        </nav>
        <main>
            <div class="form-card">
                <h2>Employer Sign Up</h2>
                <p>Create your employer account to start posting jobs.</p>

                <% if(request.getAttribute("error") !=null) { %>
                    <div class="alert alert-error">${error}</div>
                    <% } %>

                        <form method="post" action="${pageContext.request.contextPath}/employer/register">
                            <div class="form-group">
                                <label for="name">Full Name</label>
                                <input type="text" id="name" name="name" placeholder="Jane Smith" required />
                            </div>
                            <div class="form-group">
                                <label for="email">Work Email</label>
                                <input type="email" id="email" name="email" placeholder="jane@company.com" required />
                            </div>
                            <div class="form-group">
                                <label for="companyName">Company Name</label>
                                <input type="text" id="companyName" name="companyName" placeholder="Acme Corp"
                                    required />
                            </div>
                            <div class="form-group">
                                <label for="password">Password</label>
                                <input type="password" id="password" name="password" placeholder="••••••••" required />
                            </div>
                            <button type="submit" class="btn">Create Account</button>
                        </form>
                        <div class="link-row">
                            Already have an account? <a href="${pageContext.request.contextPath}/employer/login">Log
                                in</a>
                        </div>
            </div>
        </main>
    </body>

    </html>