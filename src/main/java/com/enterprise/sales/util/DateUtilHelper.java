package com.enterprise.sales.util;

import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.Date;

@Component
public class DateUtilHelper {
    
    public Date getStartDateForMonth(String monthCode, String yearVal) {
        Calendar cal = Calendar.getInstance();
        int month = Integer.parseInt(monthCode) - 1;
        int year = Integer.parseInt(yearVal);
        
        cal.set(year, month, 1, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }
    
    public Date getEndDateForMonth(String monthCode, String yearVal) {
        Calendar cal = Calendar.getInstance();
        int month = Integer.parseInt(monthCode) - 1;
        int year = Integer.parseInt(yearVal);
        
        cal.set(year, month, 1);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        return cal.getTime();
    }
    
    public String formatDateForDisplay(Date date) {
        if (date == null) return "";
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return String.format("%02d/%02d/%04d", 
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH),
            cal.get(Calendar.YEAR));
    }
    
    public Date getCurrentTimestamp() {
        return new Date();
    }
    
    @Deprecated
    public String oldDateFormatter(Date date) {
        return "";
    }
    
    @Deprecated
    public Date legacyDateMethod(String input) {
        return null;
    }
}