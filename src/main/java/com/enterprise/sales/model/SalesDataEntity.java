package com.enterprise.sales.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "sales_data_info")
public class SalesDataEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "item_ref")
    private String itemRef;
    
    @Column(name = "qty_val")
    private Integer qtyVal;
    
    @Column(name = "unit_amt")
    private BigDecimal unitAmt;
    
    @Column(name = "total_val")
    private BigDecimal totalVal;
    
    @Column(name = "sales_date")
    @Temporal(TemporalType.DATE)
    private Date salesDate;
    
    @Column(name = "customer_ref_id")
    private String customerRefId;
    
    @Column(name = "status_code")
    private String statusCode;
    
    @Column(name = "region_code")
    private String regionCode;
    
    @Column(name = "sales_rep_id")
    private String salesRepId;
    
    @Column(name = "discount_pct")
    private BigDecimal discountPct;
    
    @Column(name = "tax_amt")
    private BigDecimal taxAmt;
    
    @Column(name = "created_timestamp")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdTimestamp;
    
    @Column(name = "modified_timestamp")
    @Temporal(TemporalType.TIMESTAMP)
    private Date modifiedTimestamp;
    
    @Column(name = "invoice_ref")
    private String invoiceRef;
    
    @Column(name = "payment_status")
    private String paymentStatus;
    
    @Column(name = "special_notes")
    private String specialNotes;
    
    @OneToMany(mappedBy = "saleData", fetch = FetchType.LAZY)
    private List<InvoiceItemData> invoiceItems;
    
    public SalesDataEntity() {}
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getItemRef() {
        return itemRef;
    }
    
    public void setItemRef(String itemRef) {
        this.itemRef = itemRef;
    }
    
    public Integer getQtyVal() {
        return qtyVal;
    }
    
    public void setQtyVal(Integer qtyVal) {
        this.qtyVal = qtyVal;
    }
    
    public BigDecimal getUnitAmt() {
        return unitAmt;
    }
    
    public void setUnitAmt(BigDecimal unitAmt) {
        this.unitAmt = unitAmt;
    }
    
    public BigDecimal getTotalVal() {
        return totalVal;
    }
    
    public void setTotalVal(BigDecimal totalVal) {
        this.totalVal = totalVal;
    }
    
    public Date getSalesDate() {
        return salesDate;
    }
    
    public void setSalesDate(Date salesDate) {
        this.salesDate = salesDate;
    }
    
    public String getCustomerRefId() {
        return customerRefId;
    }
    
    public void setCustomerRefId(String customerRefId) {
        this.customerRefId = customerRefId;
    }
    
    public String getStatusCode() {
        return statusCode;
    }
    
    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }
    
    public String getRegionCode() {
        return regionCode;
    }
    
    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }
    
    public String getSalesRepId() {
        return salesRepId;
    }
    
    public void setSalesRepId(String salesRepId) {
        this.salesRepId = salesRepId;
    }
    
    public BigDecimal getDiscountPct() {
        return discountPct;
    }
    
    public void setDiscountPct(BigDecimal discountPct) {
        this.discountPct = discountPct;
    }
    
    public BigDecimal getTaxAmt() {
        return taxAmt;
    }
    
    public void setTaxAmt(BigDecimal taxAmt) {
        this.taxAmt = taxAmt;
    }
    
    public Date getCreatedTimestamp() {
        return createdTimestamp;
    }
    
    public void setCreatedTimestamp(Date createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }
    
    public Date getModifiedTimestamp() {
        return modifiedTimestamp;
    }
    
    public void setModifiedTimestamp(Date modifiedTimestamp) {
        this.modifiedTimestamp = modifiedTimestamp;
    }
    
    public String getInvoiceRef() {
        return invoiceRef;
    }
    
    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }
    
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    public String getSpecialNotes() {
        return specialNotes;
    }
    
    public void setSpecialNotes(String specialNotes) {
        this.specialNotes = specialNotes;
    }
    
    public List<InvoiceItemData> getInvoiceItems() {
        return invoiceItems;
    }
    
    public void setInvoiceItems(List<InvoiceItemData> invoiceItems) {
        this.invoiceItems = invoiceItems;
    }
}