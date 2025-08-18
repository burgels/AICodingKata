package com.enterprise.sales.config;

import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.repository.SalesDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Calendar;

// @Component  // Temporarily disabled due to transaction issues
public class SampleDataInitializer implements ApplicationListener<ContextRefreshedEvent> {
    
    @Autowired
    private SalesDataRepository salesDataRepository;
    
    private boolean alreadySetup = false;
    
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (alreadySetup) {
            return;
        }
        
        setupSampleData();
        alreadySetup = true;
    }
    
    @Transactional
    private void setupSampleData() {
        // Create sample sales data for different months
        Calendar cal = Calendar.getInstance();
        
        // August 2025 data (current month for demo)
        cal.set(2025, Calendar.AUGUST, 15);
        createSalesRecord("CUST001", "PROD001", new BigDecimal("10.99"), 5, "NORTH", "PAID", cal.getTime());
        createSalesRecord("CUST002", "PROD002", new BigDecimal("15.50"), 3, "SOUTH", "PENDING", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 10);
        createSalesRecord("CUST001", "PROD002", new BigDecimal("15.50"), 2, "NORTH", "PAID", cal.getTime());
        
        // July 2024 data
        cal.set(2024, Calendar.JULY, 10);
        createSalesRecord("CUST002", "PROD001", new BigDecimal("10.99"), 10, "WEST", "PAID", cal.getTime());
        
        cal.set(2024, Calendar.JULY, 25);
        createSalesRecord("CUST001", "PROD001", new BigDecimal("10.99"), 7, "EAST", "CANCELLED", cal.getTime());
        
        // June 2024 data
        cal.set(2024, Calendar.JUNE, 5);
        createSalesRecord("CUST003", "PROD003", new BigDecimal("25.99"), 4, "NORTH", "PAID", cal.getTime());
        
        cal.set(2024, Calendar.JUNE, 18);
        createSalesRecord("CUST004", "PROD004", new BigDecimal("99.99"), 1, "SOUTH", "PAID", cal.getTime());
        
        cal.set(2024, Calendar.JUNE, 22);
        createSalesRecord("CUST005", "PROD001", new BigDecimal("10.99"), 15, "WEST", "PENDING", cal.getTime());
        
        // May 2024 data
        cal.set(2024, Calendar.MAY, 3);
        createSalesRecord("CUST006", "PROD005", new BigDecimal("45.50"), 8, "EAST", "PAID", cal.getTime());
        
        cal.set(2024, Calendar.MAY, 16);
        createSalesRecord("CUST007", "PROD002", new BigDecimal("15.50"), 12, "NORTH", "PAID", cal.getTime());
        
        cal.set(2024, Calendar.MAY, 28);
        createSalesRecord("CUST008", "PROD006", new BigDecimal("199.99"), 2, "SOUTH", "CANCELLED", cal.getTime());
        
        // More recent data for demo
        cal.set(2025, Calendar.AUGUST, 1);
        createSalesRecord("CUST009", "PROD007", new BigDecimal("35.75"), 6, "CENTRAL", "PAID", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 8);
        createSalesRecord("CUST010", "PROD008", new BigDecimal("12.25"), 20, "NORTH", "PENDING", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 12);
        createSalesRecord("CUST011", "PROD009", new BigDecimal("67.89"), 3, "SOUTH", "PAID", cal.getTime());
        
        // July 2025 data (within last 30 days)
        cal.set(2025, Calendar.JULY, 25);
        createSalesRecord("CUST012", "PROD010", new BigDecimal("89.99"), 4, "WEST", "PAID", cal.getTime());
        
        cal.set(2025, Calendar.JULY, 30);
        createSalesRecord("CUST013", "PROD011", new BigDecimal("24.50"), 8, "EAST", "PENDING", cal.getTime());
    }
    
    private void createSalesRecord(String customerId, String productId, 
                                 BigDecimal unitAmt, int qty, String region, String status, Date saleDate) {
        SalesDataEntity sale = new SalesDataEntity();
        sale.setCustomerRefId(customerId);
        sale.setItemRef(productId);
        sale.setUnitAmt(unitAmt);
        sale.setQtyVal(qty);
        sale.setRegionCode(region);
        sale.setStatusCode(status);
        sale.setSalesDate(saleDate);
        sale.setCreatedTimestamp(new Date());
        sale.setModifiedTimestamp(new Date());
        sale.setDiscountPct(new BigDecimal("0.05")); // 5% discount
        sale.setTaxAmt(new BigDecimal("0.08")); // 8% tax
        
        // Calculate total
        BigDecimal subtotal = unitAmt.multiply(new BigDecimal(qty));
        BigDecimal discount = subtotal.multiply(sale.getDiscountPct());
        BigDecimal afterDiscount = subtotal.subtract(discount);
        BigDecimal tax = afterDiscount.multiply(sale.getTaxAmt());
        BigDecimal total = afterDiscount.add(tax);
        sale.setTotalVal(total);
        
        salesDataRepository.save(sale);
    }
}