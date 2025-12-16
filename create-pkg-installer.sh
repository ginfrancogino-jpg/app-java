#!/bin/bash

# TINTME PKG Installer Creator
# Crea un file .pkg per installazione con doppio click

set -e

echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  📦 Creazione Installer PKG per TINTME"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""

# Variabili
APP_NAME="TINTME"
VERSION="1.0.0"
BUNDLE_ID="com.tintme.app"
BUILD_DIR="/tmp/tintme-pkg-build"
SCRIPTS_DIR="$BUILD_DIR/scripts"
PAYLOAD_DIR="$BUILD_DIR/payload"
OUTPUT_PKG=~/Desktop/TINTME-Installer.pkg

# Pulisci directory precedenti
rm -rf "$BUILD_DIR"
rm -f "$OUTPUT_PKG"

# Crea struttura
mkdir -p "$SCRIPTS_DIR"
mkdir -p "$PAYLOAD_DIR/Applications"
mkdir -p "$PAYLOAD_DIR/usr/local/tintme"

echo "📁 Copiando files..."

# Copia il progetto
cp -r . "$PAYLOAD_DIR/usr/local/tintme/"
rm -rf "$PAYLOAD_DIR/usr/local/tintme/target"
rm -rf "$PAYLOAD_DIR/usr/local/tintme/.git"
rm -rf "$PAYLOAD_DIR/usr/local/tintme/TINTME.app"

# Crea l'app bundle
echo "🎨 Creando applicazione..."
mkdir -p "$PAYLOAD_DIR/Applications/TINTME.app/Contents/MacOS"
mkdir -p "$PAYLOAD_DIR/Applications/TINTME.app/Contents/Resources"

# Script launcher dell'app
cat > "$PAYLOAD_DIR/Applications/TINTME.app/Contents/MacOS/TINTME" << 'LAUNCHER'
#!/bin/bash
cd /usr/local/tintme
./avvia-tintme.sh > /tmp/tintme.log 2>&1 &
LAUNCHER

chmod +x "$PAYLOAD_DIR/Applications/TINTME.app/Contents/MacOS/TINTME"

# Info.plist
cat > "$PAYLOAD_DIR/Applications/TINTME.app/Contents/Info.plist" << 'PLIST'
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
    <key>CFBundleShortVersionString</key>
    <string>1.0.0</string>
</dict>
</plist>
PLIST

# Copia icona
if [ -f ~/Desktop/TINTME.app/Contents/Resources/AppIcon.icns ]; then
    cp ~/Desktop/TINTME.app/Contents/Resources/AppIcon.icns \
       "$PAYLOAD_DIR/Applications/TINTME.app/Contents/Resources/"
    echo "✅ Icona copiata"
fi

# Script POST-INSTALL
echo "📝 Creando script di post-installazione..."
cat > "$SCRIPTS_DIR/postinstall" << 'POSTINSTALL'
#!/bin/bash

# Script eseguito dopo l'installazione

echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  ⚙️  Configurazione TINTME"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"

# Ottieni l'utente che ha lanciato l'installer
CURRENT_USER=$(stat -f '%Su' /dev/console)
USER_HOME=$(eval echo ~$CURRENT_USER)

# Funzione per installare Homebrew
install_homebrew() {
    echo "📦 Installando Homebrew..."
    osascript -e 'display notification "Installazione Homebrew in corso..." with title "TINTME Setup"'
    
    sudo -u $CURRENT_USER /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)" < /dev/null
    
    # Aggiungi Homebrew al PATH
    if [[ $(uname -m) == 'arm64' ]]; then
        # Mac con chip Apple Silicon (M1/M2/M3)
        echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> "$USER_HOME/.zprofile"
        eval "$(/opt/homebrew/bin/brew shellenv)"
    else
        # Mac Intel
        echo 'eval "$(/usr/local/bin/brew shellenv)"' >> "$USER_HOME/.zprofile"
        eval "$(/usr/local/bin/brew shellenv)"
    fi
}

# Verifica e installa Homebrew se necessario
if ! command -v brew &> /dev/null; then
    echo "🍺 Homebrew non trovato, installazione in corso..."
    install_homebrew
fi

