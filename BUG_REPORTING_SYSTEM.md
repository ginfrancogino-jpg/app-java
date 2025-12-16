# 🐛 Sistema di Segnalazione Bug - TINTME Support

## 📋 Panoramica

Sistema completo per permettere agli utenti di segnalare bug, problemi e suggerimenti per l'app TINTME, accessibile pubblicamente su **www.tintme.com/support/report**.

---

## 🎯 Funzionalità Implementate

### 1. Form Segnalazione Pubblica
**URL**: `https://www.tintme.com/support/report`

**Accessibile da**:
- Utenti non registrati (email obbligatoria)
- Utenti loggati (email pre-compilata)
- Desktop app (card nella home)

**Campi del Form**:
- ✅ **Tipo di Segnalazione** (obbligatorio)
  - 🐛 Bug - Errore nell'app
  - 💥 Crash - App si blocca
  - 🎨 Problema UI - Interfaccia grafica
  - ⚡ Performance - Lentezza
  - ✨ Richiesta Feature - Nuova funzionalità

- ✅ **Titolo** (obbligatorio, max 200 caratteri)
- ✅ **Descrizione** (obbligatoria, max 2000 caratteri)
- ✅ **Email** (obbligatoria per aggiornamenti)
- ✅ **Priorità** (Low, Medium, High, Critical)
- ✅ **Passi per Riprodurre** (opzionale, max 1000 caratteri)
- ✅ **Comportamento Atteso** (opzionale, max 500 caratteri)
- ✅ **Comportamento Effettivo** (opzionale, max 500 caratteri)

**Auto-Detection**:
- Browser info (user agent)
- Sistema operativo (platform)

### 2. Pannello Admin Segnalazioni
**URL**: `https://www.tintme.com/support/admin/reports`

**Accesso**: Solo utenti con ruolo `ADMIN`

**Statistiche Dashboard**:
- 📊 Totale segnalazioni
- 🟡 Segnalazioni aperte
- 🟢 Segnalazioni risolte
- 🔴 Segnalazioni critiche

**Funzioni Admin**:
- 👁️ Visualizza dettagli completi
- 🔄 Cambia stato (Open → In Progress → Resolved → Closed)
- 🎯 Cambia priorità (Low, Medium, High, Critical)
- 📝 Aggiungi note admin
- 🗑️ Elimina segnalazione
- 🔍 Filtra per stato/priorità

**Menu Tre Pallini (⋮)** per ogni segnalazione:
```
👁️ Visualizza
─────────────
🔄 In Lavorazione
✅ Risolto
🔒 Chiudi
─────────────
🔴 Priorità Critica
🟠 Priorità Alta
🟡 Priorità Media
🟢 Priorità Bassa
─────────────
🗑️ Elimina
```

### 3. Le Mie Segnalazioni (Utente)
**URL**: `https://www.tintme.com/support/my-reports`

**Accesso**: Utenti loggati

**Funzioni**:
- Visualizza solo le proprie segnalazioni
- Stato aggiornamenti in tempo reale
- Storico completo

---

## 🗄️ Database

### Tabella: `tintme_bug_reports`

```sql
CREATE TABLE tintme_bug_reports (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,                     -- FK a tintme_user (nullable)
    title VARCHAR(255) NOT NULL,
    description TEXT(2000) NOT NULL,
    category VARCHAR(50) NOT NULL,      -- BUG, CRASH, UI_ISSUE, PERFORMANCE, FEATURE_REQUEST
    priority VARCHAR(20) NOT NULL,      -- LOW, MEDIUM, HIGH, CRITICAL
    status VARCHAR(20) NOT NULL,        -- OPEN, IN_PROGRESS, RESOLVED, CLOSED
    reporter_email VARCHAR(255) NOT NULL,
    steps_to_reproduce TEXT(1000),
    expected_behavior VARCHAR(500),
    actual_behavior VARCHAR(500),
    browser_info TEXT,
    os_info VARCHAR(255),
    screenshot_url VARCHAR(500),
    admin_notes TEXT(1000),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP,
    resolved_at TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES tintme_user(id)
);
```

### Indici Consigliati
```sql
CREATE INDEX idx_status ON tintme_bug_reports(status);
CREATE INDEX idx_priority ON tintme_bug_reports(priority);
CREATE INDEX idx_category ON tintme_bug_reports(category);
CREATE INDEX idx_user_id ON tintme_bug_reports(user_id);
CREATE INDEX idx_created_at ON tintme_bug_reports(created_at DESC);
```

---

## 📁 File Creati

### Backend

1. **Model**
   - `src/main/java/com/tintme/model/tintmeBugReport.java` (270 righe)
   - Entità JPA completa con validazioni

2. **Repository**
   - `src/main/java/com/tintme/repository/tintmeBugReportRepository.java` (13 righe)
   - Query methods per filtraggio

