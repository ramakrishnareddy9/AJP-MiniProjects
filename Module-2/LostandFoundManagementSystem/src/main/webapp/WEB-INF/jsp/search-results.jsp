<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Search Items - Campus Lost &amp; Found</title>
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

    <div class="container" style="margin-top: 40px;">
        <div class="page-header">
            <div class="page-header-left">
                <h1>🔎 Search Records</h1>
                <p>Lookup database entries to find potential matches.</p>
            </div>
            <div class="simple-nav">
                <a href="<s:url action='reportItem'/>" class="btn-primary" style="padding:10px 20px;">Report New Item</a>
            </div>
        </div>

        <!-- Search Form -->
        <div class="card">
            <div class="card-header">
                <h2>🔍 Filters</h2>
            </div>
            <s:form action="searchItems" method="get" cssClass="form-grid" theme="simple">
                <div class="form-group">
                    <label>Search Type</label>
                    <s:select name="itemType" list="#{'FOUND':'🟢 FOUND items (for lost item search)','LOST':'🔴 LOST items'}"/>
                </div>
                <div class="form-group">
                    <label>Keyword</label>
                    <s:textfield name="query" placeholder="e.g. blue bag, wallet…"/>
                </div>
                <div class="full" style="display:flex;justify-content:flex-end;">
                    <button type="submit" class="btn-primary" style="width:auto;padding:10px 28px;">🔎 Search</button>
                </div>
            </s:form>
        </div>

        <!-- Results -->
        <div class="card">
            <div class="card-header">
                <h2>📊 Results</h2>
            </div>
            <div class="table-wrap">
                <s:if test="results == null || results.isEmpty()">
                    <div class="empty-state">
                        <div class="empty-icon">🔍</div>
                        <p>No results found. Try a different keyword.</p>
                    </div>
                </s:if>
                <s:else>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Type</th>
                            <th>Title & Reporter</th>
                            <th>Description</th>
                            <th>Location</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                    <s:iterator value="results">
                        <tr>
                            <td style="color:var(--muted);font-size:12px;">#<s:property value="id"/></td>
                            <td><span class="chip <s:property value='itemType'/>"><s:property value="itemType"/></span></td>
                            <td>
                                <strong><s:property value="title"/></strong><br>
                                <span style="font-size:11px;color:var(--muted);"><s:property value="reporterName"/></span>
                            </td>
                            <td style="color:var(--muted);max-width:240px;"><s:property value="description"/></td>
                            <td>📍 <s:property value="location"/></td>
                            <td><span class="badge <s:property value='status'/>"><s:property value="status"/></span></td>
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
