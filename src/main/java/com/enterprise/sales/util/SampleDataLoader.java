package com.enterprise.sales.util;

import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.model.CustomerInfoEntity;
import com.enterprise.sales.model.InvoiceItemData;
import com.enterprise.sales.repository.SalesDataRepository;
import com.enterprise.sales.repository.CustomerInfoRepository;
import com.enterprise.sales.repository.InvoiceItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Calendar;

@Component
public class SampleDataLoader {
    
    @Autowired
    private SalesDataRepository salesDataRepository;
    
    @Autowired
    private CustomerInfoRepository customerInfoRepository;
    
    @Autowired
    private InvoiceItemRepository invoiceItemRepository;
    
    
    @Transactional
    public void loadSampleData() {
        // Check if data already exists - only check sales data
        boolean hasSalesData = !salesDataRepository.findAll().isEmpty();
        boolean hasInvoiceItems = !invoiceItemRepository.findAll().isEmpty();
        
        if (!hasSalesData) {
            // Insert customer data first
            insertCustomerData();
            
            // Insert sales data
            insertSalesData();
        }
        
        // Always insert sample invoice items for demo - clear existing ones first
        if (hasInvoiceItems) {
            // Clear existing items and recreate for demo
            for (InvoiceItemData item : invoiceItemRepository.findAll()) {
                invoiceItemRepository.delete(item);
            }
        }
        insertSampleInvoiceItems();
    }
    
    private void insertCustomerData() {
        Calendar cal = Calendar.getInstance();
        
        // Customer 1
        CustomerInfoEntity customer1 = new CustomerInfoEntity();
        customer1.setCustomerCodeRef("CUST001");
        customer1.setFullNameText("John Smith");
        customer1.setCompanyNameInfo("ABC Corp");
        customer1.setAccountStatusCode("ACTIVE");
        customer1.setAddressLineOne("123 Main St");
        customer1.setAddressLineTwo("Suite 100");
        customer1.setCityName("New York");
        customer1.setStateProvinceCode("NY");
        customer1.setCountryCodeIso("US");
        customer1.setPostalZipCode("10001");
        customer1.setPrimaryEmailAddr("john@abccorp.com");
        customer1.setPhoneNumberPrimary("555-0101");
        customer1.setCreditLimitAmt(new BigDecimal("50000.00"));
        customer1.setDiscountRatePct(new BigDecimal("0.05"));
        customer1.setCustomerTypeFlag("BUSINESS");
        customer1.setTerritoryRegionCode("NORTH");
        customer1.setSalesRepAssigned("REP001");
        customer1.setCreatedDateTimestamp(new Date());
        customer1.setLastModifiedDate(new Date());
        customerInfoRepository.save(customer1);
        
        // Customer 2
        CustomerInfoEntity customer2 = new CustomerInfoEntity();
        customer2.setCustomerCodeRef("CUST002");
        customer2.setFullNameText("Sarah Johnson");
        customer2.setCompanyNameInfo("XYZ Inc");
        customer2.setAccountStatusCode("ACTIVE");
        customer2.setAddressLineOne("456 Oak Ave");
        customer2.setCityName("Los Angeles");
        customer2.setStateProvinceCode("CA");
        customer2.setCountryCodeIso("US");
        customer2.setPostalZipCode("90210");
        customer2.setPrimaryEmailAddr("sarah@xyzinc.com");
        customer2.setPhoneNumberPrimary("555-0201");
        customer2.setCreditLimitAmt(new BigDecimal("25000.00"));
        customer2.setDiscountRatePct(new BigDecimal("0.03"));
        customer2.setCustomerTypeFlag("BUSINESS");
        customer2.setTerritoryRegionCode("SOUTH");
        customer2.setSalesRepAssigned("REP002");
        customer2.setCreatedDateTimestamp(new Date());
        customer2.setLastModifiedDate(new Date());
        customerInfoRepository.save(customer2);
        
        // Customer 3
        CustomerInfoEntity customer3 = new CustomerInfoEntity();
        customer3.setCustomerCodeRef("CUST003");
        customer3.setFullNameText("Mike Brown");
        customer3.setAccountStatusCode("ACTIVE");
        customer3.setAddressLineOne("789 Pine St");
        customer3.setAddressLineTwo("Apt 5B");
        customer3.setCityName("Chicago");
        customer3.setStateProvinceCode("IL");
        customer3.setCountryCodeIso("US");
        customer3.setPostalZipCode("60601");
        customer3.setPrimaryEmailAddr("mike.brown@email.com");
        customer3.setPhoneNumberPrimary("555-0301");
        customer3.setCreditLimitAmt(new BigDecimal("15000.00"));
        customer3.setDiscountRatePct(new BigDecimal("0.10"));
        customer3.setCustomerTypeFlag("INDIVIDUAL");
        customer3.setTerritoryRegionCode("WEST");
        customer3.setSalesRepAssigned("REP003");
        customer3.setCreatedDateTimestamp(new Date());
        customer3.setLastModifiedDate(new Date());
        customerInfoRepository.save(customer3);
    }
    
