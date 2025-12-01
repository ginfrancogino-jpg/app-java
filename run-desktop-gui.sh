#!/bin/bash

# Script per avviare Tintme in modalità Desktop GUI

echo "🖥️  Avvio Tintme Desktop GUI..."

# Configura Java 21
export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"

# Verifica JavaFX disponibilità
echo "📦 Verifica JavaFX..."

# Esegui l'applicazione desktop JavaFX usando Maven
cd /Users/gabriele/tintme-java
mvn javafx:run -Djavafx.mainClass=com.example.tintme.tintmeDesktopApp

echo "👋 Applicazione chiusa"
