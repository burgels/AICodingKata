<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Monthly Sales Report Results</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #2c3e50; color: white; padding: 15px; border-radius: 5px; }
        .summary-box { background-color: white; padding: 20px; margin: 15px 0; border-radius: 5px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .data-table { width: 100%; border-collapse: collapse; margin-top: 20px; background-color: white; }
        .data-table th { background-color: #34495e; color: white; padding: 12px; border: 1px solid #ddd; }
        .data-table td { padding: 10px; border: 1px solid #ddd; text-align: center; }
        .data-table tr:nth-child(even) { background-color: #f8f9fa; }
        .total-row { font-weight: bold; background-color: #e8f4f8 !important; }
        .nav-links { margin: 20px 0; }
        .nav-links a { text-decoration: none; background-color: #3498db; color: white; padding: 10px 15px; margin-right: 10px; border-radius: 3px; }
        .nav-links a:hover { background-color: #2980b9; }
        .error { color: red; padding: 10px; background-color: #ffe6e6; border-radius: 5px; margin: 10px 0; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Monthly Sales Report - ${monthVal}/${year}</h1>
        <p>Generated on: <fmt:formatDate value="${now}" pattern="yyyy-MM-dd HH:mm:ss"/></p>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="error">
            <strong>Error:</strong> ${errorMessage}
        </div>
    </c:if>

    <div class="summary-box">
        <h2>Report Summary</h2>
        <div style="display: flex; justify-content: space-between;">
            <div>
                <strong>Total Sales Amount:</strong> 
                <fmt:formatNumber value="${totalSales}" type="currency" currencySymbol="$"/>
            </div>
            <div>
                <strong>Total Transactions:</strong> ${totalTransactions}
            </div>
            <div>
                <strong>Report Format:</strong> ${reportFormat}
            </div>
        </div>
    </div>

    <c:if test="${not empty monthlyData}">
        <table class="data-table">
            <thead>
                <tr>
                    <th>Transaction ID</th>
                    <th>Sales Date</th>
                    <th>Customer Ref</th>
                    <th>Item Ref</th>
                    <th>Quantity</th>
                    <th>Unit Amount</th>
                    <th>Total Amount</th>
                    <th>Region</th>
                    <th>Status</th>
                    <th>Discount %</th>
                    <th>Tax Amount</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="sale" items="${monthlyData}" varStatus="status">
                    <tr>
                        <td>${sale.id}</td>
                        <td><fmt:formatDate value="${sale.salesDate}" pattern="yyyy-MM-dd"/></td>
                        <td>${sale.customerRefId}</td>
                        <td>${sale.itemRef}</td>
                        <td>${sale.qtyVal}</td>
                        <td><fmt:formatNumber value="${sale.unitAmt}" type="currency" currencySymbol="$"/></td>
                        <td><fmt:formatNumber value="${sale.totalVal}" type="currency" currencySymbol="$"/></td>
                        <td>${sale.regionCode}</td>
                        <td>${sale.statusCode}</td>
                        <td><fmt:formatNumber value="${sale.discountPct}" type="percent"/></td>
                        <td><fmt:formatNumber value="${sale.taxAmt}" type="currency" currencySymbol="$"/></td>
                    </tr>
                </c:forEach>
                <tr class="total-row">
                    <td colspan="6"><strong>TOTAL</strong></td>
                    <td><strong><fmt:formatNumber value="${totalSales}" type="currency" currencySymbol="$"/></strong></td>
                    <td colspan="4"><strong>${totalTransactions} transactions</strong></td>
                </tr>
            </tbody>
        </table>
    </c:if>

    <c:if test="${empty monthlyData}">
        <div class="summary-box">
            <h3>No Data Found</h3>
            <p>No sales data found for the specified month (${monthVal}/${year}).</p>
            <p>This could be because:</p>
            <ul>
                <li>No sales were recorded for this period</li>
                <li>The selected month/year combination is invalid</li>
                <li>Database connectivity issues</li>
            </ul>
        </div>
    </c:if>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/data/reports/monthly">Generate Another Report</a>
        <a href="${pageContext.request.contextPath}/data/sales/view">View All Sales Data</a>
        <a href="${pageContext.request.contextPath}/data/main">Back to Dashboard</a>
    </div>

    <div style="margin-top: 30px; padding: 10px; background-color: #ecf0f1; border-radius: 5px; font-size: 12px; color: #7f8c8d;">
        <strong>Legacy Sales System v1.0.0-LEGACY</strong><br>
        Report generated using deprecated reporting framework. Some features may not work as expected.
        <br>Performance may be degraded due to legacy database queries and inefficient data processing.
    </div>
</body>
</html>