    private void insertSalesData() {
        Calendar cal = Calendar.getInstance();
        
        // August 2025 data (current month)
        cal.set(2025, Calendar.AUGUST, 15);
        createSalesRecord("CUST001", "PROD001", new BigDecimal("10.99"), 5, "NORTH", "PAID", cal.getTime());
        createSalesRecord("CUST002", "PROD002", new BigDecimal("15.50"), 3, "SOUTH", "PENDING", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 10);
        createSalesRecord("CUST001", "PROD002", new BigDecimal("15.50"), 2, "NORTH", "PAID", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 8);
        createSalesRecord("CUST003", "PROD003", new BigDecimal("25.99"), 4, "WEST", "PAID", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 1);
        createSalesRecord("CUST001", "PROD004", new BigDecimal("99.99"), 1, "EAST", "PAID", cal.getTime());
        
        // July 2025 data (within last 30 days)
        cal.set(2025, Calendar.JULY, 30);
        createSalesRecord("CUST002", "PROD001", new BigDecimal("10.99"), 15, "CENTRAL", "PENDING", cal.getTime());
        
        cal.set(2025, Calendar.JULY, 25);
        createSalesRecord("CUST003", "PROD005", new BigDecimal("45.50"), 8, "NORTH", "PAID", cal.getTime());
        
        cal.set(2025, Calendar.JULY, 28);
        createSalesRecord("CUST001", "PROD006", new BigDecimal("199.99"), 2, "SOUTH", "CANCELLED", cal.getTime());
        
        // Additional recent data
        cal.set(2025, Calendar.AUGUST, 12);
        createSalesRecord("CUST002", "PROD007", new BigDecimal("35.75"), 6, "WEST", "PAID", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 14);
        createSalesRecord("CUST003", "PROD008", new BigDecimal("12.25"), 20, "EAST", "PENDING", cal.getTime());
        
        cal.set(2025, Calendar.AUGUST, 5);
        createSalesRecord("CUST001", "PROD009", new BigDecimal("67.89"), 3, "CENTRAL", "PAID", cal.getTime());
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
        sale.setSalesRepId("REP00" + (Math.random() > 0.5 ? "1" : "2"));
        sale.setSpecialNotes("Sample data for training");
        
        // Calculate total
        BigDecimal subtotal = unitAmt.multiply(new BigDecimal(qty));
        BigDecimal discount = subtotal.multiply(sale.getDiscountPct());
        BigDecimal afterDiscount = subtotal.subtract(discount);
        BigDecimal tax = afterDiscount.multiply(sale.getTaxAmt());
        BigDecimal total = afterDiscount.add(tax);
        sale.setTotalVal(total);
        
        salesDataRepository.save(sale);
    }
    
    private void insertSampleInvoiceItems() {
        // Create some pending invoice items for demonstration
        InvoiceItemData item1 = new InvoiceItemData();
        item1.setInvoiceNumberRef("INV-12345-PENDING");
        item1.setProductIdentifier("PROD-001");
        item1.setDescriptionText("Widget Type A");
        item1.setItemQuantity(5);
        item1.setPricePerUnit(new BigDecimal("29.99"));
        item1.setLineTotalAmount(new BigDecimal("149.95"));
        item1.setDiscountApplied(new BigDecimal("0.00"));
        item1.setTaxRatePct(new BigDecimal("8.25"));
        item1.setTaxAmountCalc(new BigDecimal("12.37"));
        // Leave finalLineTotal as null to make it "pending"
        item1.setItemCreatedDate(new Date());
        item1.setLastUpdateTimestamp(new Date());
        item1.setCategoryRef("WIDGETS");
        item1.setSupplierCode("SUPPLIER-A");
        item1.setWarehouseLocation("WH-001");
        invoiceItemRepository.save(item1);

        InvoiceItemData item2 = new InvoiceItemData();
        item2.setInvoiceNumberRef("INV-67890-PENDING");
        item2.setProductIdentifier("PROD-002");
        item2.setDescriptionText("Gadget Pro Max");
        item2.setItemQuantity(2);
        item2.setPricePerUnit(new BigDecimal("199.99"));
        item2.setLineTotalAmount(new BigDecimal("399.98"));
        item2.setDiscountApplied(new BigDecimal("20.00"));
        item2.setTaxRatePct(new BigDecimal("8.25"));
        item2.setTaxAmountCalc(new BigDecimal("31.37"));
        // Leave finalLineTotal as null to make it "pending"
        item2.setItemCreatedDate(new Date());
        item2.setLastUpdateTimestamp(new Date());
        item2.setCategoryRef("GADGETS");
        item2.setSupplierCode("SUPPLIER-B");
        item2.setWarehouseLocation("WH-002");
        invoiceItemRepository.save(item2);

        InvoiceItemData item3 = new InvoiceItemData();
        item3.setInvoiceNumberRef("INV-DEMO-001");
        item3.setProductIdentifier("PROD-003");
        item3.setDescriptionText("Legacy Component X");
        item3.setItemQuantity(10);
        item3.setPricePerUnit(new BigDecimal("15.75"));
        item3.setLineTotalAmount(new BigDecimal("157.50"));
        item3.setDiscountApplied(new BigDecimal("7.50"));
        item3.setTaxRatePct(new BigDecimal("8.25"));
        item3.setTaxAmountCalc(new BigDecimal("12.38"));
        // Leave finalLineTotal as null to make it "pending"
        item3.setItemCreatedDate(new Date());
        item3.setLastUpdateTimestamp(new Date());
        item3.setCategoryRef("LEGACY");
        item3.setSupplierCode("LEGACY-SUPPLIER");
        item3.setWarehouseLocation("WH-LEGACY");
        invoiceItemRepository.save(item3);
    }
    
}