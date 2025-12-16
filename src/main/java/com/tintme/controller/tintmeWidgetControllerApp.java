package com.tintme.controller;

import com.tintme.model.tintmeWidgetApp;
import com.tintme.service.tintmeWidgetServiceApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class tintmeWidgetControllerApp {

    @Autowired
    private tintmeWidgetServiceApp widgetService;

    @GetMapping("/widgets")
    public String getAllWidgets(Model model, javax.servlet.http.HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        List<tintmeWidgetApp> widgets = widgetService.getAllWidgets();
        model.addAttribute("widgets", widgets);
        return "tintme-widgets"; // Assuming there is a widgets.html template
    }

    @PostMapping("/widgets")
    public String createWidget(@RequestParam String name, @RequestParam String description) {
        widgetService.createWidget(new tintmeWidgetApp(name, description));
        return "redirect:/widgets";
    }
}