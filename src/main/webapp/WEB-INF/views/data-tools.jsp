<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Data Management Tools</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        .header { background-color: #2c3e50; color: white; padding: 15px; border-radius: 5px; }
        .tool-box { background-color: white; padding: 20px; margin: 15px 0; border-radius: 5px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .load-button { 
            background-color: #27ae60; 
            color: white; 
            padding: 15px 30px; 
            border: none; 
            border-radius: 5px; 
            font-size: 16px; 
            cursor: pointer; 
            text-decoration: none;
            display: inline-block;
        }
        .load-button:hover { background-color: #2ecc71; }
        .nav-links { margin: 20px 0; }
        .nav-links a { text-decoration: none; background-color: #3498db; color: white; padding: 10px 15px; margin-right: 10px; border-radius: 3px; }
        .nav-links a:hover { background-color: #2980b9; }
        .warning { background-color: #f39c12; color: white; padding: 10px; border-radius: 5px; margin: 10px 0; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Legacy Sales System - Data Management</h1>
        <p>Administrative tools for managing sample data</p>
    </div>

    <div class="warning">
        ⚠️ <strong>Warning:</strong> This is a legacy system with poor data management practices. Use with caution.
    </div>

    <div class="tool-box">
        <h2>Sample Data Loader</h2>
        <p>Load sample sales and customer data into the database for testing and training purposes.</p>
        <p><strong>What this will do:</strong></p>
        <ul>
            <li>Insert 11 sample sales records with dates from July-August 2025</li>
            <li>Add 3 customer records with realistic business data</li>
            <li>Only loads data if database is currently empty</li>
            <li>Safe to run multiple times (won't create duplicates)</li>
        </ul>
        <a href="/sales/admin/load-sample-data" class="load-button">Load Sample Data</a>
    </div>

    <div class="tool-box">
        <h2>Data Overview</h2>
        <p>After loading sample data, you'll be able to:</p>
        <ul>
            <li><strong>View Sales Data:</strong> See current month transactions with realistic amounts</li>
            <li><strong>Generate Monthly Reports:</strong> Create reports for August 2025 with actual data</li>
            <li><strong>Test Invoice Generation:</strong> Generate invoices for existing customers</li>
            <li><strong>Filter by Region:</strong> Test filtering by NORTH, SOUTH, EAST, WEST, CENTRAL</li>
        </ul>
    </div>

    <div class="nav-links">
        <a href="/sales/data/main">Back to Dashboard</a>
        <a href="/sales/data/sales/view">View Sales Data</a>
        <a href="/sales/data/reports/monthly">Monthly Reports</a>
        <a href="/sales/invoice/create">Generate Invoice</a>
    </div>

    <div style="margin-top: 30px; padding: 10px; background-color: #ecf0f1; border-radius: 5px; font-size: 12px; color: #7f8c8d;">
        <strong>Legacy Sales System v1.0.0-LEGACY</strong><br>
        Data management module with intentionally poor practices for training purposes.
        <br>This system lacks proper data validation, backup procedures, and audit trails.
    </div>
</body>
</html>