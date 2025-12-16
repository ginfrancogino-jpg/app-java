# 🔐 Sistema di Registrazione Email e Gestione Utenti Admin

## 📋 Modifiche Implementate

### 1. Registrazione Obbligatoria con Email

#### Backend - Controller Registrazione
**File**: `src/main/java/com/tintme/controller/tintmeLoginControllerApp.java`

**Nuovi Endpoint**:
- `GET /register` - Mostra la pagina di registrazione
- `POST /register` - Gestisce la registrazione del nuovo utente

**Validazioni Implementate**:
- ✅ Email obbligatoria e validata con regex
- ✅ Email univoca (controllo duplicati)
- ✅ Username univoco (controllo duplicati)
- ✅ Password minimo 6 caratteri
- ✅ Conferma password match
- ✅ Codice invito opzionale
- ✅ Password criptata con BCrypt
- ✅ Login automatico dopo registrazione

#### Frontend - Pagina Registrazione
**File**: `src/main/resources/templates/tintme-register.html`

**Caratteristiche**:
- 🎨 Design moderno con glassmorphism
- 📧 Campo email obbligatorio con validazione HTML5
- 🔒 Indicatore forza password in tempo reale
- ✅ Validazione match password client-side
- 🎫 Campo codice invito opzionale
- 💫 Animazioni ed effetti visivi
- ⚠️ Messaggi di errore dinamici
- 📱 Design responsivo

**Campi del Form**:
1. **Username** (obbligatorio)
   - Min 3 caratteri
   - Solo lettere, numeri, underscore
   - Pattern: `[a-zA-Z0-9_]+`

2. **Email** (obbligatorio) ⭐ NUOVO
   - Validazione HTML5 `type="email"`
   - Formato: `nome@dominio.ext`

3. **Password** (obbligatoria)
   - Min 6 caratteri
   - Barra di forza dinamica

4. **Conferma Password** (obbligatoria)
   - Validazione match in tempo reale

5. **Codice Invito** (opzionale)
   - Per utenti invitati da altri

---

### 2. Pannello Admin per Gestione Ruoli

#### Backend - Controller Admin
**File**: `src/main/java/com/tintme/controller/tintmeAdminUserController.java`

**Endpoint REST API**:

```java
GET /admin/users
```
- Mostra il pannello di gestione utenti
- Accesso solo per utenti con ruolo `ADMIN`
- Lista di tutti gli utenti registrati

```java
POST /admin/users/{userId}/role
```
- Cambia il ruolo di un utente
- Parametro: `role` (USER, ADMIN, BETA_TESTER, MODERATOR)
- Validazione sicurezza admin
- Risposta JSON con successo/errore

```java
DELETE /admin/users/{userId}
```
- Elimina un utente dal sistema
- Previene auto-eliminazione dell'admin
- Validazione sicurezza admin

**Ruoli Supportati**:
- 👤 **USER** - Utente standard
- 👑 **ADMIN** - Amministratore (accesso pannello)
- 🛡️ **MODERATOR** - Moderatore (futuro: moderazione contenuti)
- 🧪 **BETA_TESTER** - Beta Tester (futuro: funzionalità early access)

#### Frontend - Interfaccia Admin
**File**: `src/main/resources/templates/tintme-admin-users.html`

**Caratteristiche**:
- 📊 Tabella utenti con tutte le informazioni
- 🖼️ Avatar utente
- 📧 Email visibile
- 🏷️ Badge ruolo colorato con gradiente
- 📅 Data di registrazione
- ⋮ **Menu tre pallini** per ogni utente

**Menu Dropdown**:
Cliccando sui tre pallini (`⋮`) accanto a ogni utente:
- 👑 Rendi Admin
- 🛡️ Rendi Moderatore
- 🧪 Rendi Beta Tester
- 👤 Rendi Utente Standard
- 🗑️ Elimina Utente

**Funzionalità JavaScript**:
- Toggle menu al click
- Chiamate AJAX per cambio ruolo
- Conferma eliminazione utente
- Sistema di notifiche success/error
- Aggiornamento badge ruolo in tempo reale
- Chiusura menu al click fuori

**Badge Ruoli con Gradiente**:
- ADMIN: `#FF1493` → `#FFA500` (rosa-arancio)
- MODERATOR: `#9B59B6` → `#E91E63` (viola-fucsia)
- BETA_TESTER: `#FF6B9D` → `#C44569` (rosa chiaro-scuro)
- USER: `#95A5A6` → `#7F8C8D` (grigio)

---

### 3. Integrazione Desktop - Card Admin

#### Interfaccia Desktop
**File**: `src/main/resources/fxml/modern-home.fxml`

**Nuova Card**:
- Posizione: GridPane row 3, column 1
- Icona: 👑
- Titolo: "Gestione Utenti"
- Descrizione: "Pannello Admin"
- Classe CSS: `folder-card-admin`
- Visibilità: Solo per amministratori

#### Controller Desktop
**File**: `src/main/java/com/tintme/desktop/ModernHomeController.java`

**Nuovi Metodi**:

```java
public void setUserRole(String role)
```
- Imposta il ruolo dell'utente corrente
- Mostra/nasconde la card admin automaticamente
- Solo utenti con ruolo `ADMIN` vedono la card

```java
private void openAdminPanel(MouseEvent event)
```
- Apre il pannello admin in WebView
- URL: `http://localhost:8080/admin/users`
- Navigazione tramite click sulla card

**Integrazione Login**:
**File**: `src/main/java/com/tintme/desktop/LoginController.java`

```java
modernController.setUserRole(user.getRole());
```
- Chiamata aggiunta dopo login
- Passa il ruolo al controller home
- Abilita la card admin se ADMIN

