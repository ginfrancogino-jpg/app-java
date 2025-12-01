#!/bin/bash

# Script di setup automatico per Tintme
# Questo script installa automaticamente tutte le dipendenze necessarie

set -e

echo "🔧 Setup di Tintme - Installazione dipendenze..."
echo ""

# Colori per output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Funzione per installare Homebrew se necessario
install_homebrew() {
    if ! command -v brew &> /dev/null; then
        echo -e "${YELLOW}📦 Homebrew non trovato. Installazione in corso...${NC}"
        /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
        
        # Configura PATH per Homebrew
        if [[ $(uname -m) == 'arm64' ]]; then
            echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
            eval "$(/opt/homebrew/bin/brew shellenv)"
        else
            echo 'eval "$(/usr/local/bin/brew shellenv)"' >> ~/.zprofile
            eval "$(/usr/local/bin/brew shellenv)"
        fi
        echo -e "${GREEN}✅ Homebrew installato${NC}"
    else
        echo -e "${GREEN}✅ Homebrew già installato${NC}"
    fi
}

# Funzione per installare Java 21
install_java() {
    if ! command -v java &> /dev/null || [[ $(java -version 2>&1 | grep -oP 'version "?\K[0-9]+' | head -1) -lt 21 ]]; then
        echo -e "${YELLOW}☕ Java 21 non trovato. Installazione in corso...${NC}"
        brew install --cask temurin@21
        
        # Configura JAVA_HOME
        export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
        export PATH="$JAVA_HOME/bin:$PATH"
        
        # Aggiungi al profilo shell
        if ! grep -q "JAVA_HOME.*temurin-21" ~/.zshrc 2>/dev/null; then
            echo 'export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"' >> ~/.zshrc
            echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.zshrc
        fi
        
        echo -e "${GREEN}✅ Java 21 installato${NC}"
    else
        echo -e "${GREEN}✅ Java già installato${NC}"
        export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
        export PATH="$JAVA_HOME/bin:$PATH"
    fi
}

# Funzione per installare Maven
install_maven() {
    if ! command -v mvn &> /dev/null; then
        echo -e "${YELLOW}📦 Maven non trovato. Installazione in corso...${NC}"
        brew install maven
        echo -e "${GREEN}✅ Maven installato${NC}"
    else
        echo -e "${GREEN}✅ Maven già installato${NC}"
    fi
}

# Funzione per compilare il progetto
build_project() {
    echo ""
    echo -e "${YELLOW}🔨 Compilazione del progetto...${NC}"
    
    # Pulisci e compila
    mvn clean package -DskipTests
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✅ Progetto compilato con successo${NC}"
        
        # Copia il JAR nella root del progetto
        if [ -f "target/tintme-1.0.0.jar" ]; then
            cp target/tintme-1.0.0.jar app.jar
            echo -e "${GREEN}✅ app.jar creato${NC}"
        fi
    else
        echo -e "${RED}❌ Errore durante la compilazione${NC}"
        exit 1
    fi
}

# Esecuzione installazione
echo "Controllo dipendenze su macOS..."
echo ""

# 1. Installa Homebrew
install_homebrew

# 2. Installa Java 21
install_java

# 3. Installa Maven
install_maven

# 4. Verifica versioni
echo ""
echo "📋 Versioni installate:"
echo "  Java: $(java -version 2>&1 | head -n 1)"
echo "  Maven: $(mvn -version | head -n 1)"
echo ""

# 5. Compila il progetto
build_project

echo ""
echo -e "${GREEN}🎉 Setup completato con successo!${NC}"
echo ""
echo "Per avviare l'applicazione, esegui:"
echo "  ./run-app.sh"
echo ""
