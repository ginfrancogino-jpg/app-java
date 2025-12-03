# 🎮 Sistema di Esperienza e Livelli - TINTME™

## 📖 Panoramica

TINTME include un sistema completo di **Esperienza (XP)** e **Livelli** che premia gli utenti attivi sulla piattaforma. Ogni azione eseguita dall'utente genera punti esperienza, che si accumulano per aumentare il livello.

---

## 💎 Come Guadagnare XP

| Azione | XP Guadagnati | Icona |
|--------|--------------|-------|
| Inviare un messaggio in chat | **+5 XP** | 💬 |
| Pubblicare un post | **+15 XP** | 📝 |
| Condividere una storia | **+10 XP** | 📸 |
| Ricevere un like | **+2 XP** | ❤️ |
| Ricevere un commento | **+3 XP** | 💭 |
| Login giornaliero | **+10 XP** | 🌅 |

### XP Automatici

Gli XP vengono assegnati **automaticamente** quando esegui azioni sulla piattaforma:
- ✅ Invii un messaggio → XP assegnati immediatamente
- ✅ Pubblichi un post → XP + bonus per like/commenti ricevuti
- ✅ Qualcuno mette like al tuo post → XP per te

---

## 📊 Sistema di Livelli

### Formula di Calcolo

Il livello aumenta in base agli **XP totali** accumulati. Ogni livello richiede più XP del precedente:

```
XP necessari per livello N = N × 100
```

**Esempi:**
- Livello 1 → 2: **100 XP**
- Livello 2 → 3: **200 XP**
- Livello 3 → 4: **300 XP**
- Livello 10 → 11: **1000 XP**

### Titoli e Colori

| Livello | Titolo | Colore | Icona |
|---------|--------|--------|-------|
| 1-4 | **Novizio** | 🔘 Grigio | 🔰 |
| 5-9 | **Principiante** | 🔵 Blu | 📘 |
| 10-19 | **Esperto** | 🟢 Verde | ⚡ |
| 20-29 | **Veterano** | 🟠 Arancione | 🎖️ |
| 30-49 | **Maestro** | 🔴 Rosso | 👑 |
| 50-74 | **Leggenda** | 🟣 Viola | 💜 |
| 75+ | **Divino** | 🟡 Oro | ⭐ |

---

## 🖼️ Immagine Profilo con Barra XP

Il sistema genera automaticamente immagini profilo con:

### Caratteristiche Visive

1. **Bordo Circolare Colorato**
   - Il colore cambia in base al tuo livello
   - Più alto è il livello, più brillante è il bordo

2. **Badge Livello**
   - Cerchio in alto a destra con il numero del livello
   - Colore coordinato con il tuo grado

3. **Barra di Progresso XP**
   - Mostra il progresso verso il prossimo livello
   - Visualizzazione percentuale e XP rimanenti
   - Gradiente colorato basato sul livello

4. **Titolo del Grado**
   - Nome del tuo grado (es: "Maestro", "Leggenda")
   - Posizionato sopra la barra XP

### Esempio Visivo

```
┌──────────────────────────┐
│     ╔════════════╗       │ ← Badge Livello 42
│     ║    42      ║       │
│     ╚════════════╝       │
│   ╔════════════════╗     │
│   ║  👤 AVATAR     ║     │ ← Bordo colorato rosso (Maestro)
│   ║                ║     │
│   ╚════════════════╝     │
│                          │
│   Maestro                │ ← Titolo livello
│   ▓▓▓▓▓▓▓▓░░░░ 60%      │ ← Barra progresso
│   2400 / 4000 XP         │
└──────────────────────────┘
```

---

## 🏆 Classifica Globale

Visualizza la classifica degli utenti con più esperienza!

### Accesso alla Classifica

- **URL**: `https://tintme.com/xp/leaderboard`
- **Desktop App**: Menu → Classifica XP

### Informazioni Mostrate

Per ogni utente:
- 🏅 Posizione in classifica (medaglie per top 3)
- 👤 Nome utente e avatar
- 🎯 Livello e titolo
- 📊 XP correnti e totali
- 📈 Barra di progresso verso il prossimo livello

---

## 🔧 API REST

### Ottieni Statistiche Utente

```http
GET /xp/api/stats/{username}
```