3. **Controller**
   - `src/main/java/com/tintme/controller/tintmeBugReportController.java` (233 righe)
   - Endpoint REST per CRUD completo

### Frontend

4. **Form Pubblico**
   - `src/main/resources/templates/tintme-bug-report.html` (384 righe)
   - Design moderno, validazione client-side

5. **Pannello Admin**
   - `src/main/resources/templates/tintme-admin-reports.html` (470 righe)
   - Dashboard con statistiche e gestione

### Configurazione

6. **Guida Dominio**
   - `DOMAIN_SETUP.md` (aggiornato)
   - Istruzioni complete per www.tintme.com

---

## 🌐 Endpoint API

### Pubblici

```http
GET /support/report
```
Mostra form segnalazione bug (HTML)

```http
POST /support/report
Content-Type: multipart/form-data

{
  "title": "App si blocca all'avvio",
  "description": "Quando apro l'app...",
  "category": "CRASH",
  "priority": "HIGH",
  "reporterEmail": "user@example.com",
  "stepsToReproduce": "1. Apri app\n2. Crash",
  "expectedBehavior": "App si apre",
  "actualBehavior": "App crasha",
  "browserInfo": "Mozilla/5.0...",
  "osInfo": "Windows 10"
}
```
Invia segnalazione

**Risposta**:
```json
{
  "success": true,
  "message": "Segnalazione inviata con successo! Ti contatteremo a user@example.com",
  "reportId": 42
}
```

### Utente Loggato

```http
GET /support/my-reports
```
Visualizza le proprie segnalazioni (richiede login)

### Admin Only

```http
GET /support/admin/reports
```
Dashboard admin con tutte le segnalazioni

```http
POST /support/admin/reports/{reportId}/status
Content-Type: multipart/form-data

{
  "status": "RESOLVED",
  "adminNotes": "Bug risolto nella versione 1.2.0"
}
```
Cambia stato segnalazione

```http
POST /support/admin/reports/{reportId}/priority
Content-Type: multipart/form-data

{
  "priority": "CRITICAL"
}
```
Cambia priorità

```http
DELETE /support/admin/reports/{reportId}
```
Elimina segnalazione

---

## 🎨 Design

### Colori
- Primary: `#FF1493` (Deep Pink)
- Secondary: `#8B008B` (Dark Magenta)
- Success: `#10b981` (Green)
- Error: `#ef4444` (Red)
- Warning: `#f59e0b` (Orange)
- Info: `#3b82f6` (Blue)

### Stati con Badge Colorati
- 🔵 OPEN → Blue
- 🟡 IN_PROGRESS → Yellow
- 🟢 RESOLVED → Green
- ⚪ CLOSED → Gray

### Priorità con Badge
- 🟢 LOW → Green
- 🟡 MEDIUM → Yellow
- 🟠 HIGH → Orange
- 🔴 CRITICAL → Red

---

## 🔗 Integrazione Desktop App

### Card nella Home Moderna
Posizione: Grid Row 3, Column 2

```xml
<VBox styleClass="folder-card" onMouseClicked="#openBugReport">
    <Label text="🐛" styleClass="folder-icon"/>
    <Label text="Segnala Bug" styleClass="folder-title"/>
    <Label text="Aiutaci a migliorare" styleClass="folder-desc"/>
</VBox>
```

### Controller
```java
@FXML
private void openBugReport(MouseEvent event) {
    openWebSection("🐛 Segnala Bug", "http://localhost:8080/support/report");
}
```

---

## 🚀 Come Testare

### 1. Avvia l'applicazione
```bash
./avvia-tintme.sh
```

### 2. Test Form Segnalazione

**Browser**:
```
http://localhost:8080/support/report
```

**Desktop App**:
1. Fai login
2. Clicca su card "🐛 Segnala Bug"
3. Compila il form
4. Invia

### 3. Test Pannello Admin

**Crea admin temporaneo**:
```sql
UPDATE tintme_user SET role = 'ADMIN' WHERE username = 'tuousername';
```

**Accedi al pannello**:
```
http://localhost:8080/support/admin/reports
```

O dalla desktop app:
1. Login come admin
2. Clicca card "👑 Gestione Utenti"
3. Naviga a "Segnalazioni Bug"

### 4. Test API con cURL

```bash
# Invia segnalazione
curl -X POST http://localhost:8080/support/report \
  -F "title=Test Bug" \
  -F "description=Questo è un test" \
  -F "category=BUG" \
  -F "priority=MEDIUM" \
  -F "reporterEmail=test@example.com"

# Cambia stato (richiede session admin)
curl -X POST http://localhost:8080/support/admin/reports/1/status \
  -F "status=RESOLVED" \
  --cookie "JSESSIONID=..."
```

