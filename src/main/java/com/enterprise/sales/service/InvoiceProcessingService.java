package com.enterprise.sales.service;

import com.enterprise.sales.model.InvoiceItemData;
import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.model.CustomerInfoEntity;
import com.enterprise.sales.repository.InvoiceItemRepository;
import com.enterprise.sales.repository.CustomerInfoRepository;
import com.enterprise.sales.repository.SalesDataRepository;
import com.enterprise.sales.helper.InvoiceCalculatorHelper;
import com.enterprise.sales.dto.InvoiceGenerationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class InvoiceProcessingService {
    
    @Autowired
    private InvoiceItemRepository invoiceItemRepo;
    
    @Autowired
    private CustomerInfoRepository customerRepo;
    
    @Autowired
    private SalesDataRepository salesRepo;
    
    @Autowired
    private InvoiceCalculatorHelper calculatorHelper;
    
    @Autowired
    private ReportGenerationManager reportManager;
    
    @Transactional
    public String generateInvoiceForCustomer(InvoiceGenerationRequest request) {
        CustomerInfoEntity customer = customerRepo.findByCustomerCodeRef(request.getCustomerCode());
        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }
        
        String invoiceNumber = generateInvoiceNumber();
        Date currentDate = new Date();
        
        List<SalesDataEntity> salesData = salesRepo.findByCustomerRefIdAndInvoiceRef(
            request.getCustomerCode(), null);
        
        BigDecimal totalInvoiceAmount = BigDecimal.ZERO;
        
        for (SalesDataEntity sale : salesData) {
            InvoiceItemData invoiceItem = new InvoiceItemData();
            invoiceItem.setInvoiceNumberRef(invoiceNumber);
            invoiceItem.setProductIdentifier(sale.getItemRef());
            invoiceItem.setItemQuantity(sale.getQtyVal());
            invoiceItem.setPricePerUnit(sale.getUnitAmt());
            invoiceItem.setLineTotalAmount(sale.getTotalVal());
            invoiceItem.setDiscountApplied(calculatorHelper.calculateDiscount(sale.getDiscountPct(), sale.getTotalVal()));
            invoiceItem.setTaxAmountCalc(sale.getTaxAmt());
            invoiceItem.setFinalLineTotal(calculatorHelper.calculateFinalLineTotal(invoiceItem));
            invoiceItem.setItemCreatedDate(currentDate);
            invoiceItem.setLastUpdateTimestamp(currentDate);
            invoiceItem.setCustomerInfo(customer);
            invoiceItem.setSaleData(sale);
            
            invoiceItemRepo.save(invoiceItem);
            
            totalInvoiceAmount = totalInvoiceAmount.add(invoiceItem.getFinalLineTotal());
            
            sale.setInvoiceRef(invoiceNumber);
            sale.setModifiedTimestamp(currentDate);
            salesRepo.save(sale);
        }
        
        return invoiceNumber;
    }
    
    public List<InvoiceItemData> getInvoiceItems(String invoiceNumber) {
        return invoiceItemRepo.findByInvoiceNumberRef(invoiceNumber);
    }
    
    public BigDecimal calculateInvoiceTotal(String invoiceNumber) {
        List<InvoiceItemData> items = invoiceItemRepo.findByInvoiceNumberRef(invoiceNumber);
        BigDecimal total = BigDecimal.ZERO;
        
        for (InvoiceItemData item : items) {
            if (item.getFinalLineTotal() != null) {
                total = total.add(item.getFinalLineTotal());
            }
        }
        
        return total;
    }
    
    @Transactional
    public void updateInvoiceItemQuantity(Long itemId, Integer newQuantity) {
        InvoiceItemData item = invoiceItemRepo.findById(itemId);
        if (item != null) {
            item.setItemQuantity(newQuantity);
            BigDecimal newLineTotal = item.getPricePerUnit().multiply(new BigDecimal(newQuantity));
            item.setLineTotalAmount(newLineTotal);
            item.setFinalLineTotal(calculatorHelper.calculateFinalLineTotal(item));
            item.setLastUpdateTimestamp(new Date());
            invoiceItemRepo.save(item);
        }
    }
    
    private String generateInvoiceNumber() {
        return "INV-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    @Deprecated
    public void legacyInvoiceGeneration() {
    }
    
    @Deprecated
    public String oldInvoiceNumberGenerator(String prefix) {
        return "";
    }
    
    public List<InvoiceItemData> findPendingInvoiceItems() {
        return invoiceItemRepo.findByFinalLineTotalIsNull();
    }
    
    public void recalculateAllInvoiceTotals() {
        List<InvoiceItemData> allItems = invoiceItemRepo.findAll();
        for (InvoiceItemData item : allItems) {
            item.setFinalLineTotal(calculatorHelper.calculateFinalLineTotal(item));
            item.setLastUpdateTimestamp(new Date());
            invoiceItemRepo.save(item);
        }
    }
}