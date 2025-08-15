package com.enterprise.sales.helper;

import com.enterprise.sales.dto.MonthlyReportData;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class PdfReportHelper {
    
    public byte[] createPdfReportFile(MonthlyReportData reportData) {
        StringBuilder content = new StringBuilder();
        content.append("MONTHLY SALES REPORT\n\n");
        content.append("Period: ").append(reportData.getMonth()).append("/").append(reportData.getYear()).append("\n\n");
        
        content.append("SUMMARY:\n");
        content.append("Total Sales Amount: $").append(reportData.getTotalSalesAmount()).append("\n");
        content.append("Total Tax Amount: $").append(reportData.getTotalTaxAmount()).append("\n");
        content.append("Total Quantity Sold: ").append(reportData.getTotalQuantitySold()).append("\n\n");
        
        if (reportData.getRegionBreakdown() != null && !reportData.getRegionBreakdown().isEmpty()) {
            content.append("REGION BREAKDOWN:\n");
            for (Map.Entry<String, BigDecimal> entry : reportData.getRegionBreakdown().entrySet()) {
                content.append(entry.getKey()).append(": $").append(entry.getValue()).append("\n");
            }
        }
        
        return content.toString().getBytes();
    }
    
    @Deprecated
    public void oldPdfGeneration() {
    }
}