---

## 📧 Notifiche Email (TODO - Futuro)

### Setup SMTP
Aggiungi a `application.properties`:

```properties
# Email Configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=noreply@tintme.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Email Templates
app.email.from=noreply@tintme.com
app.email.support=support@tintme.com
```

### Template Email Notifica
```html
Ciao,

La tua segnalazione #{{reportId}} è stata aggiornata:

📌 Titolo: {{title}}
🔄 Nuovo Stato: {{newStatus}}

{{#if adminNotes}}
💬 Note Admin: {{adminNotes}}
{{/if}}

Grazie per aiutarci a migliorare TINTME!

---
Team TINTME™
www.tintme.com
```

---

## 🔒 Sicurezza

### Validazioni Implementate
- ✅ Email formato valido (regex)
- ✅ Lunghezza massima campi
- ✅ Sanitizzazione input HTML
- ✅ CSRF protection (Spring Security)
- ✅ Rate limiting (TODO)
- ✅ Admin-only endpoints

### Rate Limiting Consigliato
```java
@RateLimiter(name = "bugReport", fallbackMethod = "rateLimitFallback")
@PostMapping("/support/report")
public ResponseEntity<?> submitBugReport(...) {
    // Max 5 segnalazioni per IP ogni ora
}
```

---

## 📊 Metriche e Analytics

### Query Utili per Report

```sql
-- Segnalazioni per categoria
SELECT category, COUNT(*) as count 
FROM tintme_bug_reports 
GROUP BY category 
ORDER BY count DESC;

-- Tempo medio di risoluzione
SELECT AVG(TIMESTAMPDIFF(HOUR, created_at, resolved_at)) as avg_hours
FROM tintme_bug_reports 
WHERE status = 'RESOLVED';

-- Top utenti segnalatori
SELECT u.username, COUNT(*) as reports 
FROM tintme_bug_reports br
JOIN tintme_user u ON br.user_id = u.id
GROUP BY u.username 
ORDER BY reports DESC 
LIMIT 10;

-- Segnalazioni per mese
SELECT DATE_FORMAT(created_at, '%Y-%m') as month, COUNT(*) as count
FROM tintme_bug_reports
GROUP BY month
ORDER BY month DESC;
```

---

## 🎯 Roadmap Futuri Miglioramenti

### Fase 2
- [ ] Upload screenshot/video
- [ ] Email notifiche automatiche
- [ ] Sistema di votazione bug (upvote)
- [ ] Tag personalizzati
- [ ] Assegnazione bug a sviluppatori

### Fase 3
- [ ] Integrazione GitHub Issues
- [ ] API pubblica per sviluppatori
- [ ] Widget embeddable
- [ ] App mobile dedicata
- [ ] Chatbot supporto AI

### Fase 4
- [ ] Knowledge base / FAQ
- [ ] Forum community
- [ ] Reward system per bug hunter
- [ ] Beta testing program integration

---

## 🌐 Configurazione Dominio www.tintme.com

### Quick Setup

1. **Acquista dominio**
   - Namecheap: ~€10/anno
   - Registra `tintme.com`

2. **Configura DNS**
   ```
   A    @     123.45.67.89
   A    www   123.45.67.89
   ```

3. **Deploy su server**
   ```bash
   # DigitalOcean Droplet $6/mese
   java -jar tintme-1.0.0.jar
   ```

4. **SSL con Let's Encrypt**
   ```bash
   certbot --nginx -d tintme.com -d www.tintme.com
   ```

5. **Vai su**
   ```
   https://www.tintme.com/support/report
   ```

**Guida completa**: Vedi `DOMAIN_SETUP.md`

---

## ✅ Checklist Completamento

- [x] Model tintmeBugReport creato
- [x] Repository con query methods
- [x] Controller con tutti gli endpoint
- [x] Form pubblico HTML responsive
- [x] Pannello admin con statistiche
- [x] Menu gestione tre pallini
- [x] Card in desktop app
- [x] Validazione frontend e backend
- [x] Auto-detect browser/OS
- [x] Stati e priorità colorati
- [x] Sistema notifiche AJAX
- [x] Guida configurazione dominio
- [x] Documentazione completa
- [ ] Email notifications (TODO)
- [ ] Upload immagini (TODO)
- [ ] Rate limiting (TODO)

---

## 📞 Contatti

**Per segnalare bug**: https://www.tintme.com/support/report  
**Email supporto**: support@tintme.com (TODO)  
**Documentazione**: https://docs.tintme.com (TODO)

---

**Creato da**: Gabriele Caselli, Andrea Fecondi  
**Grafica**: Tommaso Ciappi  
**Data**: 11 Dicembre 2025  
**Versione**: 1.0.0

---

*TINTME™ - Il tuo benessere emotivo* 🎨
