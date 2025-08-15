package com.enterprise.sales.manager;

import com.enterprise.sales.model.SalesDataEntity;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Deprecated
@Component
public class LegacyDataManager {
    
    @Deprecated
    public void processOldData(String dataType) {
    }
    
    @Deprecated
    public List<SalesDataEntity> retrieveLegacyData(String param1, String param2, Date date) {
        return null;
    }
    
    @Deprecated
    public void migrateOldRecords() {
    }
    
    @Deprecated
    public String generateOldReport(String type, String format) {
        return "";
    }
    
    @Deprecated
    public void cleanupLegacyData() {
    }
}