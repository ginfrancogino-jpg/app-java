#!/bin/bash

# Script per avviare Tintme Desktop GUI

echo "🚀 Avvio interfaccia desktop di TINTME..."

# Configura Java 21
export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"

# Esegui l'applicazione desktop JavaFX
java -cp app.jar com.tintme.JavaFXApplication

echo "👋 Applicazione chiusa"
