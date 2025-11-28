# Widgetable Java Application

Widgetable is a Java-based application that allows users to create and manage widgets, as well as engage in public chat with other users. This application is built using Spring Boot and provides a user-friendly interface for both widget management and real-time communication.

## Features

- Java 21 (Temurin consigliato)
- Maven 3.9+

## Getting Started

### Prerequisites
# Imposta Java 21
export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"

# Build pulito
mvn clean package -DskipTests

# Avvio (Devtools disabilitato per evitare problemi di classloader)
mvn spring-boot:run
1. Clone the repository:
   ```
   git clone <repository-url>
   ```
Parametri principali in `src/main/resources/application.properties`.

- Devtools: `spring.devtools.restart.enabled=false`, `spring.devtools.livereload.enabled=false`
- Database H2 in-memory (console su `/h2-console`)
   ```
   cd widgetable-java
   ```
Login semplice con utente di default creato all'avvio.
- Username: `gabriele`
- Password: `2369`
- Password memorizzata con hash BCrypt (`spring-security-crypto`), ruolo `ADMIN`.
4. Run the application:
   ```
   mvn spring-boot:run
Home con griglia di card verdi cliccabili che portano ai dettagli dei widget.

### Usage

- Access the application in your web browser at `http://localhost:8080`.
- Use the main interface to manage widgets.
- Navigate to the chat section to communicate with other users.

## Credits

- Gabriele Caselli
- Andrea Fecondi

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.