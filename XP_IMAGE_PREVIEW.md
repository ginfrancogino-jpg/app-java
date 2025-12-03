# 🖼️ Anteprima Immagine Profilo con Barra XP

## Esempio Visivo

```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃                                        ┃
┃            ╔════════╗                  ┃
┃            ║   42   ║  ← Badge Livello┃
┃            ╚════════╝                  ┃
┃                                        ┃
┃      ╔═══════════════════╗             ┃
┃     ╔╬═══════════════════╬╗            ┃
┃     ║║   👤 GABRIELE    ║║            ┃ ← Bordo rosso 
┃     ║║                  ║║            ┃   (Maestro)
┃     ║║    Liv. 42       ║║            ┃
┃     ║║   Maestro        ║║            ┃
┃     ╚╬═══════════════════╬╝            ┃
┃      ╚═══════════════════╝             ┃
┃                                        ┃
┃                                        ┃
┃         Maestro                        ┃ ← Titolo grado
┃   ▓▓▓▓▓▓▓▓▓▓▓▓░░░░░░░░ 57%           ┃ ← Barra XP
┃   2400 / 4200 XP                       ┃
┃   (85600 XP totali)                    ┃
┃                                        ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
```

## Dettagli Componenti

### 1. Badge Livello (Top Right)
```
╔════════╗
║   42   ║  ← Sfondo rosso (#E74C3C) per Maestro
╚════════╝     Bordo bianco
              Testo bianco bold
```

### 2. Bordo Circolare Colorato
```
Colore basato sul livello:
• Livello 1-4:   Grigio (#95A5A6)
• Livello 5-9:   Blu (#3498DB)
• Livello 10-19: Verde (#2ECC71)
• Livello 20-29: Arancione (#F39C12)
• Livello 30-49: Rosso (#E74C3C)      ← Questo esempio
• Livello 50-74: Viola (#9B59B6)
• Livello 75+:   Oro (#FFD700)

Spessore: 8px
Antialiasing: Attivo per bordi smooth
```

### 3. Immagine Profilo
```
• Forma: Cerchio perfetto
• Dimensione: 360x360px (interna)
• Crop: Automatico al centro
• Qualità: Alta risoluzione
```

### 4. Barra di Progresso XP
```
┌────────────────────────────────────┐
│ Background: Grigio scuro (#323232) │
│                                    │
│ ▓▓▓▓▓▓▓▓▓▓▓▓░░░░░░░░              │
│ ↑                ↑                 │
│ Riempito        Vuoto              │
│                                    │
│ Gradiente: Dal colore livello     │
│            a versione più chiara   │
│                                    │
│ Testo sovrapposto:                 │
│ "2400 / 4200 XP" (bianco bold)     │
│ Ombreggiatura per leggibilità     │
└────────────────────────────────────┘
```

### 5. Informazioni Testuali
```
Titolo Grado:
  Font: Arial Italic, 12pt
  Colore: Matching livello (#E74C3C)
  Posizione: Sopra barra XP

Statistiche XP:
  Font: Arial Bold, 14pt
  Colore: Bianco (#FFFFFF)
  Formato: "CurrentXP / NeededXP XP"
  
Percentuale:
  Formato: "57%" 
  Visibile nella barra
```

## Dimensioni Finali

```
┌─────────────────────────┐
│  Larghezza:  400px      │
│  Altezza:    460px      │
│                         │
│  • Avatar: 400x400px    │
│  • Barra:  40px height  │
│  • Margini: 10px        │
└─────────────────────────┘
```

## Esempio con Diversi Livelli

### Livello 5 (Principiante - Blu)
```
┏━━━━━━━━━━━━━━━━━━━━┓
┃      ╔═══╗          ┃
┃      ║ 5 ║          ┃
┃      ╚═══╝          ┃
┃   ╔═══════════╗     ┃ ← Bordo blu
┃   ║  👤 MARIO ║     ┃
┃   ╚═══════════╝     ┃
┃                     ┃
┃  Principiante       ┃
┃  ▓▓▓▓░░░░░░ 35%    ┃
┃  175 / 500 XP       ┃
┗━━━━━━━━━━━━━━━━━━━━┛
```

### Livello 75+ (Divino - Oro)
```
┏━━━━━━━━━━━━━━━━━━━━┓
┃      ╔════╗          ┃
┃      ║ 99 ║          ┃
┃      ╚════╝          ┃
┃   ╔═══════════╗     ┃ ← Bordo oro luccicante
┃   ║  👤 ADMIN ║     ┃
┃   ╚═══════════╝     ┃
┃                     ┃
┃  ⭐ Divino ⭐       ┃
┃  ▓▓▓▓▓▓▓▓▓ 92%     ┃
┃  9108 / 9900 XP     ┃
┗━━━━━━━━━━━━━━━━━━━━┛
```

## Codice Java - Esempio Utilizzo

```java
import com.tintme.util.ProfileImageGenerator;
import com.tintme.service.tintmeExperienceService;

// Genera immagine profilo con XP bar
File profileWithXP = ProfileImageGenerator.generateAndSaveProfileWithXp(
    "/Users/gabriele/Downloads/avatar.jpg",  // Immagine originale
    currentUser,                              // Oggetto tintmeUserApp
    experienceService,                        // Service XP
    "/Users/gabriele/.tintme/xp_profiles/"   // Directory output
);

System.out.println("✅ Immagine generata: " + profileWithXP.getAbsolutePath());
```

## Caratteristiche Tecniche

### Antialiasing
- Abilitato per bordi lisci
- Qualità text rendering: HIGH
- Smooth scaling per immagini

### Formati Supportati
- Input: JPG, PNG, GIF, BMP
- Output: PNG (con trasparenza)
- Compressione: Lossless

### Performance
- Generazione: ~200-500ms
- Dimensione file: ~150-300KB
- Cache: Opzionale

### Compatibilità
- Java 8+
- JavaFX non richiesto (usa AWT)
- Multi-platform (Windows, macOS, Linux)

---

**© 2025 TINTME™ - Sistema di Livellamento Avanzato**
