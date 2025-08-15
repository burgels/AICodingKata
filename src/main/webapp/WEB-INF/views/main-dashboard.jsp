<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>${pageTitle}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .menu-container { background-color: white; padding: 20px; border: 1px solid #ddd; margin-bottom: 20px; }
        .menu-item { display: inline-block; margin: 10px; padding: 10px 15px; background-color: #0066cc; color: white; text-decoration: none; border-radius: 3px; }
        .menu-item:hover { background-color: #004499; }
        .content-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        .footer { margin-top: 20px; text-align: center; font-size: 12px; color: #666; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Legacy Sales Management System</h1>
        <p>Current Time: <fmt:formatDate value="${currentTime}" pattern="MM/dd/yyyy HH:mm:ss" /></p>
    </div>
    
    <div class="menu-container">
        <h3>Main Navigation</h3>
        <a href="${pageContext.request.contextPath}/data/sales/view" class="menu-item">View Sales Data</a>
        <a href="${pageContext.request.contextPath}/data/reports/monthly" class="menu-item">Monthly Reports</a>
        <a href="${pageContext.request.contextPath}/invoice/create" class="menu-item">Generate Invoice</a>
        <a href="${pageContext.request.contextPath}/invoice/pending" class="menu-item">Pending Invoices</a>
    </div>
    
    <div class="content-area">
        <h2>Welcome to the Sales Data Management System</h2>
        <p>This system allows you to:</p>
        <ul>
            <li>View and filter sales data</li>
            <li>Generate monthly sales reports</li>
            <li>Create and manage invoices</li>
            <li>Process monthly data</li>
        </ul>
        
        <h3>Quick Actions</h3>
        <form action="${pageContext.request.contextPath}/data/process/monthly" method="post" style="margin-bottom: 20px;">
            <label>Process Monthly Data:</label>
            <select name="month">
                <option value="1">January</option>
                <option value="2">February</option>
                <option value="3">March</option>
                <option value="4">April</option>
                <option value="5">May</option>
                <option value="6">June</option>
                <option value="7">July</option>
                <option value="8">August</option>
                <option value="9">September</option>
                <option value="10">October</option>
                <option value="11">November</option>
                <option value="12">December</option>
            </select>
            <select name="year">
                <option value="2023">2023</option>
                <option value="2024">2024</option>
            </select>
            <button type="submit" style="background-color: #0066cc; color: white; border: none; padding: 5px 10px; border-radius: 3px;">Process Data</button>
        </form>
    </div>
    
    <div class="footer">
        <p>&copy; 2024 Enterprise Sales System v1.0 - Legacy Version</p>
    </div>
</body>
</html>