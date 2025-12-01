#!/bin/bash

# Script di setup automatico per Tintme su Linux
# Questo script installa automaticamente tutte le dipendenze necessarie

set -e

echo "🔧 Setup di Tintme - Installazione dipendenze..."
echo ""

# Colori per output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Rileva la distribuzione Linux
if [ -f /etc/os-release ]; then
    . /etc/os-release
    DISTRO=$ID
else
    echo -e "${RED}❌ Impossibile rilevare la distribuzione Linux${NC}"
    exit 1
fi

# Funzione per installare Java 21
install_java() {
    if ! command -v java &> /dev/null || [[ $(java -version 2>&1 | grep -oP 'version "?\K[0-9]+' | head -1) -lt 21 ]]; then
        echo -e "${YELLOW}☕ Java 21 non trovato. Installazione in corso...${NC}"
        
        case $DISTRO in
            ubuntu|debian)
                sudo apt-get update
                sudo apt-get install -y openjdk-21-jdk
                ;;
            fedora|rhel|centos)
                sudo dnf install -y java-21-openjdk java-21-openjdk-devel
                ;;
            arch|manjaro)
                sudo pacman -S --noconfirm jdk21-openjdk
                ;;
            *)
                echo -e "${RED}❌ Distribuzione non supportata. Installa manualmente Java 21.${NC}"
                exit 1
                ;;
        esac
        
        # Configura JAVA_HOME
        JAVA_PATH=$(dirname $(dirname $(readlink -f $(which java))))
        export JAVA_HOME="$JAVA_PATH"
        export PATH="$JAVA_HOME/bin:$PATH"
        
        # Aggiungi al profilo shell
        if [ -f ~/.bashrc ] && ! grep -q "JAVA_HOME" ~/.bashrc; then
            echo "export JAVA_HOME=\"$JAVA_PATH\"" >> ~/.bashrc
            echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.bashrc
        fi
        
        if [ -f ~/.zshrc ] && ! grep -q "JAVA_HOME" ~/.zshrc; then
            echo "export JAVA_HOME=\"$JAVA_PATH\"" >> ~/.zshrc
            echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.zshrc
        fi
        
        echo -e "${GREEN}✅ Java 21 installato${NC}"
    else
        echo -e "${GREEN}✅ Java già installato${NC}"
        JAVA_PATH=$(dirname $(dirname $(readlink -f $(which java))))
        export JAVA_HOME="$JAVA_PATH"
        export PATH="$JAVA_HOME/bin:$PATH"
    fi
}

# Funzione per installare Maven
install_maven() {
    if ! command -v mvn &> /dev/null; then
        echo -e "${YELLOW}📦 Maven non trovato. Installazione in corso...${NC}"
        
        case $DISTRO in
            ubuntu|debian)
                sudo apt-get install -y maven
                ;;
            fedora|rhel|centos)
                sudo dnf install -y maven
                ;;
            arch|manjaro)
                sudo pacman -S --noconfirm maven
                ;;
            *)
                echo -e "${RED}❌ Distribuzione non supportata. Installa manualmente Maven.${NC}"
                exit 1
                ;;
        esac
        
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
echo "Controllo dipendenze su Linux ($DISTRO)..."
echo ""

# 1. Installa Java 21
install_java

# 2. Installa Maven
install_maven

# 3. Verifica versioni
echo ""
echo "📋 Versioni installate:"
echo "  Java: $(java -version 2>&1 | head -n 1)"
echo "  Maven: $(mvn -version | head -n 1)"
echo ""

# 4. Compila il progetto
build_project

echo ""
echo -e "${GREEN}🎉 Setup completato con successo!${NC}"
echo ""
echo "Per avviare l'applicazione, esegui:"
echo "  ./run-app.sh"
echo ""
