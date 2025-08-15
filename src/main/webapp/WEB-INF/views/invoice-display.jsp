<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Invoice Display</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .invoice-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        .invoice-header { border-bottom: 2px solid #003366; padding-bottom: 15px; margin-bottom: 20px; }
        .invoice-info { display: flex; justify-content: space-between; margin-bottom: 20px; }
        .invoice-details { background-color: #f9f9f9; padding: 15px; margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .total-section { text-align: right; font-size: 18px; font-weight: bold; color: #003366; }
        .back-link { color: #0066cc; text-decoration: none; margin-bottom: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
        .success-message { color: green; background-color: #e6ffe6; padding: 10px; border: 1px solid #ccffcc; border-radius: 3px; margin-bottom: 15px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Invoice Details</h1>
        <a href="${pageContext.request.contextPath}/invoice/create" class="back-link" style="color: white;">← Create New Invoice</a>
    </div>
    
    <div class="invoice-area">
        <c:if test="${generationSuccess}">
            <div class="success-message">
                Invoice generated successfully!
            </div>
        </c:if>
        
        <div class="invoice-header">
            <h2>INVOICE</h2>
        </div>
        
        <div class="invoice-info">
            <div>
                <strong>Invoice Number:</strong> ${invoiceNumber}<br>
                <strong>Customer Code:</strong> ${customerCode}<br>
                <strong>Generated Date:</strong> <fmt:formatDate value="<%= new java.util.Date() %>" pattern="MM/dd/yyyy"/>
            </div>
            <div>
                <strong>Enterprise Sales System</strong><br>
                Legacy Invoice Module<br>
                Version 1.0
            </div>
        </div>
        
        <c:choose>
            <c:when test="${not empty invoiceItems}">
                <div class="invoice-details">
                    <h3>Invoice Items</h3>
                    <table>
                        <thead>
                            <tr>
                                <th>Item ID</th>
                                <th>Product</th>
                                <th>Description</th>
                                <th>Quantity</th>
                                <th>Unit Price</th>
                                <th>Line Total</th>
                                <th>Discount</th>
                                <th>Tax</th>
                                <th>Final Total</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${invoiceItems}">
                                <tr>
                                    <td>${item.itemId}</td>
                                    <td>${item.productIdentifier}</td>
                                    <td>${item.descriptionText}</td>
                                    <td>${item.itemQuantity}</td>
                                    <td>$<fmt:formatNumber value="${item.pricePerUnit}" pattern="#,##0.00"/></td>
                                    <td>$<fmt:formatNumber value="${item.lineTotalAmount}" pattern="#,##0.00"/></td>
                                    <td>$<fmt:formatNumber value="${item.discountApplied}" pattern="#,##0.00"/></td>
                                    <td>$<fmt:formatNumber value="${item.taxAmountCalc}" pattern="#,##0.00"/></td>
                                    <td>$<fmt:formatNumber value="${item.finalLineTotal}" pattern="#,##0.00"/></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <div class="total-section">
                    <p>TOTAL INVOICE AMOUNT: $<fmt:formatNumber value="${invoiceTotal}" pattern="#,##0.00"/></p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="invoice-details">
                    <p>No invoice items found for this invoice.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>