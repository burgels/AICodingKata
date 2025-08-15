package com.enterprise.sales.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "customer_info_data")
public class CustomerInfoEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long custId;
    
    @Column(name = "customer_code_ref")
    private String customerCodeRef;
    
    @Column(name = "full_name_text")
    private String fullNameText;
    
    @Column(name = "company_name_info")
    private String companyNameInfo;
    
    @Column(name = "primary_email_addr")
    private String primaryEmailAddr;
    
    @Column(name = "phone_number_primary")
    private String phoneNumberPrimary;
    
    @Column(name = "phone_number_secondary")
    private String phoneNumberSecondary;
    
    @Column(name = "address_line_one")
    private String addressLineOne;
    
    @Column(name = "address_line_two")
    private String addressLineTwo;
    
    @Column(name = "city_name")
    private String cityName;
    
    @Column(name = "state_province_code")
    private String stateProvinceCode;
    
    @Column(name = "postal_zip_code")
    private String postalZipCode;
    
    @Column(name = "country_code_iso")
    private String countryCodeIso;
    
    @Column(name = "customer_type_flag")
    private String customerTypeFlag;
    
    @Column(name = "credit_limit_amt")
    private BigDecimal creditLimitAmt;
    
    @Column(name = "payment_terms_days")
    private Integer paymentTermsDays;
    
    @Column(name = "discount_rate_pct")
    private BigDecimal discountRatePct;
    
    @Column(name = "tax_exempt_status")
    private Boolean taxExemptStatus;
    
    @Column(name = "account_status_code")
    private String accountStatusCode;
    
    @Column(name = "sales_rep_assigned")
    private String salesRepAssigned;
    
    @Column(name = "territory_region_code")
    private String territoryRegionCode;
    
    @Column(name = "created_date_timestamp")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdDateTimestamp;
    
    @Column(name = "last_modified_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastModifiedDate;
    
    @Column(name = "last_order_date")
    @Temporal(TemporalType.DATE)
    private Date lastOrderDate;
    
    @Column(name = "total_lifetime_value")
    private BigDecimal totalLifetimeValue;
    
    @Column(name = "preferred_contact_method")
    private String preferredContactMethod;
    
    @Column(name = "marketing_opt_in_flag")
    private Boolean marketingOptInFlag;
    
    @Column(name = "special_instructions_text")
    private String specialInstructionsText;
    
    @OneToMany(mappedBy = "customerInfo", fetch = FetchType.LAZY)
    private List<InvoiceItemData> invoiceItems;
    
    public CustomerInfoEntity() {}
    
    public Long getCustId() {
        return custId;
    }
    
    public void setCustId(Long custId) {
        this.custId = custId;
    }
    
    public String getCustomerCodeRef() {
        return customerCodeRef;
    }
    
    public void setCustomerCodeRef(String customerCodeRef) {
        this.customerCodeRef = customerCodeRef;
    }
    
    public String getFullNameText() {
        return fullNameText;
    }
    
    public void setFullNameText(String fullNameText) {
        this.fullNameText = fullNameText;
    }
    
    public String getCompanyNameInfo() {
        return companyNameInfo;
    }
    
    public void setCompanyNameInfo(String companyNameInfo) {
        this.companyNameInfo = companyNameInfo;
    }
    
    public String getPrimaryEmailAddr() {
        return primaryEmailAddr;
    }
    
    public void setPrimaryEmailAddr(String primaryEmailAddr) {
        this.primaryEmailAddr = primaryEmailAddr;
    }
    
    public String getPhoneNumberPrimary() {
        return phoneNumberPrimary;
    }
    
    public void setPhoneNumberPrimary(String phoneNumberPrimary) {
        this.phoneNumberPrimary = phoneNumberPrimary;
    }
    
    public String getPhoneNumberSecondary() {
        return phoneNumberSecondary;
    }
    
    public void setPhoneNumberSecondary(String phoneNumberSecondary) {
        this.phoneNumberSecondary = phoneNumberSecondary;
    }
    
    public String getAddressLineOne() {
        return addressLineOne;
    }
    
    public void setAddressLineOne(String addressLineOne) {
        this.addressLineOne = addressLineOne;
    }
    
    public String getAddressLineTwo() {
        return addressLineTwo;
    }
    
    public void setAddressLineTwo(String addressLineTwo) {
        this.addressLineTwo = addressLineTwo;
    }
    
    public String getCityName() {
        return cityName;
    }
    
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    
    public String getStateProvinceCode() {
        return stateProvinceCode;
    }
    
    public void setStateProvinceCode(String stateProvinceCode) {
        this.stateProvinceCode = stateProvinceCode;
    }
    
    public String getPostalZipCode() {
        return postalZipCode;
    }
    
    public void setPostalZipCode(String postalZipCode) {
        this.postalZipCode = postalZipCode;
    }
    
    public String getCountryCodeIso() {
        return countryCodeIso;
    }
    
    public void setCountryCodeIso(String countryCodeIso) {
        this.countryCodeIso = countryCodeIso;
    }
    
    public String getCustomerTypeFlag() {
        return customerTypeFlag;
    }
    
    public void setCustomerTypeFlag(String customerTypeFlag) {
        this.customerTypeFlag = customerTypeFlag;
    }
    
    public BigDecimal getCreditLimitAmt() {
        return creditLimitAmt;
    }
    
    public void setCreditLimitAmt(BigDecimal creditLimitAmt) {
        this.creditLimitAmt = creditLimitAmt;
    }
    
    public Integer getPaymentTermsDays() {
        return paymentTermsDays;
    }
    
    public void setPaymentTermsDays(Integer paymentTermsDays) {
        this.paymentTermsDays = paymentTermsDays;
    }
    
    public BigDecimal getDiscountRatePct() {
        return discountRatePct;
    }
    
    public void setDiscountRatePct(BigDecimal discountRatePct) {
        this.discountRatePct = discountRatePct;
    }
    
    public Boolean getTaxExemptStatus() {
        return taxExemptStatus;
    }
    
    public void setTaxExemptStatus(Boolean taxExemptStatus) {
        this.taxExemptStatus = taxExemptStatus;
    }
    
    public String getAccountStatusCode() {
        return accountStatusCode;
    }
    
    public void setAccountStatusCode(String accountStatusCode) {
        this.accountStatusCode = accountStatusCode;
    }
    
    public String getSalesRepAssigned() {
        return salesRepAssigned;
    }
    
    public void setSalesRepAssigned(String salesRepAssigned) {
        this.salesRepAssigned = salesRepAssigned;
    }
    
    public String getTerritoryRegionCode() {
        return territoryRegionCode;
    }
    
    public void setTerritoryRegionCode(String territoryRegionCode) {
        this.territoryRegionCode = territoryRegionCode;
    }
    
    public Date getCreatedDateTimestamp() {
        return createdDateTimestamp;
    }
    
    public void setCreatedDateTimestamp(Date createdDateTimestamp) {
        this.createdDateTimestamp = createdDateTimestamp;
    }
    
    public Date getLastModifiedDate() {
        return lastModifiedDate;
    }
    
    public void setLastModifiedDate(Date lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }
    
    public Date getLastOrderDate() {
        return lastOrderDate;
    }
    
    public void setLastOrderDate(Date lastOrderDate) {
        this.lastOrderDate = lastOrderDate;
    }
    
    public BigDecimal getTotalLifetimeValue() {
        return totalLifetimeValue;
    }
    
    public void setTotalLifetimeValue(BigDecimal totalLifetimeValue) {
        this.totalLifetimeValue = totalLifetimeValue;
    }
    
    public String getPreferredContactMethod() {
        return preferredContactMethod;
    }
    
    public void setPreferredContactMethod(String preferredContactMethod) {
        this.preferredContactMethod = preferredContactMethod;
    }
    
    public Boolean getMarketingOptInFlag() {
        return marketingOptInFlag;
    }
    
    public void setMarketingOptInFlag(Boolean marketingOptInFlag) {
        this.marketingOptInFlag = marketingOptInFlag;
    }
    
    public String getSpecialInstructionsText() {
        return specialInstructionsText;
    }
    
    public void setSpecialInstructionsText(String specialInstructionsText) {
        this.specialInstructionsText = specialInstructionsText;
    }
    
    public List<InvoiceItemData> getInvoiceItems() {
        return invoiceItems;
    }
    
    public void setInvoiceItems(List<InvoiceItemData> invoiceItems) {
        this.invoiceItems = invoiceItems;
    }
}