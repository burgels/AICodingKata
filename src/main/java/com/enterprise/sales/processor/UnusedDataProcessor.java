package com.enterprise.sales.processor;

import com.enterprise.sales.model.SalesDataEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Component
public class UnusedDataProcessor {
    
    @Deprecated
    public void oldProcessingLogic(List<SalesDataEntity> data) {
    }
    
    @Deprecated
    public Map<String, Object> processLegacyFormat(String input) {
        return null;
    }
    
    @Deprecated
    public BigDecimal calculateOldWay(BigDecimal a, BigDecimal b, String operation) {
        return BigDecimal.ZERO;
    }
    
    @Deprecated
    public void validateOldData(SalesDataEntity entity) {
    }
    
    @Deprecated
    public String transformLegacyData(String oldFormat) {
        return "";
    }
    
    public void someUnusedMethod() {
    }
    
    public String anotherUnusedMethod(String param) {
        return "";
    }
    
    public void yetAnotherUnusedMethod(int count, boolean flag) {
    }
}