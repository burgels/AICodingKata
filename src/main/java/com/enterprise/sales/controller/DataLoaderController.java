package com.enterprise.sales.controller;

import com.enterprise.sales.util.SampleDataLoader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin")
public class DataLoaderController {
    
    @Autowired
    private SampleDataLoader sampleDataLoader;
    
    @RequestMapping(value = "/load-sample-data", method = RequestMethod.GET)
    @ResponseBody
    public String loadSampleData() {
        try {
            sampleDataLoader.loadSampleData();
            return "Sample data loaded successfully! You can now view sales data and generate reports.";
        } catch (Exception e) {
            return "Error loading sample data: " + e.getMessage();
        }
    }
    
    
    @RequestMapping(value = "/data-tools", method = RequestMethod.GET)
    public String showDataTools(Model model) {
        model.addAttribute("pageTitle", "Data Management Tools");
        return "data-tools";
    }
}