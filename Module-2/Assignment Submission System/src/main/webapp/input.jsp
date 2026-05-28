<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Enterprise Assignment Portal</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary: #2563eb;
            --primary-hover: #1d4ed8;
            --primary-light: #eff6ff;
            --bg-color: #f8fafc;
            --surface: #ffffff;
            --border: #e2e8f0;
            --text-heading: #0f172a;
            --text-body: #334155;
            --text-muted: #64748b;
            --error-text: #ef4444;
            --error-bg: #fef2f2;
            --error-border: #f87171;
            --shadow-sm: 0 1px 2px 0 rgba(0, 0, 0, 0.05);
            --shadow-md: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
            --focus-ring: rgba(37, 99, 235, 0.3);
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

        .nav-links a {
            color: var(--text-muted);
            text-decoration: none;
            font-weight: 500;
            font-size: 0.875rem;
            padding: 0.5rem 1rem;
            border-radius: 6px;
            transition: all 0.2s ease;
        }

        .nav-links a:hover {
            background-color: var(--primary-light);
            color: var(--primary);
        }

        .main-container {
            width: 100%;
            max-width: 640px;
            margin: 3rem auto;
            padding: 0 1rem;
            box-sizing: border-box;
        }

        .form-card {
            background-color: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--border-radius);
            box-shadow: var(--shadow-md);
            overflow: hidden;
            animation: fadeIn 0.4s ease-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(10px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .card-header {
            padding: 2rem 2.5rem 1.5rem;
            border-bottom: 1px solid var(--border);
        }

        .card-header h1 {
            margin: 0;
            font-size: 1.5rem;
            font-weight: 600;
            color: var(--text-heading);
        }

        .card-header p {
            margin: 0.5rem 0 0 0;
            color: var(--text-muted);
            font-size: 0.95rem;
        }

        .card-body {
            padding: 2.5rem;
        }

        .form-group {
            margin-bottom: 1.5rem;
        }

        .form-group label {
            display: block;
            margin-bottom: 0.5rem;
            font-weight: 500;
            font-size: 0.875rem;
            color: var(--text-heading);
        }

        .form-control {
            width: 100%;
            padding: 0.625rem 0.875rem;
            font-size: 0.95rem;
            font-family: inherit;
            color: var(--text-heading);
            background-color: var(--surface);
            border: 1px solid var(--border);
            border-radius: 6px;
            box-sizing: border-box;
            transition: border-color 0.2s, box-shadow 0.2s;
        }

        .form-control:focus {
            outline: none;
            border-color: var(--primary);
            box-shadow: 0 0 0 3px var(--focus-ring);
        }

        .form-control::placeholder {
            color: #94a3b8;
        }

        textarea.form-control {
            min-height: 160px;
            resize: vertical;
            line-height: 1.5;
        }

        .btn-submit {
            width: 100%;
            padding: 0.75rem 1.5rem;
            font-size: 1rem;
            font-weight: 600;
            color: #ffffff;
            background-color: var(--primary);
            border: none;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.2s, transform 0.1s;
        }

        .btn-submit:hover {
            background-color: var(--primary-hover);
        }

        .btn-submit:active {
            transform: translateY(1px);
        }

        .error-message {
            color: var(--error-text);
            font-size: 0.85rem;
            display: block;
            margin-top: 0.4rem;
        }

        .global-errors {
            background-color: var(--error-bg);
            border-left: 4px solid var(--error-border);
            padding: 1rem 1.5rem;
            margin-bottom: 2rem;
            border-radius: 4px;
        }

        ul.errorMessage {
            list-style: none;
            margin: 0;
            padding: 0;
            color: var(--error-text);
            font-size: 0.9rem;
            font-weight: 500;
        }
        
        ul.errorMessage li {
            margin-bottom: 0.25rem;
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
        <div class="nav-links">
            <a href="<s:url action='adminLogin'/>">Admin Access</a>
        </div>
    </nav>

    <main class="main-container">
        
        <s:if test="hasActionErrors()">
            <div class="global-errors">
                <s:actionerror theme="simple" />
            </div>
        </s:if>

        <div class="form-card">
            <div class="card-header">
                <h1>Submit Assignment</h1>
                <p>Complete the form below to submit your coursework.</p>
            </div>
            
            <div class="card-body">
                <s:form action="submitAssignment" theme="simple" method="post">
                    
                    <div class="form-group">
                        <label for="studentName">Student Full Name</label>
                        <s:textfield id="studentName" name="studentName" cssClass="form-control" placeholder="e.g. John Doe" />
                        <s:fielderror fieldName="studentName" cssClass="error-message" />
                    </div>

                    <div class="form-group">
                        <label for="studentId">Student ID</label>
                        <s:textfield id="studentId" name="studentId" cssClass="form-control" placeholder="e.g. 231FA04C74" />
                        <s:fielderror fieldName="studentId" cssClass="error-message" />
                    </div>

                    <div class="form-group">
                        <label for="courseName">Course Name</label>
                        <s:textfield id="courseName" name="courseName" cssClass="form-control" placeholder="e.g. Advanced Java Programming" />
                        <s:fielderror fieldName="courseName" cssClass="error-message" />
                    </div>

                    <div class="form-group">
                        <label for="assignmentTitle">Assignment Title</label>
                        <s:textfield id="assignmentTitle" name="assignmentTitle" cssClass="form-control" placeholder="Enter assignment title" />
                        <s:fielderror fieldName="assignmentTitle" cssClass="error-message" />
                    </div>

                    <div class="form-group">
                        <label for="content">Assignment Content</label>
                        <s:textarea id="content" name="content" cssClass="form-control" placeholder="Paste your assignment content here (Min 300 words)" />
                        <s:fielderror fieldName="content" cssClass="error-message" />
                    </div>

                    <div class="form-group" style="margin-top: 2rem; margin-bottom: 0;">
                        <s:submit value="Submit Coursework" cssClass="btn-submit" />
                    </div>
                    
                </s:form>
            </div>
        </div>
    </main>

    <footer class="footer">
        &copy; 2026 Enterprise University Systems. All Rights Reserved.
    </footer>

</body>
</html>
