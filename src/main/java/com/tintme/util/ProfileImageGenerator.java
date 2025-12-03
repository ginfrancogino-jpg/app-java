package com.tintme.util;

import com.tintme.model.tintmeUserApp;
import com.tintme.service.tintmeExperienceService;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Utility per generare immagini profilo con barra di livello/XP
 */
public class ProfileImageGenerator {
    
    private static final int IMAGE_SIZE = 400; // Dimensione finale immagine
    private static final int BORDER_SIZE = 8; // Spessore bordo livello
    private static final int BAR_HEIGHT = 40; // Altezza barra XP
    private static final int BAR_MARGIN = 10; // Margine barra
    
    /**
     * Genera immagine profilo con barra XP
     */
    public static BufferedImage generateProfileWithXpBar(
            File originalImage, 
            tintmeUserApp user,
            tintmeExperienceService xpService) throws IOException {
        
        // Carica immagine originale
        BufferedImage original = ImageIO.read(originalImage);
        
        // Crea canvas con spazio per barra XP
        int totalHeight = IMAGE_SIZE + BAR_HEIGHT + (BAR_MARGIN * 2);
        BufferedImage result = new BufferedImage(IMAGE_SIZE, totalHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = result.createGraphics();
        
        // Abilita antialiasing
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        // Background trasparente
        g2d.setComposite(AlphaComposite.Clear);
        g2d.fillRect(0, 0, IMAGE_SIZE, totalHeight);
        g2d.setComposite(AlphaComposite.SrcOver);
        
        // 1. Disegna immagine profilo circolare con bordo livello
        drawCircularImageWithLevelBorder(g2d, original, user, xpService);
        
        // 2. Disegna barra XP
        drawXpBar(g2d, user, xpService);
        
        g2d.dispose();
        return result;
    }
    
    /**
     * Disegna immagine circolare con bordo colorato del livello
     */
    private static void drawCircularImageWithLevelBorder(
            Graphics2D g2d, 
            BufferedImage original,
            tintmeUserApp user,
            tintmeExperienceService xpService) {
        
        int centerX = IMAGE_SIZE / 2;
        int centerY = IMAGE_SIZE / 2;
        int radius = (IMAGE_SIZE / 2) - BORDER_SIZE - 10;
        
        // Colore bordo basato sul livello
        String levelColor = xpService.getLevelColor(user.getLevel());
        Color borderColor = Color.decode(levelColor);
        
        // Disegna bordo livello (anello esterno)
        g2d.setColor(borderColor);
        g2d.setStroke(new BasicStroke(BORDER_SIZE));
        g2d.drawOval(
            centerX - radius - BORDER_SIZE/2, 
            centerY - radius - BORDER_SIZE/2,
            (radius + BORDER_SIZE/2) * 2, 
            (radius + BORDER_SIZE/2) * 2
        );
        
        // Clip circolare per immagine profilo
        Ellipse2D clip = new Ellipse2D.Double(
            centerX - radius, 
            centerY - radius,
            radius * 2, 
            radius * 2
        );
        
        g2d.setClip(clip);
        
        // Scala e disegna immagine originale
        Image scaled = original.getScaledInstance(radius * 2, radius * 2, Image.SCALE_SMOOTH);
        g2d.drawImage(scaled, centerX - radius, centerY - radius, null);
        
        // Reset clip
        g2d.setClip(null);
        
        // Badge livello in alto a destra
        drawLevelBadge(g2d, user, xpService, IMAGE_SIZE - 60, 20);
    }
    
    /**
     * Disegna badge con numero livello
     */
    private static void drawLevelBadge(
            Graphics2D g2d,
            tintmeUserApp user,
            tintmeExperienceService xpService,
            int x, int y) {
        
        int badgeSize = 50;
        String levelColor = xpService.getLevelColor(user.getLevel());
        
        // Sfondo badge
        g2d.setColor(Color.decode(levelColor));
        g2d.fillOval(x, y, badgeSize, badgeSize);
        
        // Bordo
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawOval(x, y, badgeSize, badgeSize);
        
        // Numero livello
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        String levelText = String.valueOf(user.getLevel());
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(levelText);
        int textHeight = fm.getAscent();
        g2d.drawString(
            levelText, 
            x + (badgeSize - textWidth) / 2,
            y + (badgeSize + textHeight) / 2 - 2
        );
    }
    
    /**
     * Disegna barra XP con percentuale completamento
     */
    private static void drawXpBar(
            Graphics2D g2d,
            tintmeUserApp user,
            tintmeExperienceService xpService) {
        
        int barY = IMAGE_SIZE + BAR_MARGIN;
        int barWidth = IMAGE_SIZE - (BAR_MARGIN * 2);
        
        // Background barra
        g2d.setColor(new Color(50, 50, 50));
        RoundRectangle2D barBg = new RoundRectangle2D.Double(
            BAR_MARGIN, barY, barWidth, BAR_HEIGHT, 20, 20
        );
        g2d.fill(barBg);
        
        // Calcola progresso
        double progress = xpService.getLevelProgress(user);
        int filledWidth = (int) (barWidth * (progress / 100.0));
        
        // Barra progresso con gradiente
        String levelColor = xpService.getLevelColor(user.getLevel());
        Color color1 = Color.decode(levelColor);
        Color color2 = color1.brighter();
        
        GradientPaint gradient = new GradientPaint(
            BAR_MARGIN, barY, color1,
            BAR_MARGIN + filledWidth, barY, color2
        );
        
        g2d.setPaint(gradient);
        RoundRectangle2D barFill = new RoundRectangle2D.Double(
            BAR_MARGIN, barY, filledWidth, BAR_HEIGHT, 20, 20
        );
        g2d.fill(barFill);
        
        // Testo XP
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        
        int currentXp = user.getCurrentLevelXp();
        int xpNeeded = xpService.getXpForLevel(user.getLevel());
        String xpText = currentXp + " / " + xpNeeded + " XP";
        
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(xpText);
        int textX = BAR_MARGIN + (barWidth - textWidth) / 2;
        int textY = barY + BAR_HEIGHT / 2 + fm.getAscent() / 2 - 2;
        
        // Ombra testo
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.drawString(xpText, textX + 1, textY + 1);
        
        // Testo principale
        g2d.setColor(Color.WHITE);
        g2d.drawString(xpText, textX, textY);
        
        // Titolo livello (sotto la barra)
        String title = xpService.getLevelTitle(user.getLevel());
        g2d.setFont(new Font("Arial", Font.ITALIC, 12));
        g2d.setColor(Color.decode(levelColor));
        fm = g2d.getFontMetrics();
        textWidth = fm.stringWidth(title);
        g2d.drawString(
            title,
            BAR_MARGIN + (barWidth - textWidth) / 2,
            barY - 5
        );
    }
    
    /**
     * Salva immagine generata
     */
    public static File saveProfileImage(
            BufferedImage image, 
            String username,
            String outputDir) throws IOException {
        
        // Crea directory se non esiste
        File dir = new File(outputDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        // Nome file con timestamp
        String fileName = username + "_xp_" + System.currentTimeMillis() + ".png";
        File outputFile = new File(outputDir, fileName);
        
        // Salva PNG
        ImageIO.write(image, "PNG", outputFile);
        
        return outputFile;
    }
    
    /**
     * Genera e salva immagine profilo completa con XP bar
     */
    public static File generateAndSaveProfileWithXp(
            String originalImagePath,
            tintmeUserApp user,
            tintmeExperienceService xpService,
            String outputDir) throws IOException {
        
        File original = new File(originalImagePath);
        if (!original.exists()) {
            throw new IOException("Immagine profilo non trovata: " + originalImagePath);
        }
        
        BufferedImage image = generateProfileWithXpBar(original, user, xpService);
        return saveProfileImage(image, user.getUsername(), outputDir);
    }
}
