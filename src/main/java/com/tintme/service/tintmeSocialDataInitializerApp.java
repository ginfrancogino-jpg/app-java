package com.tintme.service;

import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeSocialPostApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.repository.tintmeSocialPostRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;

@Service
public class tintmeSocialDataInitializerApp {

    @Autowired
    private tintmeSocialPostRepositoryApp postRepository;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    @PostConstruct
    public void initSampleData() {
        try {
            // Crea utenti di esempio se non esistono
            tintmeUserApp user1 = createOrGetUser("creative_soul", "creative@tintme.com", "Creative Soul");
            tintmeUserApp user2 = createOrGetUser("color_master", "colormaster@tintme.com", "Color Master");
            tintmeUserApp user3 = createOrGetUser("design_wizard", "wizard@tintme.com", "Design Wizard");
            tintmeUserApp user4 = createOrGetUser("art_lover", "art@tintme.com", "Art Lover");
            
            // Crea post di esempio solo se non ne esistono già
            if (postRepository.count() == 0) {
                tintmeSocialPostApp post1 = new tintmeSocialPostApp();
                post1.setUser(user1);
                post1.setDescription("Nuova creazione! Che ne pensate di questo mix di colori? 🎨✨");
                post1.setHashtags(new HashSet<>(Arrays.asList("#arte", "#colori", "#creatività")));
                post1.setGradient(0);
                post1.setLikesCount(2847);
                post1.setCommentsCount(156);
                post1.setSharesCount(89);
                post1.setViewsCount(15420);
                postRepository.save(post1);
                
                tintmeSocialPostApp post2 = new tintmeSocialPostApp();
                post2.setUser(user2);
                post2.setDescription("Ispirazione del giorno 💙🧡 I colori dell'oceano al tramonto");
                post2.setHashtags(new HashSet<>(Arrays.asList("#ispirazione", "#design", "#natura")));
                post2.setGradient(1);
                post2.setMusicTrack("Chill Vibes - Lofi Beats");
                post2.setLikesCount(3921);
                post2.setCommentsCount(234);
                post2.setSharesCount(156);
                post2.setViewsCount(28930);
                postRepository.save(post2);
                
                tintmeSocialPostApp post3 = new tintmeSocialPostApp();
                post3.setUser(user3);
                post3.setDescription("Esperimento con gradienti futuristici 🚀 Cosa preferite?");
                post3.setHashtags(new HashSet<>(Arrays.asList("#futuristic", "#gradienti", "#tech")));
                post3.setGradient(2);
                post3.setLikesCount(1856);
                post3.setCommentsCount(92);
                post3.setSharesCount(45);
                post3.setViewsCount(11240);
                postRepository.save(post3);
                
                tintmeSocialPostApp post4 = new tintmeSocialPostApp();
                post4.setUser(user4);
                post4.setDescription("Palette minimalista per il vostro prossimo progetto ✏️");
                post4.setHashtags(new HashSet<>(Arrays.asList("#minimal", "#palette", "#design")));
                post4.setGradient(3);
                post4.setMusicTrack("Creative Flow - Ambient");
                post4.setLikesCount(4102);
                post4.setCommentsCount(189);
                post4.setSharesCount(203);
                post4.setViewsCount(32150);
                postRepository.save(post4);
                
                tintmeSocialPostApp post5 = new tintmeSocialPostApp();
                post5.setUser(user1);
                post5.setDescription("Tutorial in arrivo! Stay tuned 🎬💫");
                post5.setHashtags(new HashSet<>(Arrays.asList("#tutorial", "#tips", "#learn")));
                post5.setGradient(4);
                post5.setMusicTrack("Original Audio - TINTME");
                post5.setLikesCount(5234);
                post5.setCommentsCount(412);
                post5.setSharesCount(289);
                post5.setViewsCount(45680);
                postRepository.save(post5);
                
                System.out.println("✅ Sample social posts created successfully!");
            } else {
                System.out.println("ℹ️ Social posts already exist, skipping initialization");
            }
        } catch (Exception e) {
            System.err.println("❌ Error initializing social data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private tintmeUserApp createOrGetUser(String username, String email, String fullName) {
        Optional<tintmeUserApp> existingUser = userRepository.findByUsername(username);
        if (existingUser.isPresent()) {
            return existingUser.get();
        }
        
        tintmeUserApp user = new tintmeUserApp();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword("password123"); // In produzione usare BCrypt
        user.setBio(fullName); // Usiamo bio per memorizzare il nome completo
        return userRepository.save(user);
    }
}
