#!/bin/bash

# TINTME Installer Creator - Crea un pacchetto ZIP distribuibile

set -e

echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  📦 Creazione Installer TINTME"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""

# Directory temporanea
TEMP_DIR="/tmp/tintme-installer-$(date +%s)"
mkdir -p "$TEMP_DIR"

echo "📁 Copiando progetto..."
# Copia tutto il progetto
cp -r . "$TEMP_DIR/tintme-java"

# Rimuovi file non necessari
rm -rf "$TEMP_DIR/tintme-java/target"
rm -rf "$TEMP_DIR/tintme-java/.git"
rm -rf "$TEMP_DIR/tintme-java/TINTME.app"

echo "📝 Creando script di installazione..."

# Crea script di installazione interattivo
cat > "$TEMP_DIR/INSTALLA.command" << 'INSTALLER'
#!/bin/bash

echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  🚀 INSTALLAZIONE TINTME"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""

# Rileva utente
CURRENT_USER=$(whoami)
INSTALL_DIR="/Users/$CURRENT_USER/tintme-java"
DESKTOP_DIR="/Users/$CURRENT_USER/Desktop"

# Verifica Java
if ! command -v java &> /dev/null; then
    echo "❌ Java non trovato!"
    echo "Installa Java 17+ da: https://adoptium.net/"
    read -p "Premi INVIO per uscire..."
    exit 1
fi

# Verifica Maven
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven non trovato!"
    echo "Installa Maven con: brew install maven"
    read -p "Premi INVIO per uscire..."
    exit 1
fi

# Chiedi conferma se esiste già
if [ -d "$INSTALL_DIR" ]; then
    echo "⚠️  TINTME è già installato in: $INSTALL_DIR"
    read -p "Vuoi sovrascrivere? (s/n): " -n 1 -r
    echo ""
    if [[ ! $REPLY =~ ^[Ss]$ ]]; then
        echo "❌ Installazione annullata."
        read -p "Premi INVIO per uscire..."
        exit 1
    fi
    rm -rf "$INSTALL_DIR"
fi

# Percorso dello script
SCRIPT_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"

# Copia progetto
echo "📁 Installando in: $INSTALL_DIR"
cp -r "$SCRIPT_DIR/tintme-java" "$INSTALL_DIR"

# Rendi eseguibili
chmod +x "$INSTALL_DIR"/*.sh

# Compila progetto
echo "⚙️  Compilando progetto (può richiedere qualche minuto)..."
cd "$INSTALL_DIR"
mvn clean package -DskipTests > /tmp/tintme-install.log 2>&1

if [ $? -ne 0 ]; then
    echo "❌ Errore durante la compilazione!"
    echo "Log salvato in: /tmp/tintme-install.log"
    read -p "Premi INVIO per uscire..."
    exit 1
fi

# Crea applicazione Desktop
echo "🎨 Creando icona Desktop..."
mkdir -p "$DESKTOP_DIR/TINTME.app/Contents/MacOS"
mkdir -p "$DESKTOP_DIR/TINTME.app/Contents/Resources"

# Script launcher
cat > "$DESKTOP_DIR/TINTME.app/Contents/MacOS/TINTME" << LAUNCHER
#!/bin/bash
cd "$INSTALL_DIR"
./avvia-tintme.sh > /tmp/tintme.log 2>&1 &
LAUNCHER

chmod +x "$DESKTOP_DIR/TINTME.app/Contents/MacOS/TINTME"

# Info.plist
cat > "$DESKTOP_DIR/TINTME.app/Contents/Info.plist" << PLIST
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0">
<dict>
    <key>CFBundleExecutable</key>
    <string>TINTME</string>
    <key>CFBundleIconFile</key>
    <string>AppIcon</string>
    <key>CFBundleIdentifier</key>
    <string>com.tintme.app</string>
    <key>CFBundleName</key>
    <string>TINTME</string>
    <key>CFBundlePackageType</key>
    <string>APPL</string>
    <key>CFBundleVersion</key>
    <string>1.0.0</string>
</dict>
</plist>
PLIST

# Copia icona se presente
if [ -f "$SCRIPT_DIR/app-icon.icns" ]; then
    cp "$SCRIPT_DIR/app-icon.icns" "$DESKTOP_DIR/TINTME.app/Contents/Resources/AppIcon.icns"
fi

echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  ✅ INSTALLAZIONE COMPLETATA!"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""
echo "📱 Troverai l'icona TINTME sul Desktop"
echo "🌐 Dopo l'avvio: http://localhost:8080"
echo ""
read -p "Premi INVIO per chiudere..."

INSTALLER

chmod +x "$TEMP_DIR/INSTALLA.command"

# Copia icona se esiste
if [ -f ~/Desktop/TINTME.app/Contents/Resources/AppIcon.icns ]; then
    cp ~/Desktop/TINTME.app/Contents/Resources/AppIcon.icns "$TEMP_DIR/app-icon.icns"
    echo "✅ Icona copiata"
fi

# Crea README
cat > "$TEMP_DIR/LEGGIMI.txt" << 'README'
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  TINTME™ - Installazione
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

🚀 INSTALLAZIONE SEMPLICE:

1. Fai doppio click su INSTALLA.command
2. Segui le istruzioni (compila automaticamente)
3. Troverai l'icona TINTME sul Desktop
4. Fai doppio click per avviare!

⚠️  REQUISITI:
- macOS 10.14+
- Java 17+ (https://adoptium.net/)
- Maven (brew install maven)

📧 Supporto: gabriele@tintme.com
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
README

# Crea archivio ZIP
echo "📦 Creando archivio ZIP..."
cd /tmp
OUTPUT_ZIP=~/Desktop/TINTME-Installer.zip
zip -r "$OUTPUT_ZIP" "$(basename "$TEMP_DIR")" > /dev/null

# Pulizia
rm -rf "$TEMP_DIR"

echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  ✅ INSTALLER CREATO!"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""
echo "📦 File: ~/Desktop/TINTME-Installer.zip"
echo ""
echo "📤 CONDIVIDI QUESTO FILE!"
echo ""
echo "Il tuo amico deve:"
echo "  1️⃣  Estrarre lo ZIP"
echo "  2️⃣  Doppio click su INSTALLA.command"
echo "  3️⃣  L'app si installerà automaticamente!"
echo ""
