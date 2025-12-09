# TintMe - Creative Wellness Platform 🎨💜

## Nuove Funzionalità Creative (Gen Z Focus)

Questa versione include un set completo di funzionalità pensate per l'espressione creativa, il benessere emotivo e l'autenticità della Gen Z.

---

## 🎨 1. Profilo Colore Personale
**Pagina:** `/templates/tintme-color-profile.html`

### Caratteristiche:
- **Selezione Mood**: 10 emozioni con colori predefiniti
  - 😊 GIOIA (#FFD700 - Oro)
  - 😢 TRISTEZZA (#4682B4 - Blu)
  - 😰 PAURA (#8B008B - Viola)
  - 😠 RABBIA (#DC143C - Rosso)
  - ✨ SOGNO (#87CEEB - Celeste)
  - 🌸 FRAGILITÀ (#FFB6C1 - Rosa)
  - 🌈 SPERANZA (#32CD32 - Verde)
  - 🌊 CALMA (#98FB98 - Verde chiaro)
  - ⚡ ENERGIA (#FF6347 - Rosso-arancio)
  - 😐 NEUTRO (#808080 - Grigio)

- **Color Picker**: Personalizza il tuo colore
- **Canvas Disegno**: Esprimi le tue emozioni attraverso l'arte
- **Note Mood**: Descrivi come ti senti
- **Valori Personali**: Scrivi ciò che è importante per te

### API Endpoints:
- `GET /api/profile/me` - Ottieni il tuo profilo
- `POST /api/profile/mood` - Aggiorna mood
- `POST /api/profile/color` - Aggiorna colore
- `POST /api/profile/drawing` - Salva disegno
- `POST /api/profile/values` - Salva valori personali

---

## 💌 2. Muro della Gentilezza
**Pagina:** `/templates/tintme-kindness-wall.html`

### Caratteristiche:
- **Messaggi Anonimi**: Posta gentilezza senza rivelare il tuo nome
- **Color Tags**: Associa colori ai tuoi messaggi
- **Reazioni Dual**: ❤️ Cuori e ⭐ Stelle
- **Filtri Colore**: Visualizza messaggi per colore
- **Limite 500 caratteri**: Messaggi concisi e significativi

### API Endpoints:
- `GET /api/kindness/messages` - Tutti i messaggi
- `POST /api/kindness/messages` - Posta messaggio
- `POST /api/kindness/messages/{id}/heart` - Aggiungi cuore
- `POST /api/kindness/messages/{id}/star` - Aggiungi stella

---

## 🎯 3. Sfide Giornaliere & Diario Gratitudine
**Pagina:** `/templates/tintme-challenges.html`

### Sfide Giornaliere:
- **3 Livelli Difficoltà**:
  - 🟢 FACILE (+10 XP): 50% probabilità
  - 🟠 MEDIA (+20 XP): 30% probabilità
  - 🔴 DIFFICILE (+30 XP): 20% probabilità
- **Ricompense XP**: Integrato con sistema esperienza
- **Challenge Automatiche**: Nuova sfida ogni giorno

### Diario Gratitudine:
- **Annotazioni Giornaliere**: Una entry al giorno
- **Color Mood**: Associa colore al tuo stato d'animo
- **Privacy**: Pubblico/Privato
- **Storico**: Visualizza annotazioni passate

### API Endpoints:
- `GET /api/challenges/daily` - Sfida del giorno
- `POST /api/challenges/{id}/complete` - Completa sfida (+XP)
- `GET /api/gratitude/my-entries` - Le tue annotazioni
- `POST /api/gratitude/create` - Crea entry
- `POST /api/gratitude/{id}/toggle-privacy` - Cambia privacy

---

## 🎭 4. Spazio Autentico (Vulnerabilità)
**Pagina:** `/templates/tintme-vulnerability.html`

### Caratteristiche:
- **Maschere**: Condividi le "maschere" che indossi ("Sempre forte", "Sempre felice"...)
- **8 Tipi Emozione**:
  - 😰 PAURA
  - 😔 INSICUREZZA
  - 😞 SOLITUDINE
  - 😟 ANSIA
  - 🤔 DUBBIO
  - 😢 TRISTEZZA
  - 😳 VERGOGNA
  - 😵 CONFUSIONE

- **Story 1000 caratteri**: Racconta la tua verità
- **Anonimato**: Condividi senza nome
- **Supporto**: Reazioni di sostegno
- **Metafore Visive**: Rappresentazioni visuali (JSON)

### API Endpoints:
- `GET /api/vulnerability/all` - Tutte le condivisioni
- `POST /api/vulnerability/share` - Condividi vulnerabilità
- `POST /api/vulnerability/{id}/support` - Dai supporto
- `GET /api/vulnerability/emotion/{type}` - Filtra per emozione

---

## 🎬 5. Studio Creativo
**Pagina:** `/templates/tintme-creative-studio.html`

### Tipi Contenuto:
- 🎬 **VIDEO**: Contenuti video
- 🎵 **MUSICA**: Audio/Canzoni
- 📝 **POESIA**: Testi poetici
- 🎤 **RAP**: Testi rap/freestyle
- 💃 **COREOGRAFIA**: Video danza
- 🎨 **DISEGNO**: Arte/Grafica
- 💬 **SLANG_WORD**: Parole/Espressioni Gen Z
- 🌈 **MIXED_MEDIA**: Contenuti misti

### Caratteristiche:
- **Testo/File**: Supporto testo e URL file
- **Tagging**: Sistema tag per categorizzazione
- **Triple Reactions**: ❤️ Cuori, ⭐ Stelle, 🌈 Colori
- **Filtri Tipo**: Visualizza per tipo contenuto
- **Descrizioni**: Aggiungi contesto ai tuoi lavori

### API Endpoints:
- `GET /api/creative/all` - Tutti i contenuti
- `POST /api/creative/create` - Pubblica contenuto
- `POST /api/creative/{id}/heart` - Cuore
- `POST /api/creative/{id}/star` - Stella
- `POST /api/creative/{id}/color-reaction` - Reazione colore
- `GET /api/creative/type/{type}` - Filtra per tipo
- `GET /api/creative/tag/{tag}` - Cerca per tag

---

## 📊 Architettura Tecnica

### Modelli (8):
1. `tintmeUserProfile` - Profilo colore/mood
2. `tintmeKindnessMessage` - Messaggi gentilezza
3. `tintmeKindnessChallenge` - Sfide giornaliere
4. `tintmeGratitudeEntry` - Diario gratitudine
5. `tintmeVulnerabilityShare` - Condivisioni vulnerabilità
6. `tintmeCreativeContent` - Contenuti creativi
7. `tintmePrivateDiaryEntry` - Diario privato
8. `tintmeTrueColorsPost` - Post autentici

### Repository (8):
Tutti i repository con query personalizzate per filtri, ordinamento e ricerca.

### Servizi (6):
- `tintmeProfileService` - Gestione profili
- `tintmeKindnessService` - Messaggi gentilezza
- `tintmeChallengeService` - Sfide + generazione automatica
- `tintmeGratitudeService` - Diario gratitudine
- `tintmeVulnerabilityService` - Vulnerabilità
- `tintmeCreativeService` - Studio creativo

### Controller REST (6):
API RESTful complete con autenticazione Spring Security.

### UI Pages (5):
- Color Profile (canvas drawing, mood selector)
- Kindness Wall (anonymous posting, color filters)
- Challenges & Gratitude (daily tasks, diary)
- Vulnerability Space (mask sharing, emotion types)
- Creative Studio (multi-format content creator)

---

## 🔢 Statistiche

### Codice Aggiunto:
- **33 nuovi file**
- **4,286 righe di codice**
- **Compilazione: SUCCESS ✅**

### Breakdown:
- Models: ~1,200 righe
- Repositories: ~350 righe
- Services: ~950 righe
- Controllers: ~850 righe
- HTML/JS: ~935 righe

---

## 🚀 Deployment

```bash
# Compilazione
mvn clean compile

# Test
mvn test

# Esecuzione
mvn spring-boot:run

# Desktop App
./run-desktop-gui.sh
```

### Accesso Pagine:
- Profilo Colore: `http://localhost:8080/color-profile`
- Muro Gentilezza: `http://localhost:8080/kindness-wall`
- Sfide: `http://localhost:8080/challenges`
- Vulnerabilità: `http://localhost:8080/vulnerability`
- Studio Creativo: `http://localhost:8080/creative-studio`

---

## 🎯 Integrazione XP

Le sfide giornaliere sono integrate con il sistema XP esistente:
- Completare sfide FACILI: +10 XP
- Completare sfide MEDIE: +20 XP
- Completare sfide DIFFICILI: +30 XP

Integrato con sistema livelli a 7 tier (Novizio → Divino).

---

## 🌈 Gen Z Philosophy

Queste funzionalità sono state progettate con focus su:
- ✨ **Autenticità**: Spazio per essere se stessi
- 💜 **Gentilezza**: Cultura positiva
- 🎨 **Creatività**: Espressione personale
- 🔒 **Privacy**: Anonimato quando serve
- 🌈 **Colori**: Comunicazione emotiva visuale
- 💪 **Vulnerabilità**: Forza nella condivisione
- 🎯 **Crescita**: Sfide quotidiane
- 🙏 **Gratitudine**: Mindfulness

---

## 📝 Prossimi Sviluppi

- [ ] Desktop UI per creative features
- [ ] Upload file multimediali
- [ ] Sistema notifiche push
- [ ] Gamification badges
- [ ] Community challenges
- [ ] AI mood analysis
- [ ] Export diario PDF
- [ ] Social sharing

---

**Commit:** 7ffa079  
**Data:** 2025-12-04  
**Branch:** main  
**Repository:** ginfrancogino-jpg/app-java

🎨 *Esprimi te stesso. Sii autentico. Crea. 💜*
