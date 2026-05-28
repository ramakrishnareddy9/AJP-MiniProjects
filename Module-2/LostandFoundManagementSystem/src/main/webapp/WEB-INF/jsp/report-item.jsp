<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Report Item - Campus Lost &amp; Found</title>
    <link rel="stylesheet" href="<s:url value='/assets/styles.css'/>"/>
</head>
<body>
<div class="layout" style="display: block;">

    <div class="topbar">
        <div class="topbar-title">
            <a href="<s:url action='home'/>" style="text-decoration: none;">
                <h1 style="display: flex; align-items: center; gap: 10px; color: var(--ink);">
                    <div style="background:linear-gradient(135deg, var(--primary), var(--accent));border-radius:8px;padding:6px;font-size:16px;">🔍</div>
                    Campus Lost & Found
                </h1>
            </a>
        </div>
        <div class="topbar-actions">
            <a href="<s:url action='home'/>" class="btn btn-ghost">Back to Home</a>
        </div>
    </div>

    <div class="container" style="max-width: 700px; margin-top: 40px;">
        <div class="page-header">
            <div class="page-header-left">
                <h1>📋 Report an Item</h1>
                <p>Provide detailed information to help us find a match within the campus.</p>
            </div>
        </div>

        <s:if test="hasActionErrors()">
            <div class="messages msg-error">⚠️ <s:actionerror/></div>
        </s:if>

        <div class="card">
            <s:form action="reportItem" method="post" theme="simple">
                <div class="form-grid">
                    <div class="form-group full" style="margin-bottom: 12px;">
                        <label>Report Type</label>
                        <select name="itemType" required>
                            <option value="LOST">I Lost Something</option>
                            <option value="FOUND">I Found Something</option>
                        </select>
                    </div>

                    <div class="form-group full">
                        <label>Item Title (Brief)</label>
                        <input type="text" name="title" required placeholder="E.g., Blue Hydroflask Water Bottle" />
                    </div>

                    <div class="form-group full">
                        <label>Location (Where was it lost/found?)</label>
                        <input type="text" name="location" required placeholder="E.g., Library 2nd Floor" />
                    </div>

                    <div class="form-group full">
                        <label>Detailed Description</label>
                        <textarea name="description" required placeholder="Color, brand, identifying marks, contents inside..."></textarea>
                    </div>

                    <div class="form-group full" style="margin-top: 16px;">
                        <h3 style="color: var(--primary); font-size: 16px; margin-bottom: 12px;">Your Contact Information</h3>
                    </div>

                    <div class="form-group full">
                        <label>Full Name</label>
                        <input type="text" name="reporterName" required placeholder="John Doe" />
                    </div>

                    <div class="form-group full">
                        <label>Email Address</label>
                        <input type="email" name="reporterEmail" required placeholder="example@campus.edu" />
                    </div>

                    <div class="form-group full">
                        <label>Phone Number</label>
                        <input type="tel" name="reporterPhone" required placeholder="123-456-7890" />
                    </div>
                </div>

                <div class="form-submit" style="margin-top: 24px;">
                    <button type="submit" class="btn-primary">Submit Report</button>
                </div>
            </s:form>
        </div>
    </div>
</div>
</body>
</html>