#### Stili CSS
**File**: `src/main/resources/css/modern-theme.css`

**Nuova Classe**:
```css
.folder-card-admin
```
- Gradiente: `#FF1493` → `#8B008B` (fucsia-viola)
- Effetto glow al hover
- Scala 1.08x al passaggio mouse
- Ombra rosa brillante

---

## 🎯 Flusso Completo

### Registrazione Nuovo Utente
1. Utente visita `/login`
2. Clicca su "Registrati"
3. Compila form con **email obbligatoria**
4. Backend valida email univoca
5. Password criptata con BCrypt
6. Utente salvato con ruolo `USER`
7. Login automatico
8. Redirect a home moderna

### Gestione Utenti da Admin
1. Admin fa login
2. Vede card "👑 Gestione Utenti" in home
3. Clicca sulla card
4. Si apre pannello `/admin/users`
5. Visualizza lista completa utenti
6. Clicca sui tre pallini (`⋮`) accanto a utente
7. Seleziona ruolo dal menu dropdown
8. Sistema invia POST a `/admin/users/{id}/role`
9. Backend valida e aggiorna ruolo
10. Badge si aggiorna automaticamente
11. Notifica di successo

### Eliminazione Utente
1. Admin clicca su "🗑️ Elimina Utente"
2. Conferma popup JavaScript
3. DELETE a `/admin/users/{id}`
4. Riga utente rimossa dalla tabella
5. Notifica di successo

---

## 🔒 Sicurezza Implementata

### Validazione Backend
- ✅ Controllo ruolo ADMIN per ogni operazione
- ✅ Validazione email con regex
- ✅ Controllo unicità email e username
- ✅ Password criptata (BCrypt)
- ✅ Prevenzione auto-eliminazione admin
- ✅ Validazione ruoli consentiti

### Validazione Frontend
- ✅ HTML5 validation (required, type, pattern)
- ✅ JavaScript password match
- ✅ Conferma eliminazione utente
- ✅ AJAX error handling

---

## 📁 File Modificati/Creati

### Nuovi File
1. ✨ `src/main/resources/templates/tintme-register.html` (406 righe)
2. ✨ `src/main/java/com/tintme/controller/tintmeAdminUserController.java` (158 righe)
3. ✨ `src/main/resources/templates/tintme-admin-users.html` (406 righe)

### File Modificati
1. 📝 `src/main/java/com/tintme/controller/tintmeLoginControllerApp.java`
2. 📝 `src/main/java/com/tintme/desktop/ModernHomeController.java`
3. 📝 `src/main/java/com/tintme/desktop/LoginController.java`
4. 📝 `src/main/resources/fxml/modern-home.fxml`
5. 📝 `src/main/resources/css/modern-theme.css`
6. 📝 `src/main/java/com/tintme/model/tintmeUserApp.java` (commento ruoli)

---

## 🚀 Come Testare

### 1. Test Registrazione
```
1. Avvia l'app: ./avvia-tintme.sh
2. Vai su http://localhost:8080/register
3. Compila form (prova senza email → errore)
4. Compila form completo con email
5. Verifica login automatico
6. Controlla database: email presente
```

### 2. Test Pannello Admin
```
1. Crea utente admin nel database:
   UPDATE tintme_user SET role = 'ADMIN' WHERE username = 'tuousername'
2. Fai login desktop con quell'utente
3. Verifica card "👑 Gestione Utenti" visibile
4. Clicca sulla card
5. Verifica lista utenti
6. Testa menu tre pallini
7. Cambia ruolo di un utente
8. Verifica badge aggiornato
```

### 3. Test Validazione Email
```
1. Prova email duplicata → errore
2. Prova formato email invalido → errore HTML5
3. Prova registrazione senza email → errore backend
4. Verifica unicità nel database
```

---

## 📊 Database

### Campo Email in tintmeUserApp
```java
@Column(nullable = false, unique = true)
private String email;
```

**Esistente**: Il campo era già presente nel modello
**Modificato**: Ora obbligatorio nella registrazione web

### Ruoli Disponibili
```java
private String role; // USER, ADMIN, BETA_TESTER, MODERATOR
```

---

## 🎨 Design Pattern Utilizzati

1. **MVC**: Separazione controller/view/model
2. **REST API**: Endpoint JSON per admin
3. **Progressive Enhancement**: HTML5 validation + JS enhancement
4. **Responsive Design**: Adaptive layout
5. **Security by Design**: Validazione multipla livelli

---

## ✅ Completato

- [x] Pagina registrazione con email obbligatoria
- [x] Validazione email frontend e backend
- [x] Controller admin con REST API
- [x] Interfaccia pannello admin
- [x] Menu tre pallini per gestione ruoli
- [x] Card admin in home desktop (visibile solo ad admin)
- [x] Integrazione setUserRole nel login
- [x] Stili CSS per card admin
- [x] Sistema notifiche success/error
- [x] Prevenzione auto-eliminazione admin

---

## 🔮 Possibili Miglioramenti Futuri

1. **Email Verification**: Invio email conferma registrazione
2. **Password Reset**: Recupero password via email
3. **Batch Operations**: Gestione multipla utenti contemporaneamente
4. **Filtri e Ricerca**: Cerca utenti per nome, email, ruolo
5. **Paginazione**: Per grandi numeri di utenti
6. **Audit Log**: Traccia modifiche ruoli con timestamp
7. **Permessi Granulari**: MODERATOR e BETA_TESTER con funzionalità specifiche
8. **2FA**: Autenticazione a due fattori
9. **Avatar Upload**: Gestione immagini profilo da admin
10. **Export CSV**: Esporta lista utenti

---

**Autore**: Sistema TINTME™  
**Data**: 2025  
**Versione**: 1.0.0
