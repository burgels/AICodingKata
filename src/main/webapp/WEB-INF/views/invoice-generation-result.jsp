<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Invoice Generation Result</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #27ae60; color: white; padding: 15px; border-radius: 5px; }
        .result-box { background-color: white; padding: 20px; margin: 15px 0; border-radius: 5px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .success { border-left: 5px solid #27ae60; }
        .error { border-left: 5px solid #e74c3c; background-color: #ffe6e6; }
        .invoice-details { background-color: #ecf0f1; padding: 15px; margin: 10px 0; border-radius: 3px; }
        .nav-links { margin: 20px 0; }
        .nav-links a { text-decoration: none; background-color: #3498db; color: white; padding: 10px 15px; margin-right: 10px; border-radius: 3px; }
        .nav-links a:hover { background-color: #2980b9; }
        .invoice-number { font-size: 24px; font-weight: bold; color: #2c3e50; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Invoice Generation System</h1>
        <p>Legacy Invoice Processing Module v1.0</p>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="result-box success">
            <h2>✓ Invoice Generated Successfully</h2>
            <p>${successMessage}</p>
            <div class="invoice-number">Invoice Number: ${invoiceNumber}</div>
        </div>
        
        <div class="invoice-details">
            <h3>Invoice Details</h3>
            <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 20px;">
                <div>
                    <strong>Customer Code:</strong> ${request.customerCode}<br>
                    <strong>Request Type:</strong> ${request.requestType}<br>
                    <strong>Payment Terms:</strong> ${request.paymentTerms}
                </div>
                <div>
                    <strong>Urgent:</strong> ${request.urgentFlag ? 'Yes' : 'No'}<br>
                    <strong>Delivery Address:</strong> ${request.deliveryAddress}<br>
                    <strong>Status:</strong> GENERATED
                </div>
            </div>
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="result-box error">
            <h2>✗ Invoice Generation Failed</h2>
            <p><strong>Error:</strong> ${errorMessage}</p>
            <p>Please check the input data and try again. Common issues include:</p>
            <ul>
                <li>Invalid customer reference ID</li>
                <li>Missing required invoice data</li>
                <li>Database connectivity problems</li>
                <li>Legacy system compatibility issues</li>
            </ul>
        </div>
    </c:if>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/invoice/create">Generate Another Invoice</a>
        <a href="${pageContext.request.contextPath}/invoice/pending">View Pending Items</a>
        <a href="${pageContext.request.contextPath}/data/sales/view">View Sales Data</a>
        <a href="${pageContext.request.contextPath}/data/main">Back to Dashboard</a>
    </div>

    <div style="margin-top: 30px; padding: 10px; background-color: #ecf0f1; border-radius: 5px; font-size: 12px; color: #7f8c8d;">
        <strong>Legacy Invoice System Notice:</strong><br>
        This invoice was generated using the legacy invoice processing framework. Some features may be deprecated.
        <br>Invoice formatting and calculation methods are based on outdated business rules and may require manual verification.
        <br>For production use, please migrate to the new invoice generation system.
    </div>
</body>
</html>