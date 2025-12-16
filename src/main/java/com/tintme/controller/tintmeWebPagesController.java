package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import javax.servlet.http.HttpSession;

@Controller
public class tintmeWebPagesController extends tintmeBaseController {

    @GetMapping("/vulnerability")
    public String vulnerabilityPage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-vulnerability";
    }

    @GetMapping("/creative-studio")
    public String creativeStudioPage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-creative-studio";
    }

    @GetMapping("/kindness")
    public String kindnessPage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-kindness-wall";
    }
    
    @GetMapping("/kindness-wall")
    public String kindnessWallPage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-kindness-wall";
    }

    @GetMapping("/challenges")
    public String challengesPage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-challenges";
    }

    @GetMapping("/color-profile")
    public String colorProfilePage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-color-profile";
    }

    @GetMapping("/leaderboard")
    public String leaderboardPage(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        addUserDataToModel((tintmeUserApp) userObj, model);
        return "tintme-leaderboard";
    }
}