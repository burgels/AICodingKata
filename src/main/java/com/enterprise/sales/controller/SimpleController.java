package com.enterprise.sales.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;

@Controller
public class SimpleController {
    
    @RequestMapping(value = "/simple", method = RequestMethod.GET)
    public String home() {
        return "redirect:/main";
    }
    
    @RequestMapping(value = "/main", method = RequestMethod.GET)
    public String mainPage(Model model) {
        model.addAttribute("currentTime", new Date());
        model.addAttribute("pageTitle", "Legacy Sales System");
        return "main-dashboard";
    }
    
    @RequestMapping(value = "/test", method = RequestMethod.GET)
    @ResponseBody
    public String test() {
        return "Hello from Legacy Sales System! Server is working correctly.";
    }
    
    @RequestMapping(value = "/sales/view", method = RequestMethod.GET)
    public String viewSales(Model model) {
        model.addAttribute("salesDataList", new java.util.ArrayList<>());
        model.addAttribute("totalRecords", 0);
        return "sales-data-view";
    }
    
    @RequestMapping(value = "/reports/monthly", method = RequestMethod.GET)
    public String monthlyReports(Model model) {
        model.addAttribute("reportTitle", "Monthly Sales Report Generator");
        return "monthly-report-form";
    }
    
    @RequestMapping(value = "/invoice/simple-create", method = RequestMethod.GET)
    public String createInvoice(Model model) {
        model.addAttribute("pageTitle", "Invoice Generation System");
        model.addAttribute("request", new com.enterprise.sales.dto.InvoiceGenerationRequest());
        return "invoice-creation-form";
    }
}