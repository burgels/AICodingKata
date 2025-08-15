package com.enterprise.sales.service;

import com.enterprise.sales.model.SalesDataEntity;
import com.enterprise.sales.repository.SalesDataRepository;
import com.enterprise.sales.util.DateUtilHelper;
import com.enterprise.sales.helper.CalculationHelperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class DataProcessorService {
    
    @Autowired
    private SalesDataRepository salesDataRepository;
    
    @Autowired
    private DateUtilHelper dateUtilHelper;
    
    @Autowired
    private CalculationHelperUtil calculationHelperUtil;
    
    @Autowired
    private ReportGenerationManager reportManager;
    
    @Transactional
    public List<SalesDataEntity> processMonthlyData(String monthCode, String yearVal) {
        Date startDateForMonth = dateUtilHelper.getStartDateForMonth(monthCode, yearVal);
        Date endDateForMonth = dateUtilHelper.getEndDateForMonth(monthCode, yearVal);
        
        List<SalesDataEntity> rawDataList = salesDataRepository.findBySalesDateBetween(startDateForMonth, endDateForMonth);
        
        for (SalesDataEntity dataItem : rawDataList) {
            processIndividualRecord(dataItem);
        }
        
        return rawDataList;
    }
    
    @Transactional
    public void processIndividualRecord(SalesDataEntity record) {
        if (record == null) {
            return;
        }
        
        BigDecimal calculatedTotal = calculationHelperUtil.calculateTotalWithTax(
            record.getUnitAmt(), 
            record.getQtyVal(), 
            record.getDiscountPct(), 
            record.getTaxAmt()
        );
        
        record.setTotalVal(calculatedTotal);
        record.setModifiedTimestamp(new Date());
        
        salesDataRepository.save(record);
    }
    
    public BigDecimal getTotalSalesForPeriod(Date startDate, Date endDate) {
        List<SalesDataEntity> salesData = salesDataRepository.findBySalesDateBetween(startDate, endDate);
        BigDecimal total = BigDecimal.ZERO;
        
        for (SalesDataEntity sale : salesData) {
            if (sale.getTotalVal() != null) {
                total = total.add(sale.getTotalVal());
            }
        }
        
        return total;
    }
    
    public List<SalesDataEntity> getFilteredSalesData(String regionCode, String statusCode, Date fromDate, Date toDate) {
        if (regionCode != null && !regionCode.isEmpty() && statusCode != null && !statusCode.isEmpty()) {
            return salesDataRepository.findByRegionCodeAndStatusCodeAndSalesDateBetween(regionCode, statusCode, fromDate, toDate);
        } else if (regionCode != null && !regionCode.isEmpty()) {
            return salesDataRepository.findByRegionCodeAndSalesDateBetween(regionCode, fromDate, toDate);
        } else if (statusCode != null && !statusCode.isEmpty()) {
            return salesDataRepository.findByStatusCodeAndSalesDateBetween(statusCode, fromDate, toDate);
        } else {
            return salesDataRepository.findBySalesDateBetween(fromDate, toDate);
        }
    }
    
    @Deprecated
    public void oldProcessingMethod(String data) {
    }
    
    @Deprecated
    public List<SalesDataEntity> legacyDataRetrieval(String param1, String param2) {
        return null;
    }
    
    public void validateDataIntegrity() {
        List<SalesDataEntity> allSales = salesDataRepository.findAll();
        for (SalesDataEntity sale : allSales) {
            if (sale.getTotalVal() == null || sale.getTotalVal().compareTo(BigDecimal.ZERO) < 0) {
                processIndividualRecord(sale);
            }
        }
    }
}