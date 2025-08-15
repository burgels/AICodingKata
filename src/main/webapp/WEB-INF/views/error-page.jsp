<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>System Error</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #cc0000; color: white; padding: 15px; margin-bottom: 20px; }
        .error-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        .error-message { background-color: #ffe6e6; padding: 15px; border: 1px solid #ffcccc; border-radius: 3px; margin-bottom: 20px; }
        .back-link { color: #0066cc; text-decoration: none; margin-top: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <div class="header">
        <h1>System Error</h1>
    </div>
    
    <div class="error-area">
        <div class="error-message">
            <h3>An error occurred:</h3>
            <p>${errorMessage}</p>
        </div>
        
        <p>Please try again or contact system administrator if the problem persists.</p>
        
        <a href="${pageContext.request.contextPath}/data/main" class="back-link">← Return to Dashboard</a>
    </div>
</body>
</html>