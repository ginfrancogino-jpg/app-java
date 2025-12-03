package com.tintme.service;

import com.tintme.model.tintmePost;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmePostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class tintmeSocialService {
    
    @Autowired
    private tintmePostRepository postRepository;
    
    @Autowired
    private tintmeExperienceService experienceService;
    
    /**
     * Crea un nuovo post
     */
    public tintmePost createPost(tintmeUserApp user, String content, String mediaPath, String mediaType) {
        tintmePost post = new tintmePost(user, content);
        post.setMediaPath(mediaPath);
        post.setMediaType(mediaType);
        tintmePost savedPost = postRepository.save(post);
        
        // 🎮 Assegna XP per il post pubblicato
        experienceService.rewardPost(user.getUsername());
        
        return savedPost;
    }
    
    /**
     * Ottieni tutti i post ordinati per data
     */
    public List<tintmePost> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }
    
    /**
     * Ottieni i post di un utente specifico
     */
    public List<tintmePost> getUserPosts(tintmeUserApp user) {
        return postRepository.findByUserOrderByCreatedAtDesc(user);
    }
    
    /**
     * Aggiungi un like a un post
     */
    public boolean likePost(Long postId, String username) {
        Optional<tintmePost> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            tintmePost post = postOpt.get();
            post.addLike(username);
            postRepository.save(post);
            
            // 🎮 Assegna XP al creatore del post per il like ricevuto
            experienceService.rewardLikeReceived(post.getUser().getUsername());
            
            return true;
        }
        return false;
    }
    
    /**
     * Rimuovi un like da un post
     */
    public boolean unlikePost(Long postId, String username) {
        Optional<tintmePost> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            tintmePost post = postOpt.get();
            post.removeLike(username);
            postRepository.save(post);
            return true;
        }
        return false;
    }
    
    /**
     * Aggiungi un commento a un post
     */
    public boolean addComment(Long postId, String username, String comment) {
        Optional<tintmePost> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            tintmePost post = postOpt.get();
            post.addComment(username + ": " + comment);
            postRepository.save(post);
            
            // 🎮 Assegna XP al creatore del post per il commento ricevuto
            experienceService.rewardCommentReceived(post.getUser().getUsername());
            
            return true;
        }
        return false;
    }
    
    /**
     * Elimina un post
     */
    public boolean deletePost(Long postId, tintmeUserApp user) {
        Optional<tintmePost> postOpt = postRepository.findById(postId);
        if (postOpt.isPresent()) {
            tintmePost post = postOpt.get();
            // Verifica che l'utente sia il proprietario del post
            if (post.getUser().getId().equals(user.getId())) {
                postRepository.delete(post);
                return true;
            }
        }
        return false;
    }
}
