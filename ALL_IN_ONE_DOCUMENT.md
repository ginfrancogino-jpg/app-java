# Widgetable (with Public Chat)

Questo repository contiene una versione di "Widgetable" con le funzionalità originali più una chat pubblica e una pagina crediti.

## Struttura principale

- `src/main/java/com/example/widgetable` - codice sorgente Java
  - `App.java` - entry point Spring Boot
  - `config/WebSocketConfig.java` - configurazione STOMP/SockJS
  - `controller/MainController.java` - rotte principali (inclusa `/credits`)
  - `controller/ChatController.java` - endpoint messaggi WebSocket
  - `controller/WidgetController.java` - gestione widget
  - `service/ChatService.java` - servizio che invia/broadcast dei messaggi
  - `service/WidgetService.java` - servizio widget
  - `model/Message.java` - modello messaggi
  - `model/Widget.java` - modello widget

- `src/main/resources/templates` - template Thymeleaf
  - `index.html` - home + area chat
  - `chat.html` - pagina chat
  - `credits.html` - pagina crediti (Gabriele Caselli, Andrea Fecondi)

## Funzionalità aggiunte

- Chat pubblica via STOMP/SockJS su endpoint `/chat`.
- Messaggi pubblicati su `
/topic/messages` e inviati dal controller con prefisso applicazione `/app`.
- Pagina crediti disponibile su `/credits`.

## Come eseguire

Assicurati di avere Java 17+ e Maven installati.

Esegui:

```bash
cd /path/to/widgetable-java
mvn clean package
mvn spring-boot:run
```

Poi apri `http://localhost:8080/` per vedere l'applicazione.

## Note tecniche

- La configurazione WebSocket è in `config/WebSocketConfig.java` e usa `MessageBrokerRegistry`.
- `ChatService` fornisce `broadcastMessage(Message)` per inviare oggetti `Message` (con timestamp).
- `MainController` fornisce `/credits` che passa l'array con i nomi.

## Crediti

- Gabriele Caselli
- Andrea Fecondi
