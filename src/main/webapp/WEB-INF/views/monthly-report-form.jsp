<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Monthly Report Generation</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .form-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; }
        .form-group select, .form-group input { padding: 8px; border: 1px solid #ddd; border-radius: 3px; }
        .submit-button { background-color: #0066cc; color: white; border: none; padding: 10px 20px; border-radius: 3px; margin-top: 10px; }
        .submit-button:hover { background-color: #004499; }
        .back-link { color: #0066cc; text-decoration: none; margin-bottom: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
        .format-options { display: flex; gap: 10px; margin-top: 10px; }
        .format-options input[type="radio"] { margin-right: 5px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>${reportTitle}</h1>
        <a href="${pageContext.request.contextPath}/data/main" class="back-link" style="color: white;">← Back to Dashboard</a>
    </div>
    
    <div class="form-area">
        <h3>Generate Monthly Sales Report</h3>
        
        <form action="${pageContext.request.contextPath}/data/reports/generate" method="post">
            <div class="form-group">
                <label for="monthVal">Select Month:</label>
                <select name="monthVal" id="monthVal" required>
                    <option value="">-- Select Month --</option>
                    <option value="1">January</option>
                    <option value="2">February</option>
                    <option value="3">March</option>
                    <option value="4">April</option>
                    <option value="5">May</option>
                    <option value="6">June</option>
                    <option value="7">July</option>
                    <option value="8" selected>August</option>
                    <option value="9">September</option>
                    <option value="10">October</option>
                    <option value="11">November</option>
                    <option value="12">December</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="yearVal">Select Year:</label>
                <select name="yearVal" id="yearVal" required>
                    <option value="">-- Select Year --</option>
                    <option value="2022">2022</option>
                    <option value="2023">2023</option>
                    <option value="2024">2024</option>
                    <option value="2025" selected>2025</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>Report Format:</label>
                <div class="format-options">
                    <label><input type="radio" name="reportFormat" value="html" checked> View Online</label>
                    <label><input type="radio" name="reportFormat" value="excel"> Download Excel</label>
                    <label><input type="radio" name="reportFormat" value="pdf"> Download PDF</label>
                </div>
            </div>
            
            <button type="submit" class="submit-button">Generate Report</button>
        </form>
    </div>
</body>
</html>