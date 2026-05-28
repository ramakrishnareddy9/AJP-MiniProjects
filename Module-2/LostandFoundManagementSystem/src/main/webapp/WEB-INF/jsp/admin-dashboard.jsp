<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Admin Dashboard - Campus Lost &amp; Found</title>
    <link rel="stylesheet" href="<s:url value='/assets/styles.css'/>"/>
    <style>
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 16px;
            margin-bottom: 32px;
        }
        .stat-card {
            background: linear-gradient(135deg, #6c63ff, #5a54d4);
            color: white;
            padding: 24px;
            border-radius: 8px;
            text-align: center;
        }
        .stat-number {
            font-size: 32px;
            font-weight: bold;
            margin-bottom: 8px;
        }
        .stat-label {
            font-size: 14px;
            opacity: 0.9;
        }
    </style>
</head>
<body>
<div class="layout">

    <div class="sidebar" style="border-right-color: #6c63ff33; background: #151824;">
        <div class="sidebar-brand" style="border-bottom-color: #6c63ff33;">
            <div class="logo-icon" style="background:#2d2b60;">🛡️</div>
            <h2>Admin Area</h2>
            <span>System Management</span>
        </div>
        <div class="sidebar-nav">
            <span class="nav-label">Management</span>
            <a href="<s:url action='admin'/>" class="nav-link active">📋 Dashboard</a>
            
            <span class="nav-label" style="margin-top:24px;">Public Area</span>
            <a href="<s:url action='home'/>" class="nav-link">🏠 Return Home</a>
        </div>
        <div style="margin-top: auto; padding: 16px;">
            <a href="<s:url action='adminLogout'/>" class="btn btn-warn" style="width:100%; justify-content:center;">🚪 Logout</a>
        </div>
    </div>

    <div class="main">
        <div class="topbar">
            <div class="topbar-title">
                <h1>Admin Control Panel</h1>
                <p>Manage system verifications and resolutions</p>
            </div>
            <div class="topbar-actions">
                <span class="badge" style="background:var(--primary);color:white;">ADMIN</span>
                <div class="avatar">A</div>
                <span style="font-size: 14px; font-weight: 600;">System Administrator</span>
            </div>
        </div>

        <div class="page-content">
            <!-- Action Messages -->
            <s:if test="hasActionMessages()">
                <div class="messages msg-success">✅ <s:actionmessage/></div>
            </s:if>
            <s:if test="hasActionErrors()">
                <div class="messages msg-error">⚠️ <s:actionerror/></div>
            </s:if>

            <!-- Statistics Overview -->
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-number"><s:property value="totalItems"/></div>
                    <div class="stat-label">Total Items Reported</div>
                </div>
                <div class="stat-card" style="background: linear-gradient(135deg, #f093fb, #f5576c);">
                    <div class="stat-number"><s:property value="pendingItems != null ? pendingItems.size() : 0"/></div>
                    <div class="stat-label">Pending Verification</div>
                </div>
                <div class="stat-card" style="background: linear-gradient(135deg, #4facfe, #00f2fe);">
                    <div class="stat-number"><s:property value="totalMatches"/></div>
                    <div class="stat-label">Matched Items</div>
                </div>
                <div class="stat-card" style="background: linear-gradient(135deg, #43e97b, #38f9d7);">
                    <div class="stat-number"><s:property value="recentItems != null ? recentItems.size() : 0"/></div>
                    <div class="stat-label">Recent Items (30 days)</div>
                </div>
            </div>

            <!-- Pending Verification Section -->
            <div class="card">
                <div class="card-header">
                    <h2>🔍 Items Pending Verification (Found Items)</h2>
                    <p style="margin: 8px 0 0 0; font-size: 12px; color: var(--muted);">Verify authenticity of found items before creating matches</p>
                </div>
                <div class="table-wrap">
                    <s:if test="pendingItems == null || pendingItems.isEmpty()">
                        <div class="empty-state">
                            <div class="empty-icon">✅</div>
                            <p>All found items have been verified.</p>
                        </div>
                    </s:if>
                    <s:else>
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Report Info</th>
                                <th>Type & Description</th>
                                <th>Reporter Contact</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                        <s:iterator value="pendingItems">
                            <tr>
                                <td style="color:var(--muted);font-size:12px; font-weight:600;">#<s:property value="id"/></td>
                                <td>
                                    <strong><s:property value="title"/></strong><br>
                                    <span style="font-size:12px;color:var(--muted);">📍 <s:property value="location"/></span>
                                </td>
                                <td>
                                    <span class="chip FOUND">FOUND</span><br>
                                    <span style="font-size:12px;color:var(--muted);max-width:250px;display:inline-block;"><s:property value="description"/></span>
                                </td>
                                <td>
                                    <div style="font-size:13px;font-weight:600;"><s:property value="reporterName"/></div>
                                    <div style="font-size:11px;color:var(--muted);"><s:property value="reporterEmail"/></div>
                                    <div style="font-size:11px;color:var(--muted);"><s:property value="reporterPhone"/></div>
                                </td>
                                <td>
                                    <div style="display:flex; gap:8px; flex-wrap: wrap;">
                                        <a href="<s:url action='verifyFoundItem'><s:param name='itemId' value='id'/></s:url>" class="btn btn-ok" style="font-size:12px; padding:6px 12px;" onclick="return confirm('Verify this found item? It will be available for matching.');">✓ Verify</a>
                                        <a href="<s:url action='resolveItem'><s:param name='itemId' value='id'/></s:url>" class="btn btn-warn" style="font-size:12px; padding:6px 12px;" onclick="return confirm('Reject this report?');">✕ Reject</a>
                                    </div>
                                </td>
                            </tr>
                        </s:iterator>
                        </tbody>
                    </table>
                    </s:else>
                </div>
            </div>

            <!-- Matched Items Section -->
            <div class="card" style="margin-top: 32px;">
                <div class="card-header">
                    <h2>🔗 Matched Items - Pending Resolution</h2>
                    <p style="margin: 8px 0 0 0; font-size: 12px; color: var(--muted);">Matches between lost and found items waiting for completion</p>
                </div>
                <div class="table-wrap">
                    <s:if test="matchedItems == null || matchedItems.isEmpty()">
                        <div class="empty-state">
                            <div class="empty-icon">🎉</div>
                            <p>No pending matches. All matched items have been resolved or cancelled.</p>
                        </div>
                    </s:if>
                    <s:else>
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Lost Item</th>
                                <th>Found Item</th>
                                <th>Confidence</th>
                                <th>Status</th>
                                <th>Created Date</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                        <s:iterator value="matchedItems">
                            <tr>
                                <td style="color:var(--muted);font-size:12px;font-weight:600;">#<s:property value="id"/></td>
                                <td>
                                    <s:property value="lostItem.title"/><br>
                                    <span style="font-size:11px;color:var(--muted);">📍 <s:property value="lostItem.location"/></span>
                                </td>
                                <td>
                                    <s:property value="foundItem.title"/><br>
                                    <span style="font-size:11px;color:var(--muted);">📍 <s:property value="foundItem.location"/></span>
                                </td>
                                <td>
                                    <s:if test="confidenceScore >= 0.8">
                                        <span class="chip" style="background: linear-gradient(135deg, #43e97b, #38f9d7); color: white;">
                                            <s:property value="%{@java.lang.String.format('%.1f%%', confidenceScore * 100)}"/>
                                        </span>
                                    </s:if>
                                    <s:else>
                                        <span class="chip" style="background: linear-gradient(135deg, #ffd89b, #19547b); color: white;">
                                            <s:property value="%{@java.lang.String.format('%.1f%%', confidenceScore * 100)}"/>
                                        </span>
                                    </s:else>
                                </td>
                                <td>
                                    <span class="chip <s:property value='status'/>" style="font-size:11px;"><s:property value="status"/></span>
                                </td>
                                <td style="font-size:12px;color:var(--muted);">
                                    <s:date name="createdAt" format="MMM dd, yyyy"/>
                                </td>
                                <td>
                                    <a href="<s:url action='markItemAsReturned'><s:param name='matchId' value='id'/></s:url>" class="btn btn-ok" style="font-size:12px; padding:6px 12px;" onclick="return confirm('Mark this matched item as successfully returned?');">✓ Item Returned</a>
                                </td>
                            </tr>
                        </s:iterator>
                        </tbody>
                    </table>
                    </s:else>
                </div>
            </div>

            <!-- Recent Items Section -->
            <div class="card" style="margin-top: 32px;">
                <div class="card-header">
                    <h2>📋 Recent System Activity (Last 30 Days)</h2>
                    <p style="margin: 8px 0 0 0; font-size: 12px; color: var(--muted);">Overview of all reported items in the system</p>
                </div>
                <div class="table-wrap">
                    <s:if test="recentItems == null || recentItems.isEmpty()">
                        <div class="empty-state">
                            <div class="empty-icon">📭</div>
                            <p>No recent items reported.</p>
                        </div>
                    </s:if>
                    <s:else>
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Item Title</th>
                                <th>Type</th>
                                <th>Location</th>
                                <th>Status</th>
                                <th>Reporter</th>
                                <th>Date</th>
                            </tr>
                        </thead>
                        <tbody>
                        <s:iterator value="recentItems">
                            <tr>
                                <td style="color:var(--muted);font-size:12px;font-weight:600;">#<s:property value="id"/></td>
                                <td><strong><s:property value="title"/></strong></td>
                                <td><span class="chip <s:property value='itemType'/>"><s:property value="itemType"/></span></td>
                                <td>📍 <s:property value="location"/></td>
                                <td><span class="chip <s:property value='status'/>"><s:property value="status"/></span></td>
                                <td style="font-size:12px;"><s:property value="reporterName"/></td>
                                <td style="font-size:12px;color:var(--muted);">
                                    <s:date name="reportedAt" format="MMM dd, yyyy"/>
                                </td>
                            </tr>
                        </s:iterator>
                        </tbody>
                    </table>
                    </s:else>
                </div>
            </div>

            <!-- Returned/Resolved Items Section -->
            <div class="card" style="margin-top: 32px;">
                <div class="card-header">
                    <h2>✅ Returned Items - Successfully Resolved</h2>
                    <p style="margin: 8px 0 0 0; font-size: 12px; color: var(--muted);">Items that have been retrieved and resolved</p>
                </div>
                <div class="table-wrap">
                    <s:if test="resolvedItems == null || resolvedItems.isEmpty()">
                        <div class="empty-state">
                            <div class="empty-icon">📦</div>
                            <p>No items have been marked as returned yet.</p>
                        </div>
                    </s:if>
                    <s:else>
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Item Title</th>
                                <th>Type</th>
                                <th>Location</th>
                                <th>Reporter</th>
                                <th>Resolved Date</th>
                            </tr>
                        </thead>
                        <tbody>
                        <s:iterator value="resolvedItems">
                            <tr style="background: rgba(67, 233, 123, 0.1);">
                                <td style="color:var(--muted);font-size:12px;font-weight:600;">#<s:property value="id"/></td>
                                <td><strong><s:property value="title"/></strong></td>
                                <td><span class="chip <s:property value='itemType'/>"><s:property value="itemType"/></span></td>
                                <td>📍 <s:property value="location"/></td>
                                <td style="font-size:12px;"><s:property value="reporterName"/></td>
                                <td style="font-size:12px;color:var(--muted);">
                                    <s:date name="resolvedAt" format="MMM dd, yyyy"/>
                                </td>
                            </tr>
                        </s:iterator>
                        </tbody>
                    </table>
                    </s:else>
                </div>
            </div>
        </div>
    </div>

</div>
</body>
</html>
