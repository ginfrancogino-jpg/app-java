package com.tintme.controller;

import com.tintme.model.tintmeWidgetApp;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeWidgetRepositoryApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import javax.servlet.http.HttpSession;
import java.util.Optional;

@Controller
public class tintmeMainControllerApp extends tintmeBaseController {

    @Autowired
    private tintmeWidgetRepositoryApp widgetRepository;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        model.addAttribute("widgets", widgetRepository.findAll());
        return "tintme-index";
    }
    
    @GetMapping("/chat")
    public String chat(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-chat";
    }

    @GetMapping("/credits")
    public String credits(Model model) {
        model.addAttribute("programmers", new String[]{"Gabriele Caselli", "Andrea Fecondi"});
        model.addAttribute("designer", "Tommaso Ciappi");
        return "tintme-credits";
    }

    @GetMapping("/widgets/{id}")
    public String widgetDetail(@PathVariable Long id, Model model, HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        Optional<tintmeWidgetApp> widget = widgetRepository.findById(id);
        if (widget.isPresent()) {
            model.addAttribute("widget", widget.get());
            return "tintme-widget-detail";
        }
        return "redirect:/";
    }
    
    @GetMapping("/private")
    public String privateChat(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        // Ottieni utente loggato
        if (userObj != null) {
            com.tintme.model.tintmeUserApp user = (com.tintme.model.tintmeUserApp) userObj;
            String inviteLink = "https://tintme.app/invite/" + user.getInviteCode();
            model.addAttribute("inviteLink", inviteLink);
            model.addAttribute("username", user.getUsername());
        }
        return "tintme-private-clean";
    }
    
    @GetMapping("/creative")
    public String creativeStudio(Model model, HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-creative-studio";
    }
    
    // Endpoint per accettare invito
    @GetMapping("/invite/{code}")
    public String acceptInvite(@PathVariable String code, HttpSession session, Model model) {
        Optional<tintmeUserApp> inviter = userRepository.findByInviteCode(code);
        if (inviter.isPresent()) {
            model.addAttribute("inviterUsername", inviter.get().getUsername());
            model.addAttribute("message", "Sei stato invitato da " + inviter.get().getUsername() + "!");
            // Qui puoi aggiungere logica per connettere gli utenti
        } else {
            model.addAttribute("message", "Codice invito non valido");
        }
        return "redirect:/private";
    }
}