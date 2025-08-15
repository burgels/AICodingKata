package com.enterprise.sales.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {
    
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String home() {
        return "redirect:/data/main";
    }
    
    @RequestMapping(value = "/health", method = RequestMethod.GET)
    public String healthCheck() {
        return "main-dashboard";
    }
}