**Risposta:**
```json
{
  "username": "gabriele",
  "level": 42,
  "totalXp": 85600,
  "currentLevelXp": 2400,
  "xpForNextLevel": 4200,
  "xpToNextLevel": 1800,
  "levelProgress": 57.14,
  "levelColor": "#E74C3C",
  "levelTitle": "Maestro"
}
```

### Genera Immagine Profilo con XP

```http
POST /xp/api/generate-profile-image
```

Richiede autenticazione. Genera un'immagine del profilo con barra XP sovrapposta.

### Top Utenti

```http
GET /xp/api/top-users?limit=10
```

Restituisce i primi N utenti per livello/XP.

### Assegna XP Manualmente (Solo Admin)

```http
POST /xp/api/award-xp
Content-Type: application/x-www-form-urlencoded

targetUsername=mario&xpAmount=100&reason=Evento%20speciale
```

Richiede permessi di amministratore.

---

## 💻 Implementazione Backend

### Service Layer

Il servizio `tintmeExperienceService` gestisce tutta la logica XP:

```java
@Autowired
private tintmeExperienceService experienceService;

// Assegna XP per messaggio
experienceService.rewardMessage("username");

// Assegna XP per post
experienceService.rewardPost("username");

// XP personalizzati
experienceService.addExperience(user, 50);

// Calcola progresso
double progress = experienceService.getLevelProgress(user);
int xpNeeded = experienceService.getXpToNextLevel(user);
```

### Utility Immagine Profilo

La classe `ProfileImageGenerator` crea immagini con overlay XP:

```java
// Genera immagine profilo con barra XP
File xpProfile = ProfileImageGenerator.generateAndSaveProfileWithXp(
    "/path/to/original.jpg",
    user,
    experienceService,
    "/path/to/output/dir"
);
```

### Modello Database

Campi aggiunti a `tintmeUserApp`:

```java
@Column
private Integer experiencePoints = 0;  // XP totali

@Column
private Integer level = 1;  // Livello corrente

@Column
private Integer currentLevelXp = 0;  // XP nel livello attuale
```

---

## 🎯 Strategie per Salire di Livello

### 🚀 Metodo Rapido

1. **Partecipa alla chat** (5 XP per messaggio)
   - 20 messaggi = 100 XP = 1 livello

2. **Pubblica contenuti** (15 XP per post)
   - 7 post = 105 XP ≈ 1 livello

3. **Interagisci con altri** (Like e commenti)
   - Più interazioni ricevi, più XP accumuli

### ⚡ Massimizza gli XP

- 🌅 **Login quotidiano**: +10 XP bonus
- 💬 **Sii attivo in chat**: Ogni messaggio conta
- 📝 **Crea contenuti di qualità**: Ricevi più like = più XP
- 💭 **Commenta i post**: Genera engagement reciproco
- 📸 **Condividi storie regolarmente**: +10 XP ogni volta

### 🎓 Consigli Pro

- Combina diverse attività per massimizzare XP
- Login giornaliero per il bonus quotidiano
- Crea contenuti che generano discussione (più commenti = più XP)
- Partecipa alle conversazioni di gruppo

---

## 📈 Esempi di Progressione

### Livello 1 → 10

```
Livello  | XP Richiesti | XP Totali | Tempo Stimato
---------|--------------|-----------|---------------
1 → 2    | 100          | 100       | ~20 messaggi
2 → 3    | 200          | 300       | ~40 messaggi
3 → 4    | 300          | 600       | ~60 messaggi
5 → 10   | 500-1000     | 5500      | ~1100 messaggi
```

**Tempo stimato per livello 10**: 
- Solo chat: ~1100 messaggi
- Mix ottimale: ~70 post + 250 messaggi + interazioni

### Livello 50 (Leggenda)

**XP totali necessari**: ~127,500 XP

**Strategie:**
- 8500 messaggi in chat
- O 850 post
- O mix bilanciato di attività

---

## 🔒 Sicurezza e Anti-Cheat

Il sistema include protezioni contro:
- ❌ Spam di messaggi (moderazione AI blocca)
- ❌ Bot automatici (rilevamento pattern)
- ❌ XP farming (limiti di rate)
- ✅ Solo admin possono assegnare XP manualmente
- ✅ Tutte le azioni sono loggato

---

## 📞 Supporto

Per domande o problemi con il sistema XP:

- 📧 Email: gabriele@tintme.com
- 🌐 Website: https://www.tintme.com
- 💬 Supporto in-app: Contatta un moderatore

---

**© 2025 TINTME™ - Tutti i diritti riservati**
