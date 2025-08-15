<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Pending Invoice Items</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .content-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .back-link { color: #0066cc; text-decoration: none; margin-bottom: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
        .action-button { background-color: #0066cc; color: white; border: none; padding: 5px 10px; border-radius: 3px; margin: 2px; }
        .action-button:hover { background-color: #004499; }
    </style>
</head>
<body>
    <div class="header">
        <h1>${pageTitle}</h1>
        <a href="${pageContext.request.contextPath}/data/main" class="back-link" style="color: white;">← Back to Dashboard</a>
    </div>
    
    <div class="content-area">
        <h3>Pending Invoice Items (${pendingCount})</h3>
        
        <div style="margin-bottom: 15px;">
            <button onclick="recalculateAll()" class="action-button">Recalculate All Invoices</button>
        </div>
        
        <c:choose>
            <c:when test="${not empty pendingItems}">
                <table>
                    <thead>
                        <tr>
                            <th>Item ID</th>
                            <th>Invoice Number</th>
                            <th>Product</th>
                            <th>Quantity</th>
                            <th>Unit Price</th>
                            <th>Line Total</th>
                            <th>Discount</th>
                            <th>Tax</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="item" items="${pendingItems}">
                            <tr>
                                <td>${item.itemId}</td>
                                <td>${item.invoiceNumberRef}</td>
                                <td>${item.productIdentifier}</td>
                                <td>${item.itemQuantity}</td>
                                <td>$<fmt:formatNumber value="${item.pricePerUnit}" pattern="#,##0.00"/></td>
                                <td>$<fmt:formatNumber value="${item.lineTotalAmount}" pattern="#,##0.00"/></td>
                                <td>$<fmt:formatNumber value="${item.discountApplied}" pattern="#,##0.00"/></td>
                                <td>$<fmt:formatNumber value="${item.taxAmountCalc}" pattern="#,##0.00"/></td>
                                <td>PENDING CALCULATION</td>
                                <td>
                                    <button onclick="updateItem(${item.itemId})" class="action-button">Update</button>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>No pending invoice items found.</p>
            </c:otherwise>
        </c:choose>
    </div>

    <script>
        function recalculateAll() {
            if (confirm('Are you sure you want to recalculate all invoices?')) {
                fetch('${pageContext.request.contextPath}/invoice/recalculate-all', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    }
                })
                .then(response => response.text())
                .then(data => {
                    alert(data);
                    location.reload();
                })
                .catch(error => {
                    alert('Error: ' + error);
                });
            }
        }
        
        function updateItem(itemId) {
            var newQuantity = prompt('Enter new quantity:');
            if (newQuantity && !isNaN(newQuantity) && newQuantity > 0) {
                fetch('${pageContext.request.contextPath}/invoice/update-item', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    },
                    body: 'itemId=' + itemId + '&newQuantity=' + newQuantity
                })
                .then(response => response.text())
                .then(data => {
                    alert(data);
                    location.reload();
                })
                .catch(error => {
                    alert('Error: ' + error);
                });
            }
        }
    </script>
</body>
</html>