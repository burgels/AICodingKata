package com.enterprise.sales.service;

import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.repository.SalesDataRepository;
import com.enterprise.sales.helper.ExcelReportHelper;
import com.enterprise.sales.helper.PdfReportHelper;
import com.enterprise.sales.dto.MonthlyReportData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ReportGenerationManager {
    
    @Autowired
    private SalesDataRepository salesRepo;
    
    @Autowired
    private ExcelReportHelper excelHelper;
    
    @Autowired
    private PdfReportHelper pdfHelper;
    
    @Autowired
    private DataProcessorService dataProcessor;
    
    public MonthlyReportData generateMonthlyReport(String monthVal, String yearVal) {
        Date startDate = getStartOfMonth(monthVal, yearVal);
        Date endDate = getEndOfMonth(monthVal, yearVal);
        
        List<SalesDataEntity> salesData = salesRepo.findBySalesDateBetween(startDate, endDate);
        
        MonthlyReportData reportData = new MonthlyReportData();
        reportData.setMonth(monthVal);
        reportData.setYear(yearVal);
        
        BigDecimal totalSales = BigDecimal.ZERO;
        BigDecimal totalTax = BigDecimal.ZERO;
        Integer totalQty = 0;
        
        Map<String, BigDecimal> regionTotals = new HashMap<>();
        Map<String, Integer> productCounts = new HashMap<>();
        
        for (SalesDataEntity sale : salesData) {
            if (sale.getTotalVal() != null) {
                totalSales = totalSales.add(sale.getTotalVal());
            }
            if (sale.getTaxAmt() != null) {
                totalTax = totalTax.add(sale.getTaxAmt());
            }
            if (sale.getQtyVal() != null) {
                totalQty += sale.getQtyVal();
            }
            
            String region = sale.getRegionCode();
            if (region != null) {
                BigDecimal regionTotal = regionTotals.getOrDefault(region, BigDecimal.ZERO);
                if (sale.getTotalVal() != null) {
                    regionTotal = regionTotal.add(sale.getTotalVal());
                }
                regionTotals.put(region, regionTotal);
            }
            
            String product = sale.getItemRef();
            if (product != null) {
                Integer count = productCounts.getOrDefault(product, 0);
                if (sale.getQtyVal() != null) {
                    count += sale.getQtyVal();
                }
                productCounts.put(product, count);
            }
        }
        
        reportData.setTotalSalesAmount(totalSales);
        reportData.setTotalTaxAmount(totalTax);
        reportData.setTotalQuantitySold(totalQty);
        reportData.setRegionBreakdown(regionTotals);
        reportData.setProductSalesCount(productCounts);
        
        return reportData;
    }
    
    public byte[] generateExcelReport(MonthlyReportData reportData) {
        return excelHelper.createExcelReportFile(reportData);
    }
    
    public byte[] generatePdfReport(MonthlyReportData reportData) {
        return pdfHelper.createPdfReportFile(reportData);
    }
    
    public List<SalesDataEntity> getSalesDataForDisplay(String filterType, String filterValue) {
        if ("region".equals(filterType)) {
            return salesRepo.findByRegionCode(filterValue);
        } else if ("status".equals(filterType)) {
            return salesRepo.findByStatusCode(filterValue);
        } else if ("customer".equals(filterType)) {
            return salesRepo.findByCustomerRefId(filterValue);
        } else {
            return salesRepo.findAll();
        }
    }
    
    private Date getStartOfMonth(String month, String year) {
        Calendar cal = Calendar.getInstance();
        cal.set(Integer.parseInt(year), Integer.parseInt(month) - 1, 1, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }
    
    private Date getEndOfMonth(String month, String year) {
        Calendar cal = Calendar.getInstance();
        cal.set(Integer.parseInt(year), Integer.parseInt(month) - 1, 1);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }
    
    @Deprecated
    public void oldReportMethod() {
    }
    
    @Deprecated
    public String generateLegacyReport(String type) {
        return "";
    }
}