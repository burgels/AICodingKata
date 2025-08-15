package com.enterprise.sales.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "invoice_item_tbl")
public class InvoiceItemData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;
    
    @Column(name = "invoice_number_ref")
    private String invoiceNumberRef;
    
    @Column(name = "product_identifier")
    private String productIdentifier;
    
    @Column(name = "description_text")
    private String descriptionText;
    
    @Column(name = "item_quantity")
    private Integer itemQuantity;
    
    @Column(name = "price_per_unit")
    private BigDecimal pricePerUnit;
    
    @Column(name = "line_total_amount")
    private BigDecimal lineTotalAmount;
    
    @Column(name = "discount_applied")
    private BigDecimal discountApplied;
    
    @Column(name = "tax_rate_pct")
    private BigDecimal taxRatePct;
    
    @Column(name = "tax_amount_calc")
    private BigDecimal taxAmountCalc;
    
    @Column(name = "final_line_total")
    private BigDecimal finalLineTotal;
    
    @Column(name = "item_created_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date itemCreatedDate;
    
    @Column(name = "last_update_timestamp")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdateTimestamp;
    
    @Column(name = "category_ref")
    private String categoryRef;
    
    @Column(name = "supplier_code")
    private String supplierCode;
    
    @Column(name = "warehouse_location")
    private String warehouseLocation;
    
    @Column(name = "serial_batch_number")
    private String serialBatchNumber;
    
    @Column(name = "expiry_date_info")
    @Temporal(TemporalType.DATE)
    private Date expiryDateInfo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sales_data_id")
    private SalesDataEntity saleData;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_info_id")
    private CustomerInfoEntity customerInfo;
    
    public InvoiceItemData() {}
    
    public Long getItemId() {
        return itemId;
    }
    
    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }
    
    public String getInvoiceNumberRef() {
        return invoiceNumberRef;
    }
    
    public void setInvoiceNumberRef(String invoiceNumberRef) {
        this.invoiceNumberRef = invoiceNumberRef;
    }
    
    public String getProductIdentifier() {
        return productIdentifier;
    }
    
    public void setProductIdentifier(String productIdentifier) {
        this.productIdentifier = productIdentifier;
    }
    
    public String getDescriptionText() {
        return descriptionText;
    }
    
    public void setDescriptionText(String descriptionText) {
        this.descriptionText = descriptionText;
    }
    
    public Integer getItemQuantity() {
        return itemQuantity;
    }
    
    public void setItemQuantity(Integer itemQuantity) {
        this.itemQuantity = itemQuantity;
    }
    
    public BigDecimal getPricePerUnit() {
        return pricePerUnit;
    }
    
    public void setPricePerUnit(BigDecimal pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }
    
    public BigDecimal getLineTotalAmount() {
        return lineTotalAmount;
    }
    
    public void setLineTotalAmount(BigDecimal lineTotalAmount) {
        this.lineTotalAmount = lineTotalAmount;
    }
    
    public BigDecimal getDiscountApplied() {
        return discountApplied;
    }
    
    public void setDiscountApplied(BigDecimal discountApplied) {
        this.discountApplied = discountApplied;
    }
    
    public BigDecimal getTaxRatePct() {
        return taxRatePct;
    }
    
    public void setTaxRatePct(BigDecimal taxRatePct) {
        this.taxRatePct = taxRatePct;
    }
    
    public BigDecimal getTaxAmountCalc() {
        return taxAmountCalc;
    }
    
    public void setTaxAmountCalc(BigDecimal taxAmountCalc) {
        this.taxAmountCalc = taxAmountCalc;
    }
    
    public BigDecimal getFinalLineTotal() {
        return finalLineTotal;
    }
    
    public void setFinalLineTotal(BigDecimal finalLineTotal) {
        this.finalLineTotal = finalLineTotal;
    }
    
    public Date getItemCreatedDate() {
        return itemCreatedDate;
    }
    
    public void setItemCreatedDate(Date itemCreatedDate) {
        this.itemCreatedDate = itemCreatedDate;
    }
    
    public Date getLastUpdateTimestamp() {
        return lastUpdateTimestamp;
    }
    
    public void setLastUpdateTimestamp(Date lastUpdateTimestamp) {
        this.lastUpdateTimestamp = lastUpdateTimestamp;
    }
    
    public String getCategoryRef() {
        return categoryRef;
    }
    
    public void setCategoryRef(String categoryRef) {
        this.categoryRef = categoryRef;
    }
    
    public String getSupplierCode() {
        return supplierCode;
    }
    
    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }
    
    public String getWarehouseLocation() {
        return warehouseLocation;
    }
    
    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }
    
    public String getSerialBatchNumber() {
        return serialBatchNumber;
    }
    
    public void setSerialBatchNumber(String serialBatchNumber) {
        this.serialBatchNumber = serialBatchNumber;
    }
    
    public Date getExpiryDateInfo() {
        return expiryDateInfo;
    }
    
    public void setExpiryDateInfo(Date expiryDateInfo) {
        this.expiryDateInfo = expiryDateInfo;
    }
    
    public SalesDataEntity getSaleData() {
        return saleData;
    }
    
    public void setSaleData(SalesDataEntity saleData) {
        this.saleData = saleData;
    }
    
    public CustomerInfoEntity getCustomerInfo() {
        return customerInfo;
    }
    
    public void setCustomerInfo(CustomerInfoEntity customerInfo) {
        this.customerInfo = customerInfo;
    }
}