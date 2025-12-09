package com.tintme.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class tintmeWebPagesController {

    @GetMapping("/vulnerability")
    public String vulnerabilityPage() {
        return "tintme-vulnerability";
    }

    @GetMapping("/creative-studio")
    public String creativeStudioPage() {
        return "tintme-creative-studio";
    }

    @GetMapping("/kindness")
    public String kindnessPage() {
        return "tintme-kindness-wall";
    }
    
    @GetMapping("/kindness-wall")
    public String kindnessWallPage() {
        return "tintme-kindness-wall";
    }

    @GetMapping("/challenges")
    public String challengesPage() {
        return "tintme-challenges";
    }

    @GetMapping("/color-profile")
    public String colorProfilePage() {
        return "tintme-color-profile";
    }
    
    @GetMapping("/leaderboard")
    public String leaderboardPage() {
        return "tintme-leaderboard";
    }
}
