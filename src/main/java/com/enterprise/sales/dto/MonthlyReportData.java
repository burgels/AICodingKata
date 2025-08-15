package com.enterprise.sales.dto;

import java.math.BigDecimal;
import java.util.Map;

public class MonthlyReportData {
    
    private String month;
    private String year;
    private BigDecimal totalSalesAmount;
    private BigDecimal totalTaxAmount;
    private Integer totalQuantitySold;
    private Map<String, BigDecimal> regionBreakdown;
    private Map<String, Integer> productSalesCount;
    
    public MonthlyReportData() {}
    
    public String getMonth() {
        return month;
    }
    
    public void setMonth(String month) {
        this.month = month;
    }
    
    public String getYear() {
        return year;
    }
    
    public void setYear(String year) {
        this.year = year;
    }
    
    public BigDecimal getTotalSalesAmount() {
        return totalSalesAmount;
    }
    
    public void setTotalSalesAmount(BigDecimal totalSalesAmount) {
        this.totalSalesAmount = totalSalesAmount;
    }
    
    public BigDecimal getTotalTaxAmount() {
        return totalTaxAmount;
    }
    
    public void setTotalTaxAmount(BigDecimal totalTaxAmount) {
        this.totalTaxAmount = totalTaxAmount;
    }
    
    public Integer getTotalQuantitySold() {
        return totalQuantitySold;
    }
    
    public void setTotalQuantitySold(Integer totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }
    
    public Map<String, BigDecimal> getRegionBreakdown() {
        return regionBreakdown;
    }
    
    public void setRegionBreakdown(Map<String, BigDecimal> regionBreakdown) {
        this.regionBreakdown = regionBreakdown;
    }
    
    public Map<String, Integer> getProductSalesCount() {
        return productSalesCount;
    }
    
    public void setProductSalesCount(Map<String, Integer> productSalesCount) {
        this.productSalesCount = productSalesCount;
    }
}