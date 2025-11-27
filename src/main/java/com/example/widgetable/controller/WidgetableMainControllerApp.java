package com.example.widgetable.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WidgetableMainControllerApp {

    @GetMapping("/")
    public String index(Model model) {
        return "widgetable-index";
    }

    @GetMapping("/credits")
    public String credits(Model model) {
        model.addAttribute("credits", new String[]{"Gabriele Caselli", "Andrea Fecondi"});
        return "widgetable-credits";
    }
}