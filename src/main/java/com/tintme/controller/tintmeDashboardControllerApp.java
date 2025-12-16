package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import javax.servlet.http.HttpSession;

@Controller
public class tintmeDashboardControllerApp extends tintmeBaseController {

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        
        tintmeUserApp user = (tintmeUserApp) userObj;
        addUserDataToModel(user, model);
        
        return "tintme-dashboard";
    }
}
