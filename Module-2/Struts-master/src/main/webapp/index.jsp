<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Management</title>
    <style>
        /* Add your CSS styles here */
        body {
            font-family: Arial, sans-serif;
        }
        h1 {
            color: #333;
        }
        .operation-links {
            margin-top: 20px;
        }
        .operation-links a {
            margin-right: 10px;
            text-decoration: none;
            padding: 5px 10px;
            background-color: #007bff;
            color: #fff;
            border: 1px solid #007bff;
            border-radius: 5px;
        }
        .operation-links a:hover {
            background-color: #0056b3;
            border-color: #0056b3;
        }
        .action-messages { color: green; margin-bottom: 10px; }
        .action-errors { color: red; margin-bottom: 10px; }
    </style>
</head>
<body>
    <h1>Employee Management</h1>
    
    <s:if test="hasActionMessages()">
        <div class="action-messages"><s:actionmessage/></div>
    </s:if>
    <s:if test="hasActionErrors()">
        <div class="action-errors"><s:actionerror/></div>
    </s:if>
    
    <div class="operation-links">
        <a href="${pageContext.request.contextPath}/createEmployee.jsp">Create Employee</a>
        <a href="${pageContext.request.contextPath}/listEmployees.jsp">List Employees</a>
        <a href="${pageContext.request.contextPath}/updateEmployee.jsp">Update Employee</a>
        <a href="${pageContext.request.contextPath}/deleteEmployee.jsp">Delete Employee</a>
    </div>
</body>
</html>
