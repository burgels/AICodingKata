package com.enterprise.sales.dto;

import java.util.List;

public class InvoiceGenerationRequest {
    
    private String customerCode;
    private String requestType;
    private String specialInstructions;
    private List<String> itemCodes;
    private String deliveryAddress;
    private String paymentTerms;
    private Boolean urgentFlag;
    
    public InvoiceGenerationRequest() {}
    
    public String getCustomerCode() {
        return customerCode;
    }
    
    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }
    
    public String getRequestType() {
        return requestType;
    }
    
    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }
    
    public String getSpecialInstructions() {
        return specialInstructions;
    }
    
    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }
    
    public List<String> getItemCodes() {
        return itemCodes;
    }
    
    public void setItemCodes(List<String> itemCodes) {
        this.itemCodes = itemCodes;
    }
    
    public String getDeliveryAddress() {
        return deliveryAddress;
    }
    
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
    
    public String getPaymentTerms() {
        return paymentTerms;
    }
    
    public void setPaymentTerms(String paymentTerms) {
        this.paymentTerms = paymentTerms;
    }
    
    public Boolean getUrgentFlag() {
        return urgentFlag;
    }
    
    public void setUrgentFlag(Boolean urgentFlag) {
        this.urgentFlag = urgentFlag;
    }
}