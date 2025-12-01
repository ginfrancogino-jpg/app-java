# 🔒 Guida Chat Privata - Tintme

## 📋 Panoramica

La nuova funzionalità di **Chat Privata** ti permette di avere conversazioni private 1-a-1 con altri utenti utilizzando un sistema di inviti tramite link.

## ✨ Caratteristiche Principali

### 1. **Sistema di Inviti tramite Link**
- Genera un link di invito univoco da condividere con altri utenti
- Il link contiene un ID chat univoco (UUID) che identifica la conversazione
- Formato link: `TINTME-CHAT-INVITE:{chatId}:{nomeUtente}`

### 2. **Lista Contatti**
- Visualizza tutti i tuoi chat privati in una lista a sinistra
- Ogni contatto mostra l'ultimo messaggio ricevuto/inviato
- Clicca su un contatto per aprire la conversazione

### 3. **Messaggi Privati**
- Messaggi visibili solo ai due partecipanti della chat
- Persistenza completa: tutti i messaggi sono salvati nel database H2
- Cronologia messaggi: puoi vedere tutti i messaggi passati quando riapri una chat

### 4. **Interfaccia Intuitiva**
- Layout a due pannelli: contatti a sinistra, messaggi a destra
- I tuoi messaggi appaiono a destra (blu)
- I messaggi dell'altro utente appaiono a sinistra (grigio)
- Indicazione di data e ora per ogni messaggio

## 🚀 Come Usare la Chat Privata

### Passo 1: Accedi all'applicazione
```
Username: gabriele
Password: 23689
```

### Passo 2: Vai alla Tab "🔒 Chat Private"
Nella finestra principale, clicca sulla tab "🔒 Chat Private" (terza tab).

### Passo 3: Crea un Invito Chat

#### Opzione A: Generare un Link di Invito
1. Clicca sul pulsante **"Genera Link"**
2. Verrà generato un link univoco nel formato: `TINTME-CHAT-INVITE:{chatId}:{tuoUsername}`
3. Clicca su **"Copia Link"** per copiarlo negli appunti
4. Condividi il link con l'utente con cui vuoi chattare

#### Opzione B: Unirsi a una Chat Esistente
1. Ricevi il link di invito da un altro utente
2. Incolla il link nel campo "Link Chat"
3. Clicca su **"Unisciti"**
4. La chat verrà creata e apparirà nella tua lista contatti

### Passo 4: Inviare Messaggi
1. Seleziona un contatto dalla lista a sinistra
2. Scrivi il tuo messaggio nel campo in basso
3. Premi **Invio** o clicca su **"Invia"**
4. Il messaggio apparirà nella finestra di chat

## 🔧 Architettura Tecnica

### Database (H2)
```sql
-- Tabella Chat Private
CREATE TABLE tintme_private_chat_app (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chat_id VARCHAR(255) UNIQUE NOT NULL,
    user1 VARCHAR(255) NOT NULL,
    user2 VARCHAR(255) NOT NULL,
    last_message TEXT,
    last_message_time TIMESTAMP,
    created_at TIMESTAMP
);

-- Tabella Messaggi Privati
CREATE TABLE tintme_private_message (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chat_id VARCHAR(255) NOT NULL,
    sender VARCHAR(255) NOT NULL,
    receiver VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    timestamp TIMESTAMP
);
```

### Componenti Principali

#### 1. **Model Layer**
- `tintmePrivateChatApp.java`: Entità per le sessioni di chat
- `tintmePrivateMessage.java`: Entità per i messaggi

#### 2. **Repository Layer**
- `tintmePrivateChatRepository.java`: Query per le chat
  - `findByChatId()`: Trova una chat per ID
  - `findAllChatsByUsername()`: Trova tutte le chat di un utente
  - `findChatBetweenUsers()`: Trova una chat tra due utenti specifici

- `tintmePrivateMessageRepository.java`: Query per i messaggi
  - `findAllByChatIdOrderByTimestampAsc()`: Recupera messaggi ordinati per timestamp
  - `findTopByChatIdOrderByTimestampDesc()`: Recupera l'ultimo messaggio

