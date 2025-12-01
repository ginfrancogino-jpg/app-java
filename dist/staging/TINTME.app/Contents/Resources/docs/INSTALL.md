# 📦 Guida all'Installazione di Tintme

Questa guida ti aiuterà a installare e configurare Tintme sul tuo sistema in pochi semplici passi.

## 🎯 Installazione Automatica (Consigliata)

L'installazione automatica è il modo più semplice e veloce per iniziare. Gli script di setup installeranno automaticamente tutte le dipendenze necessarie.

### macOS

1. **Scarica il progetto**
   ```bash
   git clone [url-del-repository]
   cd tintme-java
   ```

2. **Esegui il setup automatico**
   ```bash
   ./setup.sh
   ```
   
   Lo script installerà:
   - Homebrew (se non presente)
   - Java 21 (Temurin JDK)
   - Apache Maven
   - Compilerà il progetto

3. **Avvia l'applicazione**
   ```bash
   ./run-app.sh
   ```

### Linux (Ubuntu/Debian/Fedora/Arch)

1. **Scarica il progetto**
   ```bash
   git clone [url-del-repository]
   cd tintme-java
   ```

2. **Esegui il setup automatico per Linux**
   ```bash
   ./setup-linux.sh
   ```
   
   Lo script installerà:
   - Java 21 (OpenJDK)
   - Apache Maven
   - Compilerà il progetto

3. **Avvia l'applicazione**
   ```bash
   ./run-app.sh
   ```

### Windows

1. **Scarica il progetto**
   ```batch
   git clone [url-del-repository]
   cd tintme-java
   ```

2. **Esegui il setup automatico come amministratore**
   - Click destro su `setup.bat`
   - Seleziona "Esegui come amministratore"
   
   Lo script installerà:
   - Chocolatey (package manager per Windows)
   - Java 21 (OpenJDK)
   - Apache Maven
   - Compilerà il progetto

3. **Avvia l'applicazione**
   ```batch
   run-app.bat
   ```

---

## 🛠️ Installazione Manuale

Se preferisci installare manualmente le dipendenze, segui questi passi:

### 1. Installa Java 21

#### macOS
```bash
brew install --cask temurin@21
```

#### Ubuntu/Debian
```bash
sudo apt-get update
sudo apt-get install openjdk-21-jdk
```

#### Fedora/RHEL/CentOS
```bash
sudo dnf install java-21-openjdk java-21-openjdk-devel
```

#### Windows
Scarica e installa da: https://adoptium.net/temurin/releases/

### 2. Installa Maven

#### macOS
```bash
brew install maven
```

#### Ubuntu/Debian
```bash
sudo apt-get install maven
```

#### Fedora/RHEL/CentOS
```bash
sudo dnf install maven
```

#### Windows
Scarica e installa da: https://maven.apache.org/download.cgi

### 3. Configura le variabili d'ambiente

#### macOS/Linux
Aggiungi al tuo `~/.bashrc` o `~/.zshrc`:
```bash
export JAVA_HOME="/path/to/jdk-21"
export PATH="$JAVA_HOME/bin:$PATH"
```

#### Windows
1. Apri "Variabili d'ambiente" dal Pannello di Controllo
2. Aggiungi `JAVA_HOME` con il percorso del JDK
3. Aggiungi `%JAVA_HOME%\bin` al PATH

### 4. Compila il progetto

```bash
# macOS/Linux
cd tintme-java
mvn clean package -DskipTests
cp target/tintme-1.0.0.jar app.jar
```

```batch
# Windows
cd tintme-java
mvn clean package -DskipTests
copy target\tintme-1.0.0.jar app.jar
```

### 5. Avvia l'applicazione

```bash
# macOS/Linux
./run-app.sh
```

```batch
# Windows
run-app.bat
```

---

## ✅ Verifica dell'installazione

Dopo aver eseguito il setup, verifica che tutto funzioni:

```bash
# Verifica Java
java -version
# Dovresti vedere: openjdk version "21.x.x"

# Verifica Maven
mvn -version
# Dovresti vedere: Apache Maven 3.x.x

# Verifica che app.jar esista
ls -la app.jar  # macOS/Linux
dir app.jar     # Windows
```

---

## 🆘 Risoluzione Problemi

### "java: command not found"
- Assicurati che Java 21 sia installato
- Verifica che `JAVA_HOME` sia configurato correttamente
- Riavvia il terminale dopo l'installazione

### "mvn: command not found"
- Assicurati che Maven sia installato
- Aggiungi Maven al PATH di sistema
- Riavvia il terminale dopo l'installazione

### Errori di compilazione
- Verifica di avere Java 21 (non versioni precedenti)
- Esegui `mvn clean` prima di ricompilare
- Controlla la connessione internet (Maven scarica le dipendenze)

### L'app non si avvia
- Verifica che `app.jar` esista nella directory principale
- Controlla che non ci siano altri processi Java in esecuzione
- Verifica i log di errore nel terminale

---

## 📝 Note

- **Java 21 richiesto**: Tintme richiede Java 21 o superiore
- **Connessione internet**: Necessaria per scaricare le dipendenze Maven
- **Spazio disco**: ~500 MB per Java, Maven e dipendenze
- **RAM consigliata**: Minimo 2 GB, 4 GB consigliati

---

## 📞 Supporto

Per problemi o domande:
- **Email**: gabriele@tintme.com
- **Website**: https://www.tintme.com

---

**Copyright © 2025 Gabriele. All Rights Reserved.**
