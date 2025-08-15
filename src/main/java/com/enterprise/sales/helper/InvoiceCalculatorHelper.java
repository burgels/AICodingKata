package com.enterprise.sales.helper;

import com.enterprise.sales.model.InvoiceItemData;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class InvoiceCalculatorHelper {
    
    public BigDecimal calculateFinalLineTotal(InvoiceItemData item) {
        if (item == null || item.getLineTotalAmount() == null) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal finalTotal = item.getLineTotalAmount();
        
        if (item.getDiscountApplied() != null) {
            finalTotal = finalTotal.subtract(item.getDiscountApplied());
        }
        
        if (item.getTaxAmountCalc() != null) {
            finalTotal = finalTotal.add(item.getTaxAmountCalc());
        }
        
        return finalTotal.setScale(2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculateLineDiscount(BigDecimal lineAmount, BigDecimal discountPercent) {
        if (lineAmount == null || discountPercent == null) {
            return BigDecimal.ZERO;
        }
        
        return lineAmount.multiply(discountPercent).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculateLineTax(BigDecimal baseAmount, BigDecimal taxRate) {
        if (baseAmount == null || taxRate == null) {
            return BigDecimal.ZERO;
        }
        
        return baseAmount.multiply(taxRate).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculateDiscount(BigDecimal discountPercent, BigDecimal amount) {
        if (discountPercent == null || amount == null) {
            return BigDecimal.ZERO;
        }
        
        return amount.multiply(discountPercent).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
    }
    
    @Deprecated
    public BigDecimal legacyInvoiceCalculation(InvoiceItemData item) {
        return BigDecimal.ZERO;
    }
}