package com.tintme.service;

import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeUserProfile;
import com.tintme.repository.tintmeUserProfileRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class tintmeProfileService {

    @Autowired
    private tintmeUserProfileRepositoryApp profileRepository;

    public tintmeUserProfile createProfile(tintmeUserApp user) {
        tintmeUserProfile profile = new tintmeUserProfile();
        profile.setUser(user);
        profile.setCurrentMood(tintmeUserProfile.Mood.NEUTRO);
        profile.setCurrentColor(tintmeUserProfile.Mood.NEUTRO.getDefaultColor());
        profile.setLastColorChange(LocalDateTime.now());
        return profileRepository.save(profile);
    }

    public Optional<tintmeUserProfile> getProfile(Long userId) {
        return profileRepository.findByUserId(userId);
    }

    public Optional<tintmeUserProfile> getProfile(tintmeUserApp user) {
        return profileRepository.findByUser(user);
    }

    public tintmeUserProfile updateMood(Long userId, tintmeUserProfile.Mood mood) {
        tintmeUserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        
        profile.setCurrentMood(mood);
        profile.setCurrentColor(mood.getDefaultColor());
        profile.setLastColorChange(LocalDateTime.now());
        
        return profileRepository.save(profile);
    }

    public tintmeUserProfile updateColor(Long userId, String hexColor) {
        tintmeUserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        
        profile.setCurrentColor(hexColor);
        profile.setLastColorChange(LocalDateTime.now());
        
        return profileRepository.save(profile);
    }

    public tintmeUserProfile updateMoodNote(Long userId, String note) {
        tintmeUserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        
        profile.setMoodNote(note);
        
        return profileRepository.save(profile);
    }

    public tintmeUserProfile saveDrawing(Long userId, String drawingData) {
        tintmeUserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        
        profile.setDrawingData(drawingData);
        
        return profileRepository.save(profile);
    }

    public tintmeUserProfile updatePersonalValues(Long userId, String values) {
        tintmeUserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        
        profile.setPersonalValues(values);
        
        return profileRepository.save(profile);
    }
}
