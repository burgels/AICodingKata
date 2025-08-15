<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Sales Data View</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .filter-area { background-color: white; padding: 15px; border: 1px solid #ddd; margin-bottom: 20px; }
        .data-area { background-color: white; padding: 15px; border: 1px solid #ddd; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ddd; padding: 6px; text-align: left; font-size: 12px; }
        th { background-color: #f2f2f2; font-weight: bold; }
        .back-link { color: #0066cc; text-decoration: none; margin-bottom: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
        .filter-form { margin-bottom: 15px; }
        .filter-form input, .filter-form select { margin: 5px; padding: 5px; }
        .filter-button { background-color: #0066cc; color: white; border: none; padding: 8px 15px; border-radius: 3px; }
        .filter-button:hover { background-color: #004499; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Sales Data View</h1>
        <a href="${pageContext.request.contextPath}/data/main" class="back-link" style="color: white;">← Back to Dashboard</a>
    </div>
    
    <div class="filter-area">
        <h3>Filter Sales Data</h3>
        <div class="filter-form">
            <form action="${pageContext.request.contextPath}/data/sales/view" method="get">
                <label>Filter Type:</label>
                <select name="filterType">
                    <option value="">All Records</option>
                    <option value="region" ${filterType == 'region' ? 'selected' : ''}>By Region</option>
                    <option value="status" ${filterType == 'status' ? 'selected' : ''}>By Status</option>
                    <option value="customer" ${filterType == 'customer' ? 'selected' : ''}>By Customer</option>
                </select>
                <label>Filter Value:</label>
                <input type="text" name="filterValue" value="${filterValue}" placeholder="Enter filter value">
                <button type="submit" class="filter-button">Apply Filter</button>
            </form>
        </div>
        
        <div class="filter-form">
            <form action="${pageContext.request.contextPath}/data/filter" method="post">
                <label>Advanced Filter:</label>
                <input type="text" name="regionCode" placeholder="Region Code">
                <input type="text" name="statusCode" placeholder="Status Code">
                <input type="text" name="fromDate" placeholder="From Year">
                <input type="text" name="toDate" placeholder="To Year">
                <button type="submit" class="filter-button">Advanced Filter</button>
            </form>
        </div>
    </div>
    
    <div class="data-area">
        <h3>Sales Data Records</h3>
        <c:if test="${filterApplied}">
            <p><strong>Filter Results: ${resultsCount} records found</strong></p>
        </c:if>
        <c:if test="${not empty totalRecords}">
            <p><strong>Total Records: ${totalRecords}</strong></p>
        </c:if>
        
        <c:choose>
            <c:when test="${not empty salesDataList}">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Item Ref</th>
                            <th>Qty</th>
                            <th>Unit Amount</th>
                            <th>Total Value</th>
                            <th>Sales Date</th>
                            <th>Customer ID</th>
                            <th>Status</th>
                            <th>Region</th>
                            <th>Sales Rep</th>
                            <th>Discount %</th>
                            <th>Tax Amount</th>
                            <th>Invoice Ref</th>
                            <th>Payment Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="sale" items="${salesDataList}">
                            <tr>
                                <td>${sale.id}</td>
                                <td>${sale.itemRef}</td>
                                <td>${sale.qtyVal}</td>
                                <td>$<fmt:formatNumber value="${sale.unitAmt}" pattern="#,##0.00"/></td>
                                <td>$<fmt:formatNumber value="${sale.totalVal}" pattern="#,##0.00"/></td>
                                <td><fmt:formatDate value="${sale.salesDate}" pattern="MM/dd/yyyy"/></td>
                                <td>${sale.customerRefId}</td>
                                <td>${sale.statusCode}</td>
                                <td>${sale.regionCode}</td>
                                <td>${sale.salesRepId}</td>
                                <td><fmt:formatNumber value="${sale.discountPct}" pattern="#,##0.00"/>%</td>
                                <td>$<fmt:formatNumber value="${sale.taxAmt}" pattern="#,##0.00"/></td>
                                <td>${sale.invoiceRef}</td>
                                <td>${sale.paymentStatus}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>No sales data found.</p>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>