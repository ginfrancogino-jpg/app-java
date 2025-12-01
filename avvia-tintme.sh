#!/bin/bash

# Script di avvio TINTME Desktop App
# © 2025 Gabriele - TINTME™

echo "🚀 Avvio TINTME Desktop Application..."
echo ""

# Vai alla directory del progetto
cd "$(dirname "$0")"

# Verifica se Maven è installato
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven non trovato. Installa Maven per continuare."
    exit 1
fi

# Controlla se la porta 8080 è già in uso
if lsof -Pi :8080 -sTCP:LISTEN -t >/dev/null ; then
    echo "⚠️  La porta 8080 è già in uso."
    echo "🔄 Arresto del processo esistente..."
    lsof -ti:8080 | xargs kill -9 2>/dev/null
    sleep 2
fi

echo "✨ Avvio server e applicazione desktop..."
echo ""

# Avvia l'applicazione
mvn spring-boot:run
