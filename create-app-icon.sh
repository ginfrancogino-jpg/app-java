#!/bin/bash

# Crea un'applicazione macOS vera e propria con icona personalizzata

APP_NAME="TINTME"
ICON_PATH="/Users/gabriele/Desktop/tintme.png"
SCRIPT_PATH="/Users/gabriele/tintme-java/avvia-tintme.sh"
DESKTOP_PATH="/Users/gabriele/Desktop"

# Crea la struttura dell'app
mkdir -p "$DESKTOP_PATH/$APP_NAME.app/Contents/MacOS"
mkdir -p "$DESKTOP_PATH/$APP_NAME.app/Contents/Resources"

# Crea lo script eseguibile
cat > "$DESKTOP_PATH/$APP_NAME.app/Contents/MacOS/$APP_NAME" << 'SCRIPT'
#!/bin/bash
cd /Users/gabriele/tintme-java
./avvia-tintme.sh
SCRIPT

chmod +x "$DESKTOP_PATH/$APP_NAME.app/Contents/MacOS/$APP_NAME"

# Crea il file Info.plist
cat > "$DESKTOP_PATH/$APP_NAME.app/Contents/Info.plist" << 'PLIST'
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

# Converti PNG in ICNS (formato icona macOS)
if [ -f "$ICON_PATH" ]; then
    # Crea iconset
    mkdir -p /tmp/AppIcon.iconset
    sips -z 16 16     "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_16x16.png
    sips -z 32 32     "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_16x16@2x.png
    sips -z 32 32     "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_32x32.png
    sips -z 64 64     "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_32x32@2x.png
    sips -z 128 128   "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_128x128.png
    sips -z 256 256   "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_128x128@2x.png
    sips -z 256 256   "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_256x256.png
    sips -z 512 512   "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_256x256@2x.png
    sips -z 512 512   "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_512x512.png
    sips -z 1024 1024 "$ICON_PATH" --out /tmp/AppIcon.iconset/icon_512x512@2x.png
    
    # Converti in ICNS
    iconutil -c icns /tmp/AppIcon.iconset -o "$DESKTOP_PATH/$APP_NAME.app/Contents/Resources/AppIcon.icns"
    
    # Pulisci
    rm -rf /tmp/AppIcon.iconset
    
    echo "✅ Icona personalizzata applicata!"
else
    echo "⚠️ Immagine $ICON_PATH non trovata"
fi

# Rimuovi il vecchio file .command se esiste
rm -f "$DESKTOP_PATH/TINTME.command"

echo "✅ App TINTME creata sul Desktop!"
echo "📱 Puoi trascinarla nel Dock per accesso rapido"