#### 3. **Service Layer**
`tintmePrivateChatService.java` implementa la logica business:
- `generateChatLink()`: Genera un link di invito con UUID
- `createOrGetChat()`: Crea una nuova chat o recupera una esistente
- `sendMessage()`: Invia un messaggio e lo persiste
- `getChatMessages()`: Recupera la cronologia messaggi
- `getUserChats()`: Recupera tutte le chat di un utente
- `acceptChatInvite()`: Accetta un invito tramite link

#### 4. **Controller Layer (JavaFX)**
`PrivateChatController.java` gestisce l'interfaccia utente:
- Gestione generazione/copia link
- Parsing e validazione link di invito
- Caricamento lista contatti
- Invio/ricezione messaggi
- Rendering interfaccia chat

#### 5. **View Layer (FXML)**
`private-chat.fxml`: Layout dell'interfaccia
- Pannello sinistro: link generation, join chat, lista contatti
- Pannello destro: header chat, messaggi, input messaggio

## 🔐 Privacy e Sicurezza

- ✅ **Chat Private**: Solo i due partecipanti possono vedere i messaggi
- ✅ **ID Univoci**: Ogni chat ha un UUID unico impossibile da indovinare
- ✅ **Persistenza Sicura**: Tutti i dati sono salvati nel database H2
- ✅ **Validazione Link**: Il sistema verifica l'autenticità del link prima di creare la chat

## 📊 Flusso di Lavoro

```
1. Utente A genera link di invito
   ↓
2. Sistema crea chatId univoco (UUID)
   ↓
3. Utente A condivide link con Utente B
   ↓
4. Utente B incolla link e clicca "Unisciti"
   ↓
5. Sistema valida link e crea chat nel database
   ↓
6. Entrambi gli utenti vedono la chat nella loro lista contatti
   ↓
7. Utenti possono scambiarsi messaggi
   ↓
8. Messaggi sono salvati e recuperabili in qualsiasi momento
```

## 🎨 Personalizzazione UI

Le classi CSS per la chat privata sono definite in `javafx-styles.css`:
- `.private-chat-container`: Contenitore principale
- `.contact-cell`: Celle della lista contatti
- `.message-box`: Container messaggi
- `.my-message`: Messaggi inviati (allineati a destra, blu)
- `.their-message`: Messaggi ricevuti (allineati a sinistra, grigio)

## 🐛 Troubleshooting

### Problema: Non vedo la tab "Chat Private"
**Soluzione**: Riavvia l'applicazione ed effettua nuovamente il login.

### Problema: Il link non viene copiato
**Soluzione**: Assicurati di aver cliccato "Genera Link" prima di "Copia Link".

### Problema: La chat non si apre dopo aver incollato il link
**Soluzione**: 
- Verifica che il link sia nel formato corretto: `TINTME-CHAT-INVITE:{chatId}:{username}`
- Controlla che non ci siano spazi all'inizio o alla fine del link

### Problema: I messaggi non vengono salvati
**Soluzione**: Verifica che il database H2 sia in esecuzione (controlla i log di Spring Boot).

## 📝 Note Tecniche

- **Database**: H2 in-memory (i dati vengono persi al riavvio)
- **Framework**: Spring Boot 2.7.17 + JavaFX 21.0.1
- **Java**: 21.0.9
- **Build Tool**: Maven
- **WebSocket**: Usato per la comunicazione real-time (STOMP)

## 🚀 Prossimi Sviluppi Possibili

- [ ] Notifiche push per nuovi messaggi
- [ ] Indicatore "sta scrivendo..."
- [ ] Supporto per emoji
- [ ] Invio di immagini/file
- [ ] Ricerca nei messaggi
- [ ] Archiviazione chat
- [ ] Blocco utenti
- [ ] Database persistente (PostgreSQL/MySQL)

---

**Autore**: Gabriele  
**Versione**: 1.0.0  
**Data**: 30 Novembre 2025
