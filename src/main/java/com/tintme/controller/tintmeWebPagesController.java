package com.tintme.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import javax.servlet.http.HttpSession;

@Controller
public class tintmeWebPagesController {

    @GetMapping("/vulnerability")
    public String vulnerabilityPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-vulnerability";
    }

    @GetMapping("/creative-studio")
    public String creativeStudioPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-creative-studio";
    }

    @GetMapping("/kindness")
    public String kindnessPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-kindness-wall";
    }
    
    @GetMapping("/kindness-wall")
    public String kindnessWallPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-kindness-wall";
    }

    @GetMapping("/challenges")
    public String challengesPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-challenges";
    }

    @GetMapping("/color-profile")
    public String colorProfilePage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-color-profile";
    }
    
    @GetMapping("/leaderboard")
    public String leaderboardPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-leaderboard";
    }
}
