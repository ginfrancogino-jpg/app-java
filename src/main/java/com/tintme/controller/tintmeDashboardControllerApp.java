package com.tintme.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class tintmeDashboardControllerApp {

    @GetMapping("/dashboard")
    public String showDashboard() {
        return "tintme-dashboard";
    }
}
