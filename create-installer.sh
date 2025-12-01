#!/bin/bash

# Script per creare un installer completo di Tintme
# Crea un file .dmg pronto per la distribuzione

set -e

echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  📦 Creazione Installer di TINTME"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""

# Colori
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m'

APP_NAME="TINTME"
VERSION="1.0.0"
DMG_NAME="${APP_NAME}-${VERSION}-Installer.dmg"
DIST_DIR="dist"
STAGING_DIR="${DIST_DIR}/staging"

# Verifica che app.jar esista
if [ ! -f "app.jar" ]; then
    echo -e "${RED}❌ app.jar non trovato!${NC}"
    echo "Esegui prima ./setup.sh per compilare il progetto"
    exit 1
fi

# Pulizia e creazione directory
echo -e "${YELLOW}🗑️  Pulizia directory precedenti...${NC}"
rm -rf "$DIST_DIR"
mkdir -p "$STAGING_DIR"

# Copia file necessari
echo -e "${YELLOW}📋 Copia file necessari...${NC}"

# Copia TINTME.app
cp -R TINTME.app "$STAGING_DIR/"

# Copia app.jar e tutti i file dentro TINTME.app/Contents/Resources
cp app.jar "$STAGING_DIR/TINTME.app/Contents/Resources/"
cp pom.xml "$STAGING_DIR/TINTME.app/Contents/Resources/"

# Copia il codice sorgente dentro l'app per compilazione standalone
if [ -d "src" ]; then
    cp -R src "$STAGING_DIR/TINTME.app/Contents/Resources/"
fi

# Copia la documentazione dentro l'app
mkdir -p "$STAGING_DIR/TINTME.app/Contents/Resources/docs"
cp README.md "$STAGING_DIR/TINTME.app/Contents/Resources/docs/" 2>/dev/null || true
cp INSTALL.md "$STAGING_DIR/TINTME.app/Contents/Resources/docs/" 2>/dev/null || true
cp LICENSE.md "$STAGING_DIR/TINTME.app/Contents/Resources/docs/" 2>/dev/null || true
cp COPYRIGHT.md "$STAGING_DIR/TINTME.app/Contents/Resources/docs/" 2>/dev/null || true
cp PRIVACY_POLICY.md "$STAGING_DIR/TINTME.app/Contents/Resources/docs/" 2>/dev/null || true
cp TERMS_OF_SERVICE.md "$STAGING_DIR/TINTME.app/Contents/Resources/docs/" 2>/dev/null || true

# Crea un README visibile quando si apre il contenuto dell'app
cat > "$STAGING_DIR/TINTME.app/Contents/Resources/docs/LEGGIMI.txt" << 'EOF'
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  TINTME™ - Benvenuto!
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Copyright © 2025 Gabriele. All Rights Reserved.

🎉 INSTALLAZIONE COMPLETATA!

Hai già tutto il necessario. Basta un doppio click su TINTME.app!

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  🚀 COME USARE TINTME
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

1. Doppio click su TINTME.app
2. Al primo avvio, l'app installerà automaticamente:
   - Java 21 (se necessario)
   - Maven (se necessario)
   - Compilerà il progetto (se necessario)
3. Vedrai delle notifiche durante il setup
4. L'interfaccia desktop si aprirà automaticamente!

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📱 SUGGERIMENTO
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Trascina TINTME.app nella cartella Applicazioni
per un accesso ancora più facile!

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📖 DOCUMENTAZIONE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Tutti i documenti sono in questa cartella:
- README.md: Documentazione completa
- INSTALL.md: Istruzioni dettagliate
- LICENSE.md: Termini di licenza
- COPYRIGHT.md: Informazioni sul copyright

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📞 SUPPORTO
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Email: gabriele@tintme.com
Web: https://www.tintme.com

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
EOF

# Crea un README per l'installer
cat > "$STAGING_DIR/LEGGIMI.txt" << 'EOF'
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  TINTME™ - Installazione
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Copyright © 2025 Gabriele. All Rights Reserved.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  🚀 INSTALLAZIONE ULTRA-RAPIDA (1 CLICK!)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

SEMPLICISSIMO - Come installare un'app dall'App Store:
──────────────────────────────────────────────────────

