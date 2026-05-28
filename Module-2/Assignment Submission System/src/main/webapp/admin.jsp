<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - Enterprise Portal</title>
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
            position: sticky;
            top: 0;
            z-index: 10;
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

        .nav-actions {
            display: flex;
            gap: 1rem;
            align-items: center;
        }

        .admin-badge {
            background-color: #e0f2fe;
            color: #0369a1;
            padding: 0.25rem 0.6rem;
            border-radius: 9999px;
            font-size: 0.75rem;
            font-weight: 600;
            display: flex;
            align-items: center;
            gap: 0.3rem;
            border: 1px solid #bae6fd;
        }

        .btn {
            display: inline-block;
            padding: 0.5rem 1rem;
            border-radius: 6px;
            font-weight: 500;
            font-size: 0.875rem;
            text-decoration: none;
            transition: all 0.2s ease;
            cursor: pointer;
        }

        .btn-outline {
            background-color: var(--surface);
            color: var(--text-heading);
            border: 1px solid var(--border);
        }

        .btn-outline:hover {
            background-color: var(--bg-color);
            border-color: #cbd5e1;
        }

        .main-container {
            width: 100%;
            max-width: 1280px;
            margin: 2.5rem auto;
            padding: 0 1.5rem;
            box-sizing: border-box;
            flex-grow: 1;
        }

        .page-header {
            display: flex;
            justify-content: space-between;
            align-items: flex-end;
            margin-bottom: 1.5rem;
            padding-bottom: 1.5rem;
            border-bottom: 1px solid var(--border);
        }

        .page-title h1 {
            margin: 0;
            font-size: 1.75rem;
            font-weight: 600;
            color: var(--text-heading);
        }

        .page-title p {
            margin: 0.5rem 0 0 0;
            color: var(--text-muted);
            font-size: 0.95rem;
        }

        .stats-badge {
            font-size: 0.85rem;
            color: var(--text-muted);
            background-color: var(--surface);
            border: 1px solid var(--border);
            padding: 0.35rem 0.75rem;
            border-radius: 6px;
            box-shadow: var(--shadow-sm);
        }

        .global-errors {
            background-color: var(--error-bg);
            border-left: 4px solid var(--error-border);
            padding: 1rem 1.25rem;
            margin-bottom: 1.5rem;
            border-radius: 4px;
        }

        .table-card {
            background-color: var(--surface);
            border: 1px solid var(--border);
            border-radius: var(--border-radius);
            box-shadow: var(--shadow-sm);
            overflow: hidden;
        }

        .table-responsive {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
            min-width: 900px;
        }

        th {
            background-color: #f1f5f9;
            color: var(--text-heading);
            font-weight: 600;
            font-size: 0.85rem;
            text-transform: uppercase;
            letter-spacing: 0.05em;
            padding: 1rem 1.25rem;
            border-bottom: 1px solid var(--border);
        }

        td {
            padding: 1rem 1.25rem;
            border-bottom: 1px solid var(--border);
            font-size: 0.9rem;
            vertical-align: top;
            color: var(--text-body);
        }

        tbody tr:last-child td {
            border-bottom: none;
        }

        tbody tr:hover {
            background-color: #f8fafc;
        }

        td.id-col {
            font-weight: 500;
            color: var(--text-muted);
            width: 60px;
        }

        td.student-col {
            font-weight: 500;
            color: var(--text-heading);
        }
        
        td.course-col {
            color: #0369a1;
            font-weight: 500;
        }

        td.content-col {
            max-width: 400px;
            white-space: pre-wrap;
            line-height: 1.5;
            color: var(--text-muted);
            font-size: 0.85rem;
        }

        .empty-state {
            padding: 4rem 2rem;
            text-align: center;
            color: var(--text-muted);
        }

        .empty-icon {
            font-size: 3rem;
            color: #ccc;
            margin-bottom: 1rem;
            display: block;
        }

        @media (max-width: 768px) {
            .page-header {
                flex-direction: column;
                align-items: flex-start;
                gap: 1rem;
            }
        }
    </style>
</head>
<body>

    <nav class="top-nav">
        <div class="brand">
            <span class="brand-icon">🛡️</span>
            Enterprise Console
        </div>
        <div class="nav-actions">
            <span class="admin-badge">
                <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path><circle cx="12" cy="7" r="4"></circle></svg>
                <s:property value="adminUsername"/>
            </span>
            <a class="btn btn-outline" href="<s:url action='start'/>">Portal</a>
            <a class="btn btn-outline" href="<s:url action='adminLogout'/>" style="color: #b91c1c; border-color: #fca5a5; background-color: #fef2f2;">Logout</a>
        </div>
    </nav>

    <main class="main-container">

        <div class="page-header">
            <div class="page-title">
                <h1>Student Deliverables</h1>
                <p>Monitor and review course assignments.</p>
            </div>
            <div class="stats-badge">
                Total Submissions: <strong><s:property value="totalAssignments"/></strong>
            </div>
        </div>

        <s:if test="hasActionErrors()">
            <div class="global-errors">
                <s:actionerror theme="simple"/>
            </div>
        </s:if>

        <div class="table-card">
            <s:if test="assignments == null || assignments.isEmpty()">
                <div class="empty-state">
                    <span class="empty-icon">📭</span>
                    <p>No coursework submissions available to display.</p>
                </div>
            </s:if>
            <s:else>
                <div class="table-responsive">
                    <table>
                        <thead>
                            <tr>
                                <th>Ref #</th>
                                <th>Student Name</th>
                                <th>ID Number</th>
                                <th>Course Topic</th>
                                <th>Title</th>
                                <th>Content</th>
                            </tr>
                        </thead>
                        <tbody>
                            <s:iterator value="assignments">
                                <tr>
                                    <td class="id-col">#<s:property value="id"/></td>
                                    <td class="student-col"><s:property value="studentName"/></td>
                                    <td><s:property value="studentId"/></td>
                                    <td class="course-col"><s:property value="courseName"/></td>
                                    <td><s:property value="assignmentTitle"/></td>
                                    <td class="content-col"><s:property value="content"/></td>
                                </tr>
                            </s:iterator>
                        </tbody>
                    </table>
                </div>
            </s:else>
        </div>
    </main>

</body>
</html>