# Verifica Java
if ! command -v java &> /dev/null; then
    echo "☕ Java non trovato, installazione automatica..."
    osascript -e 'display notification "Installazione Java in corso..." with title "TINTME Setup"'
    
    # Installa Java tramite Homebrew
    sudo -u $CURRENT_USER brew install --cask temurin
    
    if [ $? -ne 0 ]; then
        osascript -e 'display dialog "Errore installazione Java!\n\nInstalla manualmente da:\nhttps://adoptium.net/" buttons {"OK"} default button 1 with icon stop with title "TINTME - Errore"'
        exit 1
    fi
    
    osascript -e 'display notification "Java installato con successo!" with title "TINTME Setup" sound name "Glass"'
fi

# Verifica Maven
if ! command -v mvn &> /dev/null; then
    echo "📦 Maven non trovato, installazione automatica..."
    osascript -e 'display notification "Installazione Maven in corso..." with title "TINTME Setup"'
    
    # Installa Maven tramite Homebrew
    sudo -u $CURRENT_USER brew install maven
    
    if [ $? -ne 0 ]; then
        osascript -e 'display dialog "Errore installazione Maven!\n\nInstalla manualmente con:\nbrew install maven" buttons {"OK"} default button 1 with icon stop with title "TINTME - Errore"'
        exit 1
    fi
    
    osascript -e 'display notification "Maven installato con successo!" with title "TINTME Setup" sound name "Glass"'
fi

# Rendi eseguibili gli script
chmod +x /usr/local/tintme/*.sh

# Compila il progetto in background
echo "🔨 Compilazione progetto in corso..."
(
    cd /usr/local/tintme
    mvn clean package -DskipTests > /tmp/tintme-setup.log 2>&1
    
    if [ $? -eq 0 ]; then
        # Successo
        osascript -e 'display notification "TINTME è pronto!" with title "Installazione Completata" sound name "Glass"'
        
        # Crea alias sul Desktop
        if [ -d "$USER_HOME/Desktop" ]; then
            ln -sf "/Applications/TINTME.app" "$USER_HOME/Desktop/TINTME.app" 2>/dev/null || true
        fi
    else
        # Errore
        osascript -e 'display dialog "Errore durante la compilazione!\n\nControlla il log: /tmp/tintme-setup.log" buttons {"OK"} default button 1 with icon stop with title "TINTME - Errore"'
    fi
) &

# Mostra messaggio di benvenuto
osascript -e 'display dialog "TINTME è stato installato!\n\n⚙️  Compilazione in corso in background...\n📱 Troverai l'\''app in Applicazioni\n🖥️  Un alias verrà creato sul Desktop\n\nRiceverai una notifica quando sarà pronto!" buttons {"OK"} default button 1 with icon note with title "TINTME - Installazione"'

exit 0
POSTINSTALL

chmod +x "$SCRIPTS_DIR/postinstall"

# Crea il PKG
echo "📦 Creando file .pkg..."

pkgbuild --root "$PAYLOAD_DIR" \
         --scripts "$SCRIPTS_DIR" \
         --identifier "$BUNDLE_ID" \
         --version "$VERSION" \
         --install-location "/" \
         "$OUTPUT_PKG"

if [ $? -eq 0 ]; then
    # Pulizia
    rm -rf "$BUILD_DIR"
    
    # Mostra info
    SIZE=$(du -h "$OUTPUT_PKG" | cut -f1)
    
    echo ""
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo "  ✅ INSTALLER PKG CREATO!"
    echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
    echo ""
    echo "📦 File: $OUTPUT_PKG"
    echo "📊 Dimensione: $SIZE"
    echo ""
    echo "📤 CONDIVIDI QUESTO FILE!"
    echo ""
    echo "Il tuo amico deve:"
    echo "  1️⃣  Doppio click su TINTME-Installer.pkg"
    echo "  2️⃣  Seguire l'installazione guidata"
    echo "  3️⃣  L'app si installerà in /Applications"
    echo "  4️⃣  Verrà compilata automaticamente in background"
    echo "  5️⃣  Riceverà una notifica quando è pronta!"
    echo ""
    echo "⚠️  REQUISITI:"
    echo "  - Java 17+ (https://adoptium.net/)"
    echo "  - Maven (brew install maven)"
    echo ""
else
    echo ""
    echo "❌ Errore nella creazione del PKG!"
    exit 1
fi
