package com.tintme.controller;

import com.tintme.model.tintmePrivateMessage;
import com.tintme.service.tintmePrivateChatService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.UUID;

@Controller
public class tintmePrivateChatController {

    private final tintmePrivateChatService privateChatService;

    public tintmePrivateChatController(tintmePrivateChatService privateChatService) {
        this.privateChatService = privateChatService;
    }

    @GetMapping("/invite")
    public String invitePage(javax.servlet.http.HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "tintme-invite";
    }

    @PostMapping("/invite")
    public String createInvite(Model model, javax.servlet.http.HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        String roomId = UUID.randomUUID().toString();
        String link = "http://localhost:8080/private/" + roomId;
        model.addAttribute("inviteLink", link);
        model.addAttribute("roomId", roomId);
        return "tintme-invite";
    }

    @GetMapping("/private/{roomId}")
    public String privateRoom(@PathVariable String roomId, Model model, javax.servlet.http.HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("roomId", roomId);
        return "tintme-private";
    }

    @MessageMapping("/private/{roomId}/send")
    public void sendPrivate(@DestinationVariable String roomId, tintmePrivateMessage message) {
        privateChatService.sendMessage(roomId, message.getSender(), message.getReceiver(), message.getContent());
    }
}
