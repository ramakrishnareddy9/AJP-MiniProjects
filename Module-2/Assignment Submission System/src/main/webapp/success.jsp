<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Submission Successful - Enterprise Portal</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary: #2563eb;
            --primary-hover: #1d4ed8;
            --success: #16a34a;
            --success-light: #dcfce7;
            --success-border: #bbf7d0;
            --bg-color: #f8fafc;
            --surface: #ffffff;
            --border: #e2e8f0;
            --text-heading: #0f172a;
            --text-body: #334155;
            --text-muted: #64748b;
            --shadow-sm: 0 1px 2px 0 rgba(0, 0, 0, 0.05);
            --shadow-md: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
            --border-radius: 8px;
        }

        body {
            margin: 0;
            padding: 0;
            font-family: 'Inter', system-ui, -apple-system, sans-serif;
            background-color: var(--bg-color);
            color: var(--text-body);
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            align-items: center;
        }

        .top-nav {
            width: 100%;
            background-color: var(--surface);
            border-bottom: 1px solid var(--border);
            padding: 1rem 2rem;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: var(--shadow-sm);
            box-sizing: border-box;
        }

        .brand {
            font-size: 1.25rem;
            font-weight: 700;
            color: var(--text-heading);
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }

        .brand-icon {
            color: var(--primary);
            font-size: 1.5rem;
        }

        .main-container {
            width: 100%;
            max-width: 560px;
            margin: 4rem auto;
            padding: 0 1rem;
            box-sizing: border-box;
        }

        .success-card {
            background-color: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--border-radius);
            box-shadow: var(--shadow-md);
            text-align: center;
            padding: 3rem 2.5rem;
            animation: slideIn 0.5s cubic-bezier(0.16, 1, 0.3, 1);
        }

        @keyframes slideIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .icon-wrapper {
            width: 72px;
            height: 72px;
            background-color: var(--success-light);
            border: 2px solid var(--success-border);
            color: var(--success);
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            margin: 0 auto 1.5rem auto;
            font-size: 2rem;
        }

        .success-card h1 {
            font-size: 1.5rem;
            font-weight: 600;
            color: var(--text-heading);
            margin: 0 0 0.5rem 0;
        }

        .success-card p {
            color: var(--text-muted);
            margin-bottom: 2rem;
            line-height: 1.5;
        }

        .details-box {
            background-color: var(--bg-color);
            border: 1px solid var(--border);
            border-radius: 6px;
            padding: 1.25rem;
            text-align: left;
            margin-bottom: 2rem;
        }

        .detail-row {
            display: flex;
            justify-content: space-between;
            padding: 0.5rem 0;
            border-bottom: 1px solid var(--border);
        }
        
        .detail-row:last-child {
            border-bottom: none;
            padding-bottom: 0;
        }
        
        .detail-row:first-child {
            padding-top: 0;
        }

        .detail-label {
            font-weight: 500;
            color: var(--text-muted);
            font-size: 0.875rem;
        }

        .detail-value {
            font-weight: 600;
            color: var(--text-heading);
            font-size: 0.95rem;
        }

        .actions {
            display: flex;
            gap: 1rem;
            justify-content: center;
            flex-wrap: wrap;
        }

        .btn {
            display: inline-block;
            padding: 0.75rem 1.5rem;
            border-radius: 6px;
            font-weight: 600;
            font-size: 0.95rem;
            text-decoration: none;
            transition: all 0.2s ease;
            cursor: pointer;
        }

        .btn-primary {
            background-color: var(--primary);
            color: #ffffff;
            border: 1px solid var(--primary);
        }

        .btn-primary:hover {
            background-color: var(--primary-hover);
        }

        .btn-secondary {
            background-color: var(--surface);
            color: var(--text-heading);
            border: 1px solid var(--border);
        }

        .btn-secondary:hover {
            background-color: var(--bg-color);
            border-color: #cbd5e1;
        }

        .footer {
            margin-top: auto;
            text-align: center;
            padding: 2rem;
            color: var(--text-muted);
            font-size: 0.875rem;
        }
    </style>
</head>
<body>

    <nav class="top-nav">
        <div class="brand">
            <span class="brand-icon">📚</span>
            Enterprise Portal
        </div>
    </nav>

    <main class="main-container">
        <div class="success-card">
            <div class="icon-wrapper">
                ✓
            </div>
            <h1>Submission Recorded</h1>
            <p>Your academic coursework has been securely uploaded and recorded in the university system.</p>
            
            <div class="details-box">
                <div class="detail-row">
                    <span class="detail-label">Student Name</span>
                    <span class="detail-value"><s:property value="studentName"/></span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Student ID</span>
                    <span class="detail-value"><s:property value="studentId"/></span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Course</span>
                    <span class="detail-value"><s:property value="courseName"/></span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Assignment Title</span>
                    <span class="detail-value"><s:property value="assignmentTitle"/></span>
                </div>
            </div>

            <div class="actions">
                <a href="<s:url action='start'/>" class="btn btn-primary">Submit Another</a>
                <a href="<s:url action='adminLogin'/>" class="btn btn-secondary">Admin Portal</a>
            </div>
        </div>
    </main>

    <footer class="footer">
        &copy; 2026 Enterprise University Systems. All Rights Reserved.
    </footer>

</body>
</html>
