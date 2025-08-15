package com.enterprise.sales.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {
    
    @RequestMapping(value = "/testapi", method = RequestMethod.GET)
    @ResponseBody
    public String test() {
        return "Hello from Spring! The web layer is working.";
    }
    
    @RequestMapping(value = "/testview", method = RequestMethod.GET)
    public String testView(Model model) {
        model.addAttribute("message", "Test page is working");
        return "test-page";
    }
}