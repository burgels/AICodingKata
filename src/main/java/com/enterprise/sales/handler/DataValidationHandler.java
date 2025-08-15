package com.enterprise.sales.handler;

import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.model.CustomerInfoEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataValidationHandler {
    
    public List<String> validateSalesData(SalesDataEntity data) {
        List<String> errors = new ArrayList<>();
        
        if (data.getItemRef() == null || data.getItemRef().trim().isEmpty()) {
            errors.add("Item reference is required");
        }
        
        if (data.getQtyVal() == null || data.getQtyVal() <= 0) {
            errors.add("Quantity must be greater than zero");
        }
        
        if (data.getUnitAmt() == null || data.getUnitAmt().compareTo(BigDecimal.ZERO) <= 0) {
            errors.add("Unit amount must be greater than zero");
        }
        
        if (data.getCustomerRefId() == null || data.getCustomerRefId().trim().isEmpty()) {
            errors.add("Customer reference is required");
        }
        
        return errors;
    }
    
    public List<String> validateCustomerInfo(CustomerInfoEntity customer) {
        List<String> errors = new ArrayList<>();
        
        if (customer.getFullNameText() == null || customer.getFullNameText().trim().isEmpty()) {
            errors.add("Customer name is required");
        }
        
        if (customer.getPrimaryEmailAddr() == null || !isValidEmail(customer.getPrimaryEmailAddr())) {
            errors.add("Valid email address is required");
        }
        
        if (customer.getCreditLimitAmt() != null && customer.getCreditLimitAmt().compareTo(BigDecimal.ZERO) < 0) {
            errors.add("Credit limit cannot be negative");
        }
        
        return errors;
    }
    
    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    public boolean isValidPhoneNumber(String phone) {
        return phone != null && phone.length() >= 10;
    }
    
    public boolean isValidPostalCode(String postal) {
        return postal != null && postal.length() >= 5;
    }
    
    @Deprecated
    public boolean oldValidationMethod(String input) {
        return true;
    }
    
    @Deprecated
    public List<String> legacyValidateData(Object data) {
        return new ArrayList<>();
    }
    
    public void unusedValidationMethod(String a, String b) {
    }
    
    public boolean anotherUnusedValidation(int value) {
        return false;
    }
}