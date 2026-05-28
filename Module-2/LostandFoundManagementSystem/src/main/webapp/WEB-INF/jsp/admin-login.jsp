<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Login - Lost & Found System</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        body {
            font-family: 'Inter', sans-serif;
            margin: 0;
            padding: 0;
            background-color: #0d1117;
            color: #c9d1d9;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .login-card {
            background-color: #161b22;
            border: 1px solid #30363d;
            border-radius: 8px;
            padding: 32px;
            width: 100%;
            max-width: 400px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.5);
            text-align: center;
        }
        h2 {
            margin-top: 0;
            font-weight: 600;
            color: #f0f6fc;
            margin-bottom: 24px;
        }
        .form-group {
            margin-bottom: 24px;
            text-align: left;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-size: 14px;
            font-weight: 500;
            color: #8b949e;
        }
        input[type="password"] {
            width: 100%;
            box-sizing: border-box;
            background-color: #0d1117;
            border: 1px solid #30363d;
            border-radius: 6px;
            padding: 10px 12px;
            color: #c9d1d9;
            font-family: inherit;
            font-size: 14px;
            transition: border-color 0.2s, box-shadow 0.2s;
        }
        input[type="password"]:focus {
            outline: none;
            border-color: #58a6ff;
            box-shadow: 0 0 0 3px rgba(88, 166, 255, 0.3);
        }
        .btn {
            background-color: #238636;
            color: #ffffff;
            border: 1px solid rgba(240, 246, 252, 0.1);
            border-radius: 6px;
            padding: 10px 16px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            width: 100%;
            transition: background-color 0.2s, border-color 0.2s;
        }
        .btn:hover {
            background-color: #2ea043;
            border-color: rgba(240, 246, 252, 0.1);
        }
        .error-message {
            background-color: rgba(248, 81, 73, 0.1);
            color: #ff7b72;
            border: 1px solid rgba(248, 81, 73, 0.4);
            border-radius: 6px;
            padding: 12px;
            margin-bottom: 20px;
            font-size: 14px;
            text-align: left;
        }
        .back-link {
            display: inline-block;
            margin-top: 24px;
            color: #58a6ff;
            text-decoration: none;
            font-size: 14px;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="login-card">
        <h2>Admin Authentication</h2>
        
        <s:if test="hasActionErrors()">
            <div class="error-message">
                <s:actionerror theme="simple"/>
            </div>
        </s:if>

        <s:form action="adminLogin" method="post" theme="simple">
            <div class="form-group">
                <label>Administrator Password</label>
                <input type="password" name="password" required autofocus />
            </div>
            
            <button type="submit" class="btn">Authenticatate</button>
        </s:form>
        
        <a href="<s:url action='home'/>" class="back-link">&larr; Back to Home</a>
    </div>

</body>
</html>
