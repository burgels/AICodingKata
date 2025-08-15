package com.enterprise.sales.helper;

import com.enterprise.sales.dto.MonthlyReportData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

@Component
public class ExcelReportHelper {
    
    public byte[] createExcelReportFile(MonthlyReportData reportData) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Monthly Sales Report");
            
            int rowNum = 0;
            
            Row headerRow = sheet.createRow(rowNum++);
            headerRow.createCell(0).setCellValue("Monthly Sales Report");
            
            Row periodRow = sheet.createRow(rowNum++);
            periodRow.createCell(0).setCellValue("Period: " + reportData.getMonth() + "/" + reportData.getYear());
            
            rowNum++;
            
            Row summaryHeaderRow = sheet.createRow(rowNum++);
            summaryHeaderRow.createCell(0).setCellValue("Summary");
            
            Row totalSalesRow = sheet.createRow(rowNum++);
            totalSalesRow.createCell(0).setCellValue("Total Sales Amount:");
            totalSalesRow.createCell(1).setCellValue(reportData.getTotalSalesAmount() != null ? 
                reportData.getTotalSalesAmount().doubleValue() : 0.0);
            
            Row totalTaxRow = sheet.createRow(rowNum++);
            totalTaxRow.createCell(0).setCellValue("Total Tax Amount:");
            totalTaxRow.createCell(1).setCellValue(reportData.getTotalTaxAmount() != null ? 
                reportData.getTotalTaxAmount().doubleValue() : 0.0);
            
            Row totalQtyRow = sheet.createRow(rowNum++);
            totalQtyRow.createCell(0).setCellValue("Total Quantity Sold:");
            totalQtyRow.createCell(1).setCellValue(reportData.getTotalQuantitySold() != null ? 
                reportData.getTotalQuantitySold() : 0);
            
            if (reportData.getRegionBreakdown() != null && !reportData.getRegionBreakdown().isEmpty()) {
                rowNum++;
                Row regionHeaderRow = sheet.createRow(rowNum++);
                regionHeaderRow.createCell(0).setCellValue("Region Breakdown");
                
                for (Map.Entry<String, BigDecimal> entry : reportData.getRegionBreakdown().entrySet()) {
                    Row regionRow = sheet.createRow(rowNum++);
                    regionRow.createCell(0).setCellValue(entry.getKey());
                    regionRow.createCell(1).setCellValue(entry.getValue().doubleValue());
                }
            }
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
            
        } catch (IOException e) {
            throw new RuntimeException("Error creating Excel report", e);
        }
    }
    
    @Deprecated
    public byte[] legacyExcelMethod() {
        return new byte[0];
    }
}