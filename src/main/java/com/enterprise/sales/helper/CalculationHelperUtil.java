package com.enterprise.sales.helper;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class CalculationHelperUtil {
    
    public BigDecimal calculateTotalWithTax(BigDecimal unitAmount, Integer quantity, 
                                            BigDecimal discountPercent, BigDecimal taxAmount) {
        if (unitAmount == null || quantity == null) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal lineTotal = unitAmount.multiply(new BigDecimal(quantity));
        
        if (discountPercent != null && discountPercent.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal discountAmount = lineTotal.multiply(discountPercent).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
            lineTotal = lineTotal.subtract(discountAmount);
        }
        
        if (taxAmount != null) {
            lineTotal = lineTotal.add(taxAmount);
        }
        
        return lineTotal.setScale(2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculateDiscount(BigDecimal discountPercent, BigDecimal amount) {
        if (discountPercent == null || amount == null) {
            return BigDecimal.ZERO;
        }
        
        return amount.multiply(discountPercent).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculateTaxAmount(BigDecimal baseAmount, BigDecimal taxRate) {
        if (baseAmount == null || taxRate == null) {
            return BigDecimal.ZERO;
        }
        
        return baseAmount.multiply(taxRate).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculatePercentage(BigDecimal part, BigDecimal total) {
        if (total == null || total.compareTo(BigDecimal.ZERO) == 0 || part == null) {
            return BigDecimal.ZERO;
        }
        
        return part.divide(total, 4, RoundingMode.HALF_UP).multiply(new BigDecimal(100));
    }
    
    @Deprecated
    public BigDecimal oldCalculationMethod(BigDecimal a, BigDecimal b) {
        return BigDecimal.ZERO;
    }
    
    @Deprecated
    public void legacyTaxCalculation() {
    }
}