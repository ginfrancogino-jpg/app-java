package com.tintme.service;

import com.tintme.model.tintmeGratitudeEntry;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeGratitudeEntryRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class tintmeGratitudeService {

    @Autowired
    private tintmeGratitudeEntryRepositoryApp gratitudeRepository;

    public tintmeGratitudeEntry createEntry(tintmeUserApp user, String content, String colorMood) {
        LocalDate today = LocalDate.now();
        
        // Controlla se esiste già un'entry per oggi
        Optional<tintmeGratitudeEntry> existingEntry = gratitudeRepository.findByUserAndDate(user, today);
        
        tintmeGratitudeEntry entry;
        if (existingEntry.isPresent()) {
            entry = existingEntry.get();
            entry.setGratitudeText(content);
            entry.setColorMood(colorMood);
        } else {
            entry = new tintmeGratitudeEntry();
            entry.setUser(user);
            entry.setDate(today);
            entry.setGratitudeText(content);
            entry.setColorMood(colorMood);
        }
        
        return gratitudeRepository.save(entry);
    }

    public List<tintmeGratitudeEntry> getUserEntries(tintmeUserApp user) {
        return gratitudeRepository.findByUserOrderByDateDesc(user);
    }

    public Optional<tintmeGratitudeEntry> getTodayEntry(tintmeUserApp user) {
        return gratitudeRepository.findByUserAndDate(user, LocalDate.now());
    }

    public List<tintmeGratitudeEntry> getPublicEntries(tintmeUserApp user) {
        return gratitudeRepository.findByUserAndIsPrivate(user, false);
    }

    public tintmeGratitudeEntry togglePrivacy(Long entryId) {
        tintmeGratitudeEntry entry = gratitudeRepository.findById(entryId)
                .orElseThrow(() -> new RuntimeException("Entry not found"));
        
        entry.setIsPrivate(!entry.getIsPrivate());
        return gratitudeRepository.save(entry);
    }

    public void deleteEntry(Long entryId) {
        gratitudeRepository.deleteById(entryId);
    }
}
