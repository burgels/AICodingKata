package com.enterprise.sales.controller;

import com.enterprise.sales.model.InvoiceItemData;
import com.enterprise.sales.service.InvoiceProcessingService;
import com.enterprise.sales.dto.InvoiceGenerationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/invoice")
public class InvoiceManagementController {
    
    @Autowired
    private InvoiceProcessingService invoiceService;
    
    @RequestMapping(value = "/create", method = RequestMethod.GET)
    public String showInvoiceCreationForm(Model model) {
        model.addAttribute("pageTitle", "Invoice Generation System");
        model.addAttribute("request", new InvoiceGenerationRequest());
        return "invoice-creation-form";
    }
    
    @RequestMapping(value = "/generate", method = RequestMethod.POST)
    public String processInvoiceGeneration(@ModelAttribute InvoiceGenerationRequest request,
                                           Model model,
                                           HttpServletRequest httpRequest) {
        
        try {
            // Simple validation
            if (request.getCustomerCode() == null || request.getCustomerCode().trim().isEmpty()) {
                throw new RuntimeException("Customer code is required");
            }
            
            String invoiceNumber = invoiceService.generateInvoiceFromRequest(request);
            model.addAttribute("invoiceNumber", invoiceNumber);
            model.addAttribute("successMessage", "Invoice " + invoiceNumber + " generated successfully");
            model.addAttribute("request", request);
            return "invoice-generation-result";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error generating invoice: " + e.getMessage());
            model.addAttribute("request", request);
            return "invoice-creation-form";
        }
    }
    
    @RequestMapping(value = "/view/{invoiceNumber}", method = RequestMethod.GET)
    public String viewInvoice(@PathVariable String invoiceNumber,
                              Model model) {
        
        model.addAttribute("errorMessage", "Invoice viewing temporarily disabled - database not configured");
        return "error-page";
    }
    
    @RequestMapping(value = "/update-item", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<String> updateInvoiceItem(@RequestParam Long itemId,
                                                     @RequestParam Integer newQuantity) {
        
        return ResponseEntity.badRequest().body("Update temporarily disabled - database not configured");
    }
    
    @RequestMapping(value = "/recalculate-all", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<String> recalculateAllInvoices() {
        return ResponseEntity.badRequest().body("Recalculation temporarily disabled - database not configured");
    }
    
    @RequestMapping(value = "/pending", method = RequestMethod.GET)
    public String viewPendingInvoiceItems(Model model) {
        try {
            List<InvoiceItemData> pendingItems = invoiceService.getPendingInvoiceItems();
            model.addAttribute("pendingItems", pendingItems);
            model.addAttribute("pendingCount", pendingItems.size());
            model.addAttribute("pageTitle", "Pending Invoice Items");
        } catch (Exception e) {
            model.addAttribute("pendingItems", new java.util.ArrayList<>());
            model.addAttribute("pendingCount", 0);
            model.addAttribute("errorMessage", "Error loading pending items: " + e.getMessage());
        }
        
        return "pending-invoice-items";
    }
    
    @Deprecated
    @RequestMapping(value = "/legacy-invoice", method = RequestMethod.GET)
    public String legacyInvoiceMethod(Model model) {
        return "legacy-invoice";
    }
    
    @Deprecated
    @RequestMapping(value = "/old-generation", method = RequestMethod.POST)
    public String oldGenerationMethod() {
        return "old-invoice";
    }
}