package com.tintme.service;

import com.tintme.model.tintmeCreativeContent;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeCreativeContentRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional
public class tintmeCreativeService {

    @Autowired
    private tintmeCreativeContentRepositoryApp contentRepository;

    public tintmeCreativeContent createContent(
            tintmeUserApp author,
            String title,
            String description,
            tintmeCreativeContent.ContentType contentType,
            String fileUrl,
            String textContent,
            Set<String> tags) {
        
        tintmeCreativeContent content = new tintmeCreativeContent();
        content.setAuthor(author);
        content.setTitle(title);
        content.setDescription(description);
        content.setContentType(contentType);
        content.setFileUrl(fileUrl);
        content.setTextContent(textContent);
        if (tags != null && !tags.isEmpty()) {
            content.setTags(String.join(",", tags));
        }
        
        return contentRepository.save(content);
    }

    public List<tintmeCreativeContent> getAllContent() {
        return contentRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<tintmeCreativeContent> getContentByType(tintmeCreativeContent.ContentType type) {
        return contentRepository.findByContentType(type);
    }

    public List<tintmeCreativeContent> getUserContent(tintmeUserApp author) {
        return contentRepository.findByAuthorOrderByCreatedAtDesc(author);
    }

    public List<tintmeCreativeContent> getContentByTag(String tag) {
        return contentRepository.findByTagsContaining(tag.toLowerCase());
    }

    public tintmeCreativeContent addHeart(Long contentId) {
        tintmeCreativeContent content = contentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found"));
        
        content.addHeart();
        return contentRepository.save(content);
    }

    public tintmeCreativeContent addStar(Long contentId) {
        tintmeCreativeContent content = contentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found"));
        
        content.addStar();
        return contentRepository.save(content);
    }

    public tintmeCreativeContent addColorReaction(Long contentId, String color) {
        tintmeCreativeContent content = contentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found"));
        
        content.addColorReaction();
        return contentRepository.save(content);
    }

    public Optional<tintmeCreativeContent> getContent(Long id) {
        return contentRepository.findById(id);
    }

    public void deleteContent(Long contentId, tintmeUserApp user) {
        tintmeCreativeContent content = contentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found"));
        
        if (content.getAuthor().equals(user)) {
            contentRepository.delete(content);
        } else {
            throw new RuntimeException("Unauthorized");
        }
    }
}