1. Estrai questo file ZIP
2. Doppio click su TINTME.app
3. FATTO! 🎉

L'app installerà AUTOMATICAMENTE tutto ciò che serve:
✅ Java 21 (se mancante)
✅ Maven (se mancante)
✅ Compilerà il progetto
✅ Si avvierà automaticamente

Vedrai delle notifiche durante il setup automatico.
La prima volta potrebbe richiedere qualche minuto.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📱 AGGIUNGERE AL DOCK (Opzionale)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

1. Trascina TINTME.app nella cartella Applicazioni
2. Trascina dalla cartella Applicazioni al Dock
3. Avvia con un click dal Dock!

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  💡 METODI ALTERNATIVI
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Se preferisci usare il terminale:

macOS/Linux:
  ./setup.sh
  ./run-app.sh

Linux (Ubuntu/Debian/Fedora/Arch):
  ./setup-linux.sh
  ./run-app.sh

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  🔍 VERIFICA FUNZIONAMENTO
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Dopo l'avvio, l'app sarà disponibile su:
👉 http://localhost:8080

Vedrai una notifica quando l'app è pronta!

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📖 DOCUMENTAZIONE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

- README.md: Documentazione completa delle funzionalità
- INSTALL.md: Istruzioni dettagliate di installazione
- LICENSE.md: Termini di licenza
- COPYRIGHT.md: Informazioni sul copyright

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  🆘 RISOLUZIONE PROBLEMI
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Se l'app non si avvia:
- Controlla il file /tmp/tintme-launch.log per i dettagli
- Assicurati di avere una connessione internet attiva
- Su macOS: Preferenze > Privacy > Autorizza l'app

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  📞 SUPPORTO
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

Email: gabriele@tintme.com
Web: https://www.tintme.com

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

EOF

# Rendi eseguibili gli script
chmod +x "$STAGING_DIR/TINTME.app/Contents/MacOS/TINTME"

echo -e "${GREEN}✅ File copiati${NC}"

# Crea il ZIP solo con TINTME.app
if [[ "$OSTYPE" == "darwin"* ]]; then
    echo ""
    echo -e "${YELLOW}📦 Creazione archivio ZIP...${NC}"
    
    # Rimuovi ZIP esistente
    ZIP_NAME="${APP_NAME}-${VERSION}.zip"
    rm -f "$DIST_DIR/$ZIP_NAME"
    
    # Crea il ZIP direttamente con TINTME.app (senza cartella contenitore)
    cd "$STAGING_DIR"
    zip -r "../../$DIST_DIR/$ZIP_NAME" TINTME.app -x "*.DS_Store"
    cd ../..
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✅ ZIP creato: $DIST_DIR/$ZIP_NAME${NC}"
        
        # Mostra dimensione
        SIZE=$(du -h "$DIST_DIR/$ZIP_NAME" | cut -f1)
        echo -e "${GREEN}📊 Dimensione: $SIZE${NC}"
    else
        echo -e "${RED}❌ Errore nella creazione del ZIP${NC}"
        exit 1
    fi
else
    # Per Linux/Windows crea un tar.gz
    echo ""
    echo -e "${YELLOW}📦 Creazione archivio tar.gz...${NC}"
    
    TAR_NAME="${APP_NAME}-${VERSION}-Installer.tar.gz"
    tar -czf "$DIST_DIR/$TAR_NAME" -C "$STAGING_DIR" .
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✅ Archivio creato: $DIST_DIR/$TAR_NAME${NC}"
        
        # Mostra dimensione
        SIZE=$(du -h "$DIST_DIR/$TAR_NAME" | cut -f1)
        echo -e "${GREEN}📊 Dimensione: $SIZE${NC}"
    else
        echo -e "${RED}❌ Errore nella creazione dell'archivio${NC}"
        exit 1
    fi
fi

echo ""
echo -e "${GREEN}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
echo -e "${GREEN}  🎉 Installer creato con successo!${NC}"
echo -e "${GREEN}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
echo ""
echo "Cartella di output: $DIST_DIR/"
echo ""
echo "Puoi ora distribuire questo file agli utenti!"
echo ""
