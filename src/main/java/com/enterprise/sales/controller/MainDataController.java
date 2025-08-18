package com.enterprise.sales.controller;

import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.service.DataProcessorService;
import com.enterprise.sales.service.ReportGenerationManager;
import com.enterprise.sales.dto.MonthlyReportData;
import com.enterprise.sales.util.DateUtilHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/data")
public class MainDataController {
    
    @Autowired
    private DataProcessorService dataProcessor;
    
    @Autowired
    private ReportGenerationManager reportManager;
    
    @Autowired
    private DateUtilHelper dateHelper;
    
    @RequestMapping(value = "/main", method = RequestMethod.GET)
    public String showMainPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentTime", new Date());
        model.addAttribute("pageTitle", "Sales Data Management System");
        return "main-dashboard";
    }
    
    @RequestMapping(value = "/sales/view", method = RequestMethod.GET)
    public String viewSalesData(Model model, 
                                @RequestParam(required = false) String filterType,
                                @RequestParam(required = false) String filterValue,
                                HttpServletRequest request) {
        
        List<SalesDataEntity> salesData;
        
        try {
            // Get data from last 30 days for demo
            Date endDate = new Date();
            Date startDate = new Date(endDate.getTime() - (30L * 24 * 60 * 60 * 1000));
            
            if (filterType != null && filterValue != null) {
                salesData = dataProcessor.getFilteredSalesData(filterValue, null, startDate, endDate);
            } else {
                salesData = dataProcessor.getFilteredSalesData(null, null, startDate, endDate);
            }
        } catch (Exception e) {
            salesData = new java.util.ArrayList<>();
        }
        
        model.addAttribute("salesDataList", salesData);
        model.addAttribute("filterType", filterType);
        model.addAttribute("filterValue", filterValue);
        model.addAttribute("totalRecords", salesData.size());
        
        return "sales-data-view";
    }
    
    @RequestMapping(value = "/reports/monthly", method = RequestMethod.GET)
    public String monthlyReportForm(Model model) {
        model.addAttribute("reportTitle", "Monthly Sales Report Generator");
        return "monthly-report-form";
    }
    
    @RequestMapping(value = "/reports/generate", method = RequestMethod.POST)
    public String generateMonthlyReport(@RequestParam String monthVal,
                                        @RequestParam String yearVal,
                                        @RequestParam String reportFormat,
                                        Model model,
                                        HttpServletResponse response) {
        
        try {
            List<SalesDataEntity> monthlyData = dataProcessor.processMonthlyData(monthVal, yearVal);
            
            // Calculate basic report data
            BigDecimal totalSales = BigDecimal.ZERO;
            int totalTransactions = monthlyData.size();
            
            for (SalesDataEntity sale : monthlyData) {
                if (sale.getTotalVal() != null) {
                    totalSales = totalSales.add(sale.getTotalVal());
                }
            }
            
            model.addAttribute("monthlyData", monthlyData);
            model.addAttribute("totalSales", totalSales);
            model.addAttribute("totalTransactions", totalTransactions);
            model.addAttribute("monthVal", monthVal);
            model.addAttribute("year", yearVal);
            model.addAttribute("reportFormat", reportFormat);
            
            if ("excel".equals(reportFormat)) {
                response.setContentType("application/vnd.ms-excel");
                response.setHeader("Content-Disposition", "attachment; filename=monthly-report-" + monthVal + "-" + yearVal + ".xls");
                return "excel-report-view";
            } else if ("pdf".equals(reportFormat)) {
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "attachment; filename=monthly-report-" + monthVal + "-" + yearVal + ".pdf");
                return "pdf-report-view";
            } else {
                return "monthly-report-result";
            }
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error generating report: " + e.getMessage());
            return "error-page";
        }
    }
    
    @RequestMapping(value = "/process/monthly", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<String> processMonthlyData(@RequestParam String month,
                                                      @RequestParam String year) {
        try {
            List<SalesDataEntity> processedData = dataProcessor.processMonthlyData(month, year);
            return ResponseEntity.ok("Successfully processed " + processedData.size() + " records for " + month + "/" + year);
        } catch (Exception e) {
            return ResponseEntity.ok("Error processing data: " + e.getMessage());
        }
    }
    
    @RequestMapping(value = "/filter", method = RequestMethod.POST)
    public String filterSalesData(@RequestParam String regionCode,
                                  @RequestParam String statusCode,
                                  @RequestParam String fromDate,
                                  @RequestParam String toDate,
                                  Model model) {
        
        try {
            // Simple date handling - use current dates for demo
            Date endDate = new Date();
            Date startDate = new Date(endDate.getTime() - (30L * 24 * 60 * 60 * 1000));
            
            List<SalesDataEntity> filteredData = dataProcessor.getFilteredSalesData(regionCode, statusCode, startDate, endDate);
            
            model.addAttribute("salesDataList", filteredData);
            model.addAttribute("regionCode", regionCode);
            model.addAttribute("statusCode", statusCode);
            model.addAttribute("fromDate", fromDate);
            model.addAttribute("toDate", toDate);
            model.addAttribute("totalRecords", filteredData.size());
            
            return "sales-data-view";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error filtering data: " + e.getMessage());
            return "error-page";
        }
    }
    
    @Deprecated
    @RequestMapping(value = "/legacy/old-report", method = RequestMethod.GET)
    public String oldReportMethod(Model model) {
        return "legacy-report";
    }
    
    @Deprecated
    @RequestMapping(value = "/unused/endpoint", method = RequestMethod.POST)
    public String unusedEndpoint() {
        return "unused";
    }
}