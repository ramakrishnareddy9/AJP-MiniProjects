<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Campus Lost &amp; Found</title>
    <link rel="stylesheet" href="<s:url value='/assets/styles.css'/>"/>
</head>
<body>
<div class="layout" style="display: block;">

    <div class="topbar" style="border-bottom: 1px solid var(--border);">
        <div class="topbar-title">
            <h1 style="display: flex; align-items: center; gap: 10px;">
                <div style="background:linear-gradient(135deg, var(--primary), var(--accent));border-radius:8px;padding:6px;font-size:16px;">🔍</div>
                Campus Lost & Found
            </h1>
        </div>
        <div class="topbar-actions">
            <s:if test="#session.isAdmin == true">
                <span style="font-size: 13px; color: var(--muted); margin-right: 12px;">Admin Mode</span>
                <a href="<s:url action='admin'/>" class="btn btn-primary" style="background:#2d2b60;color:var(--primary);border:1px solid #6c63ff33;">Admin Area</a>
                <a href="<s:url action='adminLogout'/>" class="btn btn-warn" style="margin-left:8px;">Logout</a>
            </s:if>
            <s:else>
                <a href="<s:url action='adminLogin'/>" class="btn btn-ghost">Admin Login</a>
            </s:else>
        </div>
    </div>

    <!-- Action Messages -->
    <div style="max-width: 1100px; margin: 24px auto 0;">
        <s:if test="#session.flashMessage != null">
            <div class="messages msg-success">✅ <s:property value="#session.flashMessage" /></div>
            <s:set var="clear" value="#session.remove('flashMessage')" />
        </s:if>
    </div>

    <div class="container" style="text-align: center; margin-top: 60px;">
        <h2 style="font-size: 42px; font-weight: 800; margin-bottom: 16px; background: linear-gradient(to right, var(--ink), var(--accent)); -webkit-background-clip: text; -webkit-text-fill-color: transparent;">Lost something? Found something?</h2>
        <p style="font-size: 16px; color: var(--muted); max-width: 600px; margin: 0 auto 40px; line-height: 1.6;">
            A unified platform for our campus to report lost properties and find their rightful owners securely and seamlessly.
        </p>
        
        <div style="display: flex; gap: 16px; justify-content: center; margin-bottom: 60px;">
            <a href="<s:url action='reportItem'/>" class="btn btn-primary" style="padding: 14px 28px; font-size: 16px;">Report an Item</a>
            <a href="<s:url action='searchItems'/>" class="btn btn-ghost" style="padding: 14px 28px; font-size: 16px;">Browse Found Items</a>
        </div>

        <!-- Recent Reports Table -->
        <div class="card" style="text-align: left;">
            <div class="card-header">
                <h2>📦 Recent Public Activity</h2>
            </div>
            <div class="table-wrap">
                <s:if test="recentItems == null || recentItems.isEmpty()">
                    <div class="empty-state">
                        <div class="empty-icon">📭</div>
                        <p>No reports currently available.</p>
                    </div>
                </s:if>
                <s:else>
                <table>
                    <thead>
                        <tr>
                            <th>Type</th>
                            <th>Item Details</th>
                            <th>Location</th>
                            <th>Status</th>
                            <th>Date</th>
                        </tr>
                    </thead>
                    <tbody>
                    <s:iterator value="recentItems">
                        <tr>
                            <td><span class="chip <s:property value='itemType'/>"><s:property value="itemType"/></span></td>
                            <td>
                                <strong><s:property value="title"/></strong><br>
                                <span style="font-size: 12px; color: var(--muted);"><s:property value="description"/></span>
                            </td>
                            <td>📍 <s:property value="location"/></td>
                            <td><span class="badge <s:property value='status'/>"><s:property value="status"/></span></td>
                            <td style="color:var(--muted);font-size:12px;"><s:date name="reportedAt" format="MMM dd, yyyy" /></td>
                        </tr>
                    </s:iterator>
                    </tbody>
                </table>
                </s:else>
            </div>
        </div>
    </div>
</div>
</body>
</html>
