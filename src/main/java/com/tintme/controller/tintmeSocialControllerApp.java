package com.tintme.controller;

import com.tintme.model.*;
import com.tintme.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/social")
public class tintmeSocialControllerApp {
    
    @Autowired
    private tintmeSocialPostRepositoryApp postRepository;
    
    @Autowired
    private tintmeSocialCommentRepositoryApp commentRepository;
    
    @Autowired
    private tintmeSocialLikeRepositoryApp likeRepository;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    @GetMapping("")
    public String social(Model model, HttpSession session) {
        // Ottieni tutti i post ordinati per data
        List<tintmeSocialPostApp> posts = postRepository.findAllByOrderByCreatedAtDesc();
        
        // Prepara dati per il template
        List<Map<String, Object>> postsData = new ArrayList<>();
        
        for (tintmeSocialPostApp post : posts) {
            Map<String, Object> postData = new HashMap<>();
            postData.put("id", post.getId());
            postData.put("username", post.getUser().getUsername());
            postData.put("description", post.getDescription());
            postData.put("musicTrack", post.getMusicTrack());
            postData.put("gradient", post.getGradient() != null ? post.getGradient() : 0);
            postData.put("likesCount", post.getLikesCount());
            postData.put("commentsCount", post.getCommentsCount());
            postData.put("sharesCount", post.getSharesCount());
            postData.put("mediaUrl", post.getMediaUrl() != null ? post.getMediaUrl() : "");
            
            // Check se l'utente ha messo like
            Object userObj = session.getAttribute("user");
            boolean liked = false;
            if (userObj != null) {
                tintmeUserApp currentUser = (tintmeUserApp) userObj;
                liked = likeRepository.existsByPostAndUser(post, currentUser);
            }
            postData.put("liked", liked);
            
            postsData.add(postData);
        }
        
        model.addAttribute("posts", postsData);
        return "tintme-social";
    }
    
    @PostMapping("/like/{postId}")
    @ResponseBody
    public ResponseEntity<?> toggleLike(@PathVariable Long postId, HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Non autenticato"));
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        Optional<tintmeSocialPostApp> postOpt = postRepository.findById(postId);
        
        if (!postOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        tintmeSocialPostApp post = postOpt.get();
        Optional<tintmeSocialLikeApp> existingLike = likeRepository.findByPostAndUser(post, currentUser);
        
        boolean liked;
        if (existingLike.isPresent()) {
            // Rimuovi like
            likeRepository.delete(existingLike.get());
            post.decrementLikes();
            liked = false;
        } else {
            // Aggiungi like
            tintmeSocialLikeApp like = new tintmeSocialLikeApp();
            like.setPost(post);
            like.setUser(currentUser);
            likeRepository.save(like);
            post.incrementLikes();
            liked = true;
        }
        
        postRepository.save(post);
        
        return ResponseEntity.ok(Map.of(
            "liked", liked,
            "likesCount", post.getLikesCount()
        ));
    }
    
    @GetMapping("/comments/{postId}")
    @ResponseBody
    public ResponseEntity<?> getComments(@PathVariable Long postId) {
        Optional<tintmeSocialPostApp> postOpt = postRepository.findById(postId);
        
        if (!postOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        List<tintmeSocialCommentApp> comments = commentRepository.findByPostOrderByCreatedAtDesc(postOpt.get());
        
        List<Map<String, Object>> commentsData = comments.stream().map(comment -> {
            Map<String, Object> data = new HashMap<>();
            data.put("id", comment.getId());
            data.put("username", comment.getUser().getUsername());
            data.put("text", comment.getText());
            data.put("createdAt", comment.getCreatedAt().toString());
            return data;
        }).collect(Collectors.toList());
        
        return ResponseEntity.ok(commentsData);
    }
    
    @PostMapping("/comment/{postId}")
    @ResponseBody
    public ResponseEntity<?> addComment(@PathVariable Long postId, 
                                       @RequestParam String text,
                                       HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Non autenticato"));
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        Optional<tintmeSocialPostApp> postOpt = postRepository.findById(postId);
        
        if (!postOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        tintmeSocialPostApp post = postOpt.get();
        
        tintmeSocialCommentApp comment = new tintmeSocialCommentApp();
        comment.setPost(post);
        comment.setUser(currentUser);
        comment.setText(text);
        
        commentRepository.save(comment);
        post.incrementComments();
        postRepository.save(post);
        
        Map<String, Object> commentData = new HashMap<>();
        commentData.put("id", comment.getId());
        commentData.put("username", comment.getUser().getUsername());
        commentData.put("text", comment.getText());
        commentData.put("createdAt", comment.getCreatedAt().toString());
        
        return ResponseEntity.ok(commentData);
    }
    
    @PostMapping("/share/{postId}")
    @ResponseBody
    public ResponseEntity<?> sharePost(@PathVariable Long postId, HttpSession session) {
        Optional<tintmeSocialPostApp> postOpt = postRepository.findById(postId);
        
        if (!postOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        tintmeSocialPostApp post = postOpt.get();
        post.incrementShares();
        postRepository.save(post);
        
        return ResponseEntity.ok(Map.of(
            "sharesCount", post.getSharesCount(),
            "message", "Post condiviso!"
        ));
    }
    
    @GetMapping("/profile")
    public String viewProfile(Model model, HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        
        // Ottieni post dell'utente
        List<tintmeSocialPostApp> userPosts = postRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .filter(post -> post.getUser().getId().equals(currentUser.getId()))
            .collect(Collectors.toList());
        
        // Prepara dati per il template
        List<Map<String, Object>> postsData = new ArrayList<>();
        for (tintmeSocialPostApp post : userPosts) {
            Map<String, Object> postData = new HashMap<>();
            postData.put("id", post.getId());
            postData.put("likesCount", post.getLikesCount());
            postData.put("commentsCount", post.getCommentsCount());
            postsData.add(postData);
        }
        
        // Calcola like totali
        int totalLikes = userPosts.stream()
            .mapToInt(tintmeSocialPostApp::getLikesCount)
            .sum();
        
        model.addAttribute("user", currentUser);
        model.addAttribute("posts", postsData);
        model.addAttribute("followingCount", 0);
        model.addAttribute("followersCount", 0);
        model.addAttribute("likesCount", totalLikes);
        model.addAttribute("isOwnProfile", true);
        
        return "tintme-social-profile";
    }
    
    @GetMapping("/create")
    public String createPage(HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        return "tintme-social-create";
    }
    
    @PostMapping("/create")
    @ResponseBody
    public ResponseEntity<?> createPost(@RequestBody Map<String, Object> postData, HttpSession session) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Non autenticato"));
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        
        String description = (String) postData.get("description");
        Integer gradient = (Integer) postData.get("gradient");
        String musicTrack = (String) postData.get("musicTrack");
        
        if (description == null || description.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Descrizione obbligatoria"));
        }
        
        tintmeSocialPostApp post = new tintmeSocialPostApp();
        post.setUser(currentUser);
        post.setDescription(description);
        post.setGradient(gradient != null ? gradient : 0);
        post.setMusicTrack(musicTrack);
        
        // Estrai hashtag dalla descrizione
        Set<String> hashtags = new HashSet<>();
        String[] words = description.split("\\s+");
        for (String word : words) {
            if (word.startsWith("#")) {
                hashtags.add(word);
            }
        }
        post.setHashtags(hashtags);
        
        postRepository.save(post);
        
        return ResponseEntity.ok(Map.of(
            "success", true,
            "postId", post.getId()
        ));
    }
}
