package com.example.widgetable.controller;

import com.example.widgetable.model.Widget;
import com.example.widgetable.service.WidgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class WidgetController {

    @Autowired
    private WidgetService widgetService;

    @GetMapping("/widgets")
    public String getAllWidgets(Model model) {
        List<Widget> widgets = widgetService.getAllWidgets();
        model.addAttribute("widgets", widgets);
        return "widgets"; // Assuming there is a widgets.html template
    }

    @PostMapping("/widgets")
    public String createWidget(@RequestParam String name, @RequestParam String description) {
        widgetService.createWidget(new Widget(name, description));
        return "redirect:/widgets";
    }
}