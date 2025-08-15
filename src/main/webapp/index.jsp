<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Legacy Sales System</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background-color: #f0f0f0; }
        .container { max-width: 800px; margin: 0 auto; background-color: white; padding: 30px; border-radius: 5px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .header { text-align: center; color: #003366; margin-bottom: 30px; }
        .welcome-button { display: block; width: 200px; margin: 20px auto; padding: 15px; background-color: #0066cc; color: white; text-decoration: none; text-align: center; border-radius: 5px; font-size: 16px; }
        .welcome-button:hover { background-color: #004499; }
        .system-info { background-color: #f9f9f9; padding: 15px; border-left: 4px solid #0066cc; margin-top: 20px; }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Welcome to Legacy Sales System</h1>
            <p>Enterprise Sales Management Platform</p>
        </div>
        
        <div style="text-align: center;">
            <p>This is the main entry point for the Legacy Sales Management System.</p>
            <a href="${pageContext.request.contextPath}/data/main" class="welcome-button">Enter System</a>
        </div>
        
        <div class="system-info">
            <h3>System Information:</h3>
            <ul>
                <li>Version: 1.0.0-LEGACY</li>
                <li>Environment: Development</li>
                <li>Database: H2 In-Memory</li>
                <li>Framework: Spring 4.3.30.RELEASE</li>
            </ul>
        </div>
    </div>
</body>
</html>