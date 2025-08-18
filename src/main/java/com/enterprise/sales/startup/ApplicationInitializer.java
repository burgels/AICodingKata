package com.enterprise.sales.startup;

import com.enterprise.sales.util.SampleDataLoader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

@Component
public class ApplicationInitializer implements ApplicationListener<ContextRefreshedEvent> {
    
    @Autowired
    private SampleDataLoader sampleDataLoader;
    
    private boolean initialized = false;
    
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (!initialized) {
            System.out.println("Initializing application with sample data...");
            try {
                sampleDataLoader.loadSampleData();
                System.out.println("Sample data loaded successfully on startup!");
                initialized = true;
            } catch (Exception e) {
                System.err.println("Error loading sample data on startup: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}