<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Invoice Generation</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #003366; color: white; padding: 15px; margin-bottom: 20px; }
        .form-area { background-color: white; padding: 20px; border: 1px solid #ddd; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; }
        .form-group input, .form-group select, .form-group textarea { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 3px; box-sizing: border-box; }
        .form-group textarea { height: 60px; resize: vertical; }
        .submit-button { background-color: #0066cc; color: white; border: none; padding: 10px 20px; border-radius: 3px; margin-top: 10px; }
        .submit-button:hover { background-color: #004499; }
        .back-link { color: #0066cc; text-decoration: none; margin-bottom: 20px; display: inline-block; }
        .back-link:hover { text-decoration: underline; }
        .error-message { color: red; background-color: #ffe6e6; padding: 10px; border: 1px solid #ffcccc; border-radius: 3px; margin-bottom: 15px; }
        .checkbox-group { display: flex; align-items: center; }
        .checkbox-group input[type="checkbox"] { width: auto; margin-right: 8px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>${pageTitle}</h1>
        <a href="${pageContext.request.contextPath}/data/main" class="back-link" style="color: white;">← Back to Dashboard</a>
    </div>
    
    <div class="form-area">
        <h3>Generate New Invoice</h3>
        
        <c:if test="${not empty errorMessage}">
            <div class="error-message">
                ${errorMessage}
            </div>
        </c:if>
        
        <form action="${pageContext.request.contextPath}/invoice/generate" method="post">
            <div class="form-group">
                <label for="customerCode">Customer Code:</label>
                <input type="text" name="customerCode" id="customerCode" value="${request.customerCode}" required 
                       placeholder="Enter customer reference code">
            </div>
            
            <div class="form-group">
                <label for="requestType">Request Type:</label>
                <select name="requestType" id="requestType">
                    <option value="standard" ${request.requestType == 'standard' ? 'selected' : ''}>Standard Invoice</option>
                    <option value="rush" ${request.requestType == 'rush' ? 'selected' : ''}>Rush Order</option>
                    <option value="bulk" ${request.requestType == 'bulk' ? 'selected' : ''}>Bulk Order</option>
                    <option value="recurring" ${request.requestType == 'recurring' ? 'selected' : ''}>Recurring Order</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="paymentTerms">Payment Terms:</label>
                <select name="paymentTerms" id="paymentTerms">
                    <option value="net30" ${request.paymentTerms == 'net30' ? 'selected' : ''}>Net 30</option>
                    <option value="net15" ${request.paymentTerms == 'net15' ? 'selected' : ''}>Net 15</option>
                    <option value="cod" ${request.paymentTerms == 'cod' ? 'selected' : ''}>COD</option>
                    <option value="prepaid" ${request.paymentTerms == 'prepaid' ? 'selected' : ''}>Prepaid</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="deliveryAddress">Delivery Address:</label>
                <textarea name="deliveryAddress" id="deliveryAddress" placeholder="Enter delivery address">${request.deliveryAddress}</textarea>
            </div>
            
            <div class="form-group">
                <label for="specialInstructions">Special Instructions:</label>
                <textarea name="specialInstructions" id="specialInstructions" placeholder="Enter any special instructions">${request.specialInstructions}</textarea>
            </div>
            
            <div class="form-group">
                <div class="checkbox-group">
                    <input type="checkbox" name="urgentFlag" id="urgentFlag" value="true" ${request.urgentFlag ? 'checked' : ''}>
                    <label for="urgentFlag">Mark as Urgent</label>
                </div>
            </div>
            
            <button type="submit" class="submit-button">Generate Invoice</button>
        </form>
    </div>
</body>
</html>