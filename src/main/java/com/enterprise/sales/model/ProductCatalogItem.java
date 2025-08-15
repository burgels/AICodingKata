package com.enterprise.sales.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "product_catalog_master")
public class ProductCatalogItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productRecordId;
    
    @Column(name = "product_sku_code")
    private String productSkuCode;
    
    @Column(name = "product_name_desc")
    private String productNameDesc;
    
    @Column(name = "product_description_long")
    private String productDescriptionLong;
    
    @Column(name = "category_classification")
    private String categoryClassification;
    
    @Column(name = "subcategory_type")
    private String subcategoryType;
    
    @Column(name = "brand_manufacturer")
    private String brandManufacturer;
    
    @Column(name = "supplier_vendor_code")
    private String supplierVendorCode;
    
    @Column(name = "unit_of_measure")
    private String unitOfMeasure;
    
    @Column(name = "standard_cost_price")
    private BigDecimal standardCostPrice;
    
    @Column(name = "retail_selling_price")
    private BigDecimal retailSellingPrice;
    
    @Column(name = "wholesale_price_level")
    private BigDecimal wholesalePriceLevel;
    
    @Column(name = "minimum_order_qty")
    private Integer minimumOrderQty;
    
    @Column(name = "maximum_order_limit")
    private Integer maximumOrderLimit;
    
    @Column(name = "reorder_point_level")
    private Integer reorderPointLevel;
    
    @Column(name = "current_stock_qty")
    private Integer currentStockQty;
    
    @Column(name = "reserved_inventory_qty")
    private Integer reservedInventoryQty;
    
    @Column(name = "available_for_sale_qty")
    private Integer availableForSaleQty;
    
    @Column(name = "weight_measurement")
    private BigDecimal weightMeasurement;
    
    @Column(name = "dimension_length")
    private BigDecimal dimensionLength;
    
    @Column(name = "dimension_width")
    private BigDecimal dimensionWidth;
    
    @Column(name = "dimension_height")
    private BigDecimal dimensionHeight;
    
    @Column(name = "color_variant")
    private String colorVariant;
    
    @Column(name = "size_specification")
    private String sizeSpecification;
    
    @Column(name = "model_version_number")
    private String modelVersionNumber;
    
    @Column(name = "barcode_upc_ean")
    private String barcodeUpcEan;
    
    @Column(name = "tax_category_code")
    private String taxCategoryCode;
    
    @Column(name = "discount_eligible_flag")
    private Boolean discountEligibleFlag;
    
    @Column(name = "product_status_active")
    private String productStatusActive;
    
    @Column(name = "created_date_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdDateTime;
    
    @Column(name = "last_updated_timestamp")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdatedTimestamp;
    
    @Column(name = "discontinue_date")
    @Temporal(TemporalType.DATE)
    private Date discontinueDate;
    
    @Column(name = "warranty_period_months")
    private Integer warrantyPeriodMonths;
    
    @Column(name = "return_policy_days")
    private Integer returnPolicyDays;
    
    @Column(name = "special_handling_req")
    private String specialHandlingReq;
    
    @Column(name = "seasonal_availability")
    private String seasonalAvailability;
    
    @Column(name = "promotion_eligible")
    private Boolean promotionEligible;
    
    @Column(name = "featured_product_flag")
    private Boolean featuredProductFlag;
    
    public ProductCatalogItem() {}
    
    public Long getProductRecordId() {
        return productRecordId;
    }
    
    public void setProductRecordId(Long productRecordId) {
        this.productRecordId = productRecordId;
    }
    
    public String getProductSkuCode() {
        return productSkuCode;
    }
    
    public void setProductSkuCode(String productSkuCode) {
        this.productSkuCode = productSkuCode;
    }
    
    public String getProductNameDesc() {
        return productNameDesc;
    }
    
    public void setProductNameDesc(String productNameDesc) {
        this.productNameDesc = productNameDesc;
    }
    
    public String getProductDescriptionLong() {
        return productDescriptionLong;
    }
    
    public void setProductDescriptionLong(String productDescriptionLong) {
        this.productDescriptionLong = productDescriptionLong;
    }
    
    public String getCategoryClassification() {
        return categoryClassification;
    }
    
    public void setCategoryClassification(String categoryClassification) {
        this.categoryClassification = categoryClassification;
    }
    
    public String getSubcategoryType() {
        return subcategoryType;
    }
    
    public void setSubcategoryType(String subcategoryType) {
        this.subcategoryType = subcategoryType;
    }
    
    public String getBrandManufacturer() {
        return brandManufacturer;
    }
    
    public void setBrandManufacturer(String brandManufacturer) {
        this.brandManufacturer = brandManufacturer;
    }
    
    public String getSupplierVendorCode() {
        return supplierVendorCode;
    }
    
    public void setSupplierVendorCode(String supplierVendorCode) {
        this.supplierVendorCode = supplierVendorCode;
    }
    
    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }
    
    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }
    
    public BigDecimal getStandardCostPrice() {
        return standardCostPrice;
    }
    
    public void setStandardCostPrice(BigDecimal standardCostPrice) {
        this.standardCostPrice = standardCostPrice;
    }
    
    public BigDecimal getRetailSellingPrice() {
        return retailSellingPrice;
    }
    
    public void setRetailSellingPrice(BigDecimal retailSellingPrice) {
        this.retailSellingPrice = retailSellingPrice;
    }
    
    public BigDecimal getWholesalePriceLevel() {
        return wholesalePriceLevel;
    }
    
    public void setWholesalePriceLevel(BigDecimal wholesalePriceLevel) {
        this.wholesalePriceLevel = wholesalePriceLevel;
    }
    
    public Integer getMinimumOrderQty() {
        return minimumOrderQty;
    }
    
    public void setMinimumOrderQty(Integer minimumOrderQty) {
        this.minimumOrderQty = minimumOrderQty;
    }
    
    public Integer getMaximumOrderLimit() {
        return maximumOrderLimit;
    }
    
    public void setMaximumOrderLimit(Integer maximumOrderLimit) {
        this.maximumOrderLimit = maximumOrderLimit;
    }
    
    public Integer getReorderPointLevel() {
        return reorderPointLevel;
    }
    
    public void setReorderPointLevel(Integer reorderPointLevel) {
        this.reorderPointLevel = reorderPointLevel;
    }
    
    public Integer getCurrentStockQty() {
        return currentStockQty;
    }
    
    public void setCurrentStockQty(Integer currentStockQty) {
        this.currentStockQty = currentStockQty;
    }
    
    public Integer getReservedInventoryQty() {
        return reservedInventoryQty;
    }
    
    public void setReservedInventoryQty(Integer reservedInventoryQty) {
        this.reservedInventoryQty = reservedInventoryQty;
    }
    
    public Integer getAvailableForSaleQty() {
        return availableForSaleQty;
    }
    
    public void setAvailableForSaleQty(Integer availableForSaleQty) {
        this.availableForSaleQty = availableForSaleQty;
    }
    
    public BigDecimal getWeightMeasurement() {
        return weightMeasurement;
    }
    
    public void setWeightMeasurement(BigDecimal weightMeasurement) {
        this.weightMeasurement = weightMeasurement;
    }
    
    public BigDecimal getDimensionLength() {
        return dimensionLength;
    }
    
    public void setDimensionLength(BigDecimal dimensionLength) {
        this.dimensionLength = dimensionLength;
    }
    
    public BigDecimal getDimensionWidth() {
        return dimensionWidth;
    }
    
    public void setDimensionWidth(BigDecimal dimensionWidth) {
        this.dimensionWidth = dimensionWidth;
    }
    
    public BigDecimal getDimensionHeight() {
        return dimensionHeight;
    }
    
    public void setDimensionHeight(BigDecimal dimensionHeight) {
        this.dimensionHeight = dimensionHeight;
    }
    
    public String getColorVariant() {
        return colorVariant;
    }
    
    public void setColorVariant(String colorVariant) {
        this.colorVariant = colorVariant;
    }
    
    public String getSizeSpecification() {
        return sizeSpecification;
    }
    
    public void setSizeSpecification(String sizeSpecification) {
        this.sizeSpecification = sizeSpecification;
    }
    
    public String getModelVersionNumber() {
        return modelVersionNumber;
    }
    
    public void setModelVersionNumber(String modelVersionNumber) {
        this.modelVersionNumber = modelVersionNumber;
    }
    
    public String getBarcodeUpcEan() {
        return barcodeUpcEan;
    }
    
    public void setBarcodeUpcEan(String barcodeUpcEan) {
        this.barcodeUpcEan = barcodeUpcEan;
    }
    
    public String getTaxCategoryCode() {
        return taxCategoryCode;
    }
    
    public void setTaxCategoryCode(String taxCategoryCode) {
        this.taxCategoryCode = taxCategoryCode;
    }
    
    public Boolean getDiscountEligibleFlag() {
        return discountEligibleFlag;
    }
    
    public void setDiscountEligibleFlag(Boolean discountEligibleFlag) {
        this.discountEligibleFlag = discountEligibleFlag;
    }
    
    public String getProductStatusActive() {
        return productStatusActive;
    }
    
    public void setProductStatusActive(String productStatusActive) {
        this.productStatusActive = productStatusActive;
    }
    
    public Date getCreatedDateTime() {
        return createdDateTime;
    }
    
    public void setCreatedDateTime(Date createdDateTime) {
        this.createdDateTime = createdDateTime;
    }
    
    public Date getLastUpdatedTimestamp() {
        return lastUpdatedTimestamp;
    }
    
    public void setLastUpdatedTimestamp(Date lastUpdatedTimestamp) {
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
    }
    
    public Date getDiscontinueDate() {
        return discontinueDate;
    }
    
    public void setDiscontinueDate(Date discontinueDate) {
        this.discontinueDate = discontinueDate;
    }
    
    public Integer getWarrantyPeriodMonths() {
        return warrantyPeriodMonths;
    }
    
    public void setWarrantyPeriodMonths(Integer warrantyPeriodMonths) {
        this.warrantyPeriodMonths = warrantyPeriodMonths;
    }
    
    public Integer getReturnPolicyDays() {
        return returnPolicyDays;
    }
    
    public void setReturnPolicyDays(Integer returnPolicyDays) {
        this.returnPolicyDays = returnPolicyDays;
    }
    
    public String getSpecialHandlingReq() {
        return specialHandlingReq;
    }
    
    public void setSpecialHandlingReq(String specialHandlingReq) {
        this.specialHandlingReq = specialHandlingReq;
    }
    
    public String getSeasonalAvailability() {
        return seasonalAvailability;
    }
    
    public void setSeasonalAvailability(String seasonalAvailability) {
        this.seasonalAvailability = seasonalAvailability;
    }
    
    public Boolean getPromotionEligible() {
        return promotionEligible;
    }
    
    public void setPromotionEligible(Boolean promotionEligible) {
        this.promotionEligible = promotionEligible;
    }
    
    public Boolean getFeaturedProductFlag() {
        return featuredProductFlag;
    }
    
    public void setFeaturedProductFlag(Boolean featuredProductFlag) {
        this.featuredProductFlag = featuredProductFlag;
    }
}