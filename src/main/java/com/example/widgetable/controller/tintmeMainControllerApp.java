package com.example.widgetable.controller;

import com.example.widgetable.model.tintmeWidgetApp;
import com.example.widgetable.repository.tintmeWidgetRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import javax.servlet.http.HttpSession;
import java.util.Optional;

@Controller
public class tintmeMainControllerApp {

    @Autowired
    private tintmeWidgetRepositoryApp widgetRepository;

    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("widgets", widgetRepository.findAll());
        return "tintme-index";
    }

    @GetMapping("/credits")
    public String credits(Model model) {
        model.addAttribute("credits", new String[]{"Gabriele Caselli", "Andrea Fecondi"});
        return "tintme-credits";
    }

    @GetMapping("/widgets/{id}")
    public String widgetDetail(@PathVariable Long id, Model model) {
        Optional<tintmeWidgetApp> widget = widgetRepository.findById(id);
        if (widget.isPresent()) {
            model.addAttribute("widget", widget.get());
            return "tintme-widget-detail";
        }
        return "redirect:/";
    }
}