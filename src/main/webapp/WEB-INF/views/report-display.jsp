<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Monthly Report Display</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .report-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        .summary-section { background-color: #f9f9f9; padding: 15px; margin-bottom: 20px; border-left: 4px solid #0066cc; }
        .breakdown-section { margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .back-link { color: #0066cc; text-decoration: none; margin-bottom: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
        .report-title { color: #003366; margin-bottom: 20px; }
        .summary-item { margin-bottom: 10px; }
        .summary-label { font-weight: bold; color: #003366; }
        .summary-value { color: #006600; font-size: 18px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Monthly Sales Report</h1>
        <a href="${pageContext.request.contextPath}/data/reports/monthly" class="back-link" style="color: white;">← Generate New Report</a>
    </div>
    
    <div class="report-area">
        <div class="report-title">
            <h2>Sales Report for ${reportMonth}/${reportYear}</h2>
        </div>
        
        <div class="summary-section">
            <h3>Summary</h3>
            <div class="summary-item">
                <span class="summary-label">Total Sales Amount:</span>
                <span class="summary-value">$<fmt:formatNumber value="${reportData.totalSalesAmount}" pattern="#,##0.00"/></span>
            </div>
            <div class="summary-item">
                <span class="summary-label">Total Tax Amount:</span>
                <span class="summary-value">$<fmt:formatNumber value="${reportData.totalTaxAmount}" pattern="#,##0.00"/></span>
            </div>
            <div class="summary-item">
                <span class="summary-label">Total Quantity Sold:</span>
                <span class="summary-value"><fmt:formatNumber value="${reportData.totalQuantitySold}" pattern="#,##0"/></span>
            </div>
        </div>
        
        <c:if test="${not empty reportData.regionBreakdown}">
            <div class="breakdown-section">
                <h3>Sales by Region</h3>
                <table>
                    <thead>
                        <tr>
                            <th>Region Code</th>
                            <th>Total Sales</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="region" items="${reportData.regionBreakdown}">
                            <tr>
                                <td>${region.key}</td>
                                <td>$<fmt:formatNumber value="${region.value}" pattern="#,##0.00"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
        
        <c:if test="${not empty reportData.productSalesCount}">
            <div class="breakdown-section">
                <h3>Product Sales Count</h3>
                <table>
                    <thead>
                        <tr>
                            <th>Product/Item</th>
                            <th>Quantity Sold</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="product" items="${reportData.productSalesCount}">
                            <tr>
                                <td>${product.key}</td>
                                <td><fmt:formatNumber value="${product.value}" pattern="#,##0"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
        
        <div style="margin-top: 30px; text-align: center; color: #666; font-size: 12px;">
            <p>Report generated on: <fmt:formatDate value="<%= new java.util.Date() %>" pattern="MM/dd/yyyy HH:mm:ss"/></p>
        </div>
    </div>
</body>
</html>