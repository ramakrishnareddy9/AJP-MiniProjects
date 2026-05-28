<%@ page contentType="text/html;charset=UTF-8" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>JobPortal — Find Your Dream Job</title>
        <link rel="preconnect" href="https://fonts.googleapis.com" />
        <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700;900&display=swap"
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

            /* ── NAV ── */
            nav {
                display: flex;
                align-items: center;
                justify-content: space-between;
                padding: 1rem 2.5rem;
                background: rgba(22, 27, 34, 0.85);
                backdrop-filter: blur(12px);
                border-bottom: 1px solid var(--border);
                position: sticky;
                top: 0;
                z-index: 100;
            }

            .logo {
                font-size: 1.4rem;
                font-weight: 900;
                letter-spacing: -0.5px;
            }

            .logo span {
                color: var(--accent2);
            }

            .nav-links a {
                color: var(--muted);
                text-decoration: none;
                margin-left: 1.5rem;
                font-size: .9rem;
                font-weight: 500;
                transition: color .2s;
            }

            .nav-links a:hover {
                color: var(--text);
            }

            /* ── HERO ── */
            .hero {
                text-align: center;
                padding: 6rem 2rem 4rem;
                background: radial-gradient(ellipse 80% 50% at 50% -10%,
                        rgba(110, 64, 201, .35) 0%, transparent 70%);
            }

            .hero h1 {
                font-size: clamp(2.4rem, 6vw, 4.5rem);
                font-weight: 900;
                line-height: 1.1;
                letter-spacing: -1.5px;
                background: linear-gradient(135deg, #fff 30%, var(--accent2));
                -webkit-background-clip: text;
                -webkit-text-fill-color: transparent;
            }

            .hero p {
                margin: 1.2rem auto 2.5rem;
                max-width: 560px;
                color: var(--muted);
                font-size: 1.1rem;
                line-height: 1.7;
            }

            .btn-group {
                display: flex;
                gap: 1rem;
                justify-content: center;
                flex-wrap: wrap;
            }

            .btn {
                display: inline-block;
                padding: .75rem 2rem;
                border-radius: 8px;
                font-weight: 600;
                font-size: .95rem;
                text-decoration: none;
                transition: transform .2s, box-shadow .2s;
                cursor: pointer;
            }

            .btn:hover {
                transform: translateY(-2px);
            }

            .btn-primary {
                background: linear-gradient(135deg, var(--accent), var(--accent2));
                color: #fff;
                box-shadow: 0 4px 24px rgba(110, 64, 201, .35);
            }

            .btn-outline {
                background: transparent;
                color: var(--text);
                border: 1px solid var(--border);
            }

            .btn-outline:hover {
                border-color: var(--accent2);
                color: var(--accent2);
            }

            /* ── CARDS ── */
            .cards {
                display: flex;
                justify-content: center;
                gap: 2rem;
                padding: 3rem 2rem 6rem;
                flex-wrap: wrap;
            }

            .card {
                background: var(--card);
                border: 1px solid var(--border);
                border-radius: 16px;
                padding: 2.5rem 2rem;
                width: 280px;
                text-align: center;
                transition: transform .25s, border-color .25s, box-shadow .25s;
            }

            .card:hover {
                transform: translateY(-6px);
                border-color: var(--accent);
                box-shadow: 0 8px 32px rgba(110, 64, 201, .2);
            }

            .card-icon {
                font-size: 2.5rem;
                margin-bottom: 1rem;
            }

            .card h3 {
                font-size: 1.1rem;
                margin-bottom: .5rem;
            }

            .card p {
                color: var(--muted);
                font-size: .875rem;
                line-height: 1.6;
            }

            .card .btn {
                margin-top: 1.5rem;
                width: 100%;
                text-align: center;
            }

            /* ── FOOTER ── */
            footer {
                border-top: 1px solid var(--border);
                padding: 1.5rem;
                text-align: center;
                color: var(--muted);
                font-size: .8rem;
            }
        </style>
    </head>

    <body>

        <nav>
            <div class="logo">Job<span>Portal</span></div>
            <div class="nav-links">
                <a href="${pageContext.request.contextPath}/employer/login">Employer Login</a>
                <a href="${pageContext.request.contextPath}/seeker/login">Seeker Login</a>
            </div>
        </nav>

        <section class="hero">
            <h1>Connect Talent<br />with Opportunity</h1>
            <p>A smarter job portal built with Hibernate, PostgreSQL &amp; clean SOLID architecture.
                Post jobs or find your dream role — all in one place.</p>
            <div class="btn-group">
                <a href="${pageContext.request.contextPath}/employer/register" class="btn btn-primary">I'm an
                    Employer</a>
                <a href="${pageContext.request.contextPath}/seeker/register" class="btn btn-outline">I'm a Job
                    Seeker</a>
            </div>
        </section>

        <section class="cards">
            <div class="card">
                <div class="card-icon">🏢</div>
                <h3>For Employers</h3>
                <p>Post jobs, manage listings, and review applicants from your personal dashboard.</p>
                <a href="${pageContext.request.contextPath}/employer/register" class="btn btn-primary">Get Started</a>
            </div>
            <div class="card">
                <div class="card-icon">🎯</div>
                <h3>For Job Seekers</h3>
                <p>Browse open positions, apply in one click, and track your application status.</p>
                <a href="${pageContext.request.contextPath}/seeker/register" class="btn btn-primary">Find Jobs</a>
            </div>
            <div class="card">
                <div class="card-icon">⚙️</div>
                <h3>Built with SOLID</h3>
                <p>Clean architecture with Hibernate ORM, PostgreSQL, Maven and SOLID design principles.</p>
                <a href="https://en.wikipedia.org/wiki/SOLID" class="btn btn-outline" target="_blank">Learn More</a>
            </div>
        </section>

        <footer>
            &copy; 2026 JobPortal &mdash; Hibernate + Maven + PostgreSQL
        </footer>

    </body>

    </html>