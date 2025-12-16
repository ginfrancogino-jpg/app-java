package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class tintmeUserApp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password; // BCrypt hash

    @Column(nullable = false)
    private String role = "USER"; // USER, ADMIN, BETA_TESTER, MODERATOR
    
    // Nuovi campi per profilo esteso
    @Column(unique = true, nullable = false)
    private String email;
    
    @Column
    private String phoneNumber;
    
    @Column
    private String profileImagePath;
    
    @Column
    private String theme = "LIGHT"; // LIGHT o DARK
    
    @Column
    private String bio;
    
    @Column
    private LocalDateTime createdAt;
    
    @Column
    private LocalDateTime lastLogin;
    
    @Column
    private Boolean emailVerified = false;
    
    @Column
    private Boolean phoneVerified = false;
    
    // Sistema di livelli ed esperienza
    @Column
    private Integer experiencePoints = 0; // XP totali
    
    @Column
    private Integer level = 1; // Livello attuale
    
    @Column
    private Integer currentLevelXp = 0; // XP nel livello corrente
    
    // Codice invito univoco per chat privata
    @Column(unique = true)
    private String inviteCode;
    
    public tintmeUserApp() {
        this.createdAt = LocalDateTime.now();
        this.experiencePoints = 0;
        this.level = 1;
        this.currentLevelXp = 0;
        this.inviteCode = generateInviteCode();
    }
    
    public tintmeUserApp(String username, String password) {
        this.username = username;
        this.password = password;
        this.createdAt = LocalDateTime.now();
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    
    // Getters e Setters per i nuovi campi
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getProfileImagePath() {
        return profileImagePath;
    }
    
    public void setProfileImagePath(String profileImagePath) {
        this.profileImagePath = profileImagePath;
    }
    
    public String getTheme() {
        return theme;
    }
    
    public void setTheme(String theme) {
        this.theme = theme;
    }
    
    public String getBio() {
        return bio;
    }
    
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }
    
    public Boolean getEmailVerified() {
        return emailVerified;
    }
    
    public void setEmailVerified(Boolean emailVerified) {
        this.emailVerified = emailVerified;
    }
    
    public Boolean getPhoneVerified() {
        return phoneVerified;
    }
    
    public void setPhoneVerified(Boolean phoneVerified) {
        this.phoneVerified = phoneVerified;
    }
    
    public Integer getExperiencePoints() {
        return experiencePoints;
    }
    
    public void setExperiencePoints(Integer experiencePoints) {
        this.experiencePoints = experiencePoints;
    }
    
    public Integer getLevel() {
        return level;
    }
    
    public void setLevel(Integer level) {
        this.level = level;
    }
    
    public Integer getCurrentLevelXp() {
        return currentLevelXp;
    }
    
    public void setCurrentLevelXp(Integer currentLevelXp) {
        this.currentLevelXp = currentLevelXp;
    }
    
    public String getInviteCode() {
        return inviteCode;
    }
    
    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }
    
    // Genera codice invito univoco (8 caratteri alfanumerici)
    private String generateInviteCode() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < 8; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }
        return code.toString();
    }
}
