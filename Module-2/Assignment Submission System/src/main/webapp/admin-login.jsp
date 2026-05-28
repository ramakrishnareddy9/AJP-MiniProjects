<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Login - Enterprise Portal</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary: #2563eb;
            --primary-hover: #1d4ed8;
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
            justify-content: center;
            align-items: center;
        }

        .login-wrapper {
            width: 100%;
            max-width: 440px;
            padding: 2rem;
            box-sizing: border-box;
        }

        .login-card {
            background-color: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--border-radius);
            box-shadow: var(--shadow-md);
            padding: 2.5rem 2rem;
            animation: fadeIn 0.4s ease-out;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(10px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .card-header {
            text-align: center;
            margin-bottom: 2rem;
        }

        .brand-icon {
            color: var(--primary);
            font-size: 2.5rem;
            margin-bottom: 0.5rem;
            display: inline-block;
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

        .demo-hint {
            display: block;
            background-color: #fef3c7;
            color: #92400e;
            padding: 0.5rem;
            border-radius: 6px;
            font-size: 0.85rem;
            margin-top: 1rem;
            border: 1px solid #fde68a;
        }

        .form-group {
            margin-bottom: 1.25rem;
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
            margin-top: 1.5rem;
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
            padding: 1rem 1.25rem;
            margin-bottom: 1.5rem;
            border-radius: 4px;
        }

        ul.errorMessage {
            list-style: none;
            margin: 0;
            padding: 0;
            color: var(--error-text);
            font-size: 0.85rem;
            font-weight: 500;
        }

        .footer-link {
            display: block;
            text-align: center;
            margin-top: 1.5rem;
            color: var(--primary);
            text-decoration: none;
            font-size: 0.9rem;
            font-weight: 500;
        }
        
        .footer-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="login-wrapper">
        <div class="login-card">
            <div class="card-header">
                <span class="brand-icon">🛡️</span>
                <h1>Admin Authentication</h1>
                <p>Enterprise Management Console</p>
                <div class="demo-hint">Demo Credentials: admin / admin123</div>
            </div>

            <s:if test="hasActionErrors()">
                <div class="global-errors">
                    <s:actionerror theme="simple"/>
                </div>
            </s:if>

            <s:form action="adminLoginSubmit" method="post" theme="simple">
                <div class="form-group">
                    <label for="username">Username</label>
                    <s:textfield id="username" name="username" cssClass="form-control" />
                    <s:fielderror fieldName="username" cssClass="error-message" />
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <s:password id="password" name="password" cssClass="form-control" />
                    <s:fielderror fieldName="password" cssClass="error-message" />
                </div>

                <s:submit value="Sign In" cssClass="btn-submit" />
            </s:form>

            <a class="footer-link" href="<s:url action='start'/>">&larr; Return to Student Portal</a>
        </div>
    </div>

</body>
</html>
