#!/bin/bash

# TINTME Windows Installer Creator
# Crea un installer .exe per Windows con installazione automatica

set -e

echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  📦 Creazione Installer per WINDOWS"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""

# Variabili
APP_NAME="TINTME"
VERSION="1.0.0"
BUILD_DIR="/tmp/tintme-windows-build"
OUTPUT_DIR=~/Desktop

# Pulisci directory precedenti
rm -rf "$BUILD_DIR"
mkdir -p "$BUILD_DIR"

echo "📁 Copiando progetto..."
# Copia il progetto
cp -r . "$BUILD_DIR/tintme-java"
rm -rf "$BUILD_DIR/tintme-java/target"
rm -rf "$BUILD_DIR/tintme-java/.git"
rm -rf "$BUILD_DIR/tintme-java/.vscode"
rm -rf "$BUILD_DIR/tintme-java/TINTME.app"
rm -rf "$BUILD_DIR/tintme-java/dist"

echo "📝 Creando script di installazione Windows..."

# Script PowerShell per l'installazione
cat > "$BUILD_DIR/install.ps1" << 'POWERSHELL'
# TINTME Installer per Windows
# Installa automaticamente Java, Maven e TINTME

Write-Host "════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "  🚀 INSTALLAZIONE TINTME PER WINDOWS" -ForegroundColor Cyan
Write-Host "════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

# Funzione per verificare se un comando existe
function Test-Command {
    param($Command)
    try {
        if (Get-Command $Command -ErrorAction Stop) { return $true }
    } catch { return $false }
}

# Funzione per scaricare file
function Download-File {
    param($Url, $Output)
    Write-Host "📥 Scaricando: $Output" -ForegroundColor Yellow
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
    Invoke-WebRequest -Uri $Url -OutFile $Output -UseBasicParsing
}

# Directory di installazione
$InstallDir = "$env:ProgramFiles\TINTME"
$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path

Write-Host "📂 Directory installazione: $InstallDir" -ForegroundColor Green
Write-Host ""

# Verifica ed installa Chocolatey (package manager per Windows)
if (-not (Test-Command choco)) {
    Write-Host "🍫 Installazione Chocolatey (package manager)..." -ForegroundColor Yellow
    Set-ExecutionPolicy Bypass -Scope Process -Force
    [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072
    Invoke-Expression ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
    
    # Aggiorna PATH
    $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
    
    Write-Host "✅ Chocolatey installato!" -ForegroundColor Green
} else {
    Write-Host "✅ Chocolatey già presente" -ForegroundColor Green
}

# Verifica ed installa Java
if (-not (Test-Command java)) {
    Write-Host "☕ Installazione Java 17..." -ForegroundColor Yellow
    choco install temurin17 -y --no-progress
    
    # Aggiorna PATH
    $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
    
    if (Test-Command java) {
        Write-Host "✅ Java installato!" -ForegroundColor Green
    } else {
        Write-Host "❌ Errore installazione Java!" -ForegroundColor Red
        Write-Host "Installa manualmente da: https://adoptium.net/" -ForegroundColor Yellow
        pause
        exit 1
    }
} else {
    $javaVersion = java -version 2>&1 | Select-Object -First 1
    Write-Host "✅ Java già presente: $javaVersion" -ForegroundColor Green
}

# Verifica ed installa Maven
if (-not (Test-Command mvn)) {
    Write-Host "📦 Installazione Maven..." -ForegroundColor Yellow
    choco install maven -y --no-progress
    
    # Aggiorna PATH
    $env:Path = [System.Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [System.Environment]::GetEnvironmentVariable("Path","User")
    
    if (Test-Command mvn) {
        Write-Host "✅ Maven installato!" -ForegroundColor Green
    } else {
        Write-Host "❌ Errore installazione Maven!" -ForegroundColor Red
        Write-Host "Installa manualmente con: choco install maven" -ForegroundColor Yellow
        pause
        exit 1
    }
} else {
    $mavenVersion = mvn -version | Select-Object -First 1
    Write-Host "✅ Maven già presente: $mavenVersion" -ForegroundColor Green
}

Write-Host ""
Write-Host "📁 Installazione TINTME..." -ForegroundColor Yellow

# Crea directory di installazione
if (Test-Path $InstallDir) {
    Write-Host "⚠️  TINTME già installato. Rimuovo versione precedente..." -ForegroundColor Yellow
    Remove-Item -Path $InstallDir -Recurse -Force
}

New-Item -ItemType Directory -Force -Path $InstallDir | Out-Null

# Copia i file
Copy-Item -Path "$ScriptDir\tintme-java\*" -Destination $InstallDir -Recurse -Force

Write-Host "✅ File copiati in: $InstallDir" -ForegroundColor Green

# Compila il progetto
Write-Host ""
Write-Host "🔨 Compilazione progetto (può richiedere qualche minuto)..." -ForegroundColor Yellow
Set-Location $InstallDir

$compileOutput = mvn clean package -DskipTests 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Compilazione completata!" -ForegroundColor Green
} else {
    Write-Host "❌ Errore durante la compilazione!" -ForegroundColor Red
    Write-Host $compileOutput
    pause
    exit 1
}

# Crea script di avvio sul Desktop
$DesktopPath = [Environment]::GetFolderPath("Desktop")
$ShortcutPath = "$DesktopPath\TINTME.bat"

Write-Host ""
Write-Host "🎨 Creazione collegamento sul Desktop..." -ForegroundColor Yellow

$BatchContent = @"
@echo off
title TINTME
cd /d "$InstallDir"
echo ════════════════════════════════════════════════
echo   🚀 AVVIO TINTME
echo ════════════════════════════════════════════════
echo.
echo 📱 Avvio server Spring Boot...
echo 🌐 L'app sarà disponibile su: http://localhost:8080
echo.
echo ⚠️  NON CHIUDERE QUESTA FINESTRA!
echo.

REM Avvia l'applicazione
call run-app.bat

pause
"@

Set-Content -Path $ShortcutPath -Value $BatchContent -Encoding ASCII

Write-Host "✅ Collegamento creato: $ShortcutPath" -ForegroundColor Green

# Crea anche icona nel Menu Start
$StartMenuPath = "$env:ProgramData\Microsoft\Windows\Start Menu\Programs"
$StartMenuShortcut = "$StartMenuPath\TINTME.lnk"

$WScriptShell = New-Object -ComObject WScript.Shell
$Shortcut = $WScriptShell.CreateShortcut($StartMenuShortcut)
$Shortcut.TargetPath = $ShortcutPath
$Shortcut.WorkingDirectory = $InstallDir
$Shortcut.Description = "TINTME Social App"
$Shortcut.Save()

Write-Host "✅ Icona aggiunta al Menu Start" -ForegroundColor Green

Write-Host ""
Write-Host "════════════════════════════════════════════════" -ForegroundColor Green
Write-Host "  ✅ INSTALLAZIONE COMPLETATA!" -ForegroundColor Green
Write-Host "════════════════════════════════════════════════" -ForegroundColor Green
Write-Host ""
Write-Host "📱 Troverai l'icona TINTME.bat sul Desktop" -ForegroundColor Cyan
Write-Host "📂 Menu Start > TINTME" -ForegroundColor Cyan
Write-Host "🌐 Dopo l'avvio: http://localhost:8080" -ForegroundColor Cyan
Write-Host ""
Write-Host "Premi un tasto per chiudere..." -ForegroundColor Yellow
pause
POWERSHELL

# Crea script batch wrapper
cat > "$BUILD_DIR/INSTALLA-TINTME.bat" << 'BATCH'
@echo off
title TINTME Installer

echo ════════════════════════════════════════════════
echo   INSTALLAZIONE TINTME
echo ════════════════════════════════════════════════
echo.
echo Richiede privilegi di amministratore...
echo.

REM Verifica privilegi amministratore
net session >nul 2>&1
if %errorLevel% == 0 (
    echo ✅ Privilegi amministratore confermati
    echo.
    
    REM Esegui lo script PowerShell
    PowerShell -NoProfile -ExecutionPolicy Bypass -File "%~dp0install.ps1"
    
) else (
    echo ❌ ERRORE: Servono privilegi amministratore!
    echo.
    echo Fai click destro su questo file e seleziona:
    echo "Esegui come amministratore"
    echo.
    pause
    exit /b 1
)
BATCH

# Crea README
cat > "$BUILD_DIR/LEGGIMI.txt" << 'README'
════════════════════════════════════════════════════════════════
  TINTME™ - Installazione per WINDOWS
════════════════════════════════════════════════════════════════

🚀 INSTALLAZIONE AUTOMATICA:

1. Fai CLICK DESTRO su "INSTALLA-TINTME.bat"
2. Seleziona "Esegui come amministratore"
3. Conferma l'installazione
4. FATTO! 🎉

L'installer installerà AUTOMATICAMENTE:
✅ Chocolatey (package manager)
✅ Java 17 (se mancante)
✅ Maven (se mancante)
✅ TINTME (compilazione automatica)
✅ Icona sul Desktop
✅ Icona nel Menu Start

════════════════════════════════════════════════════════════════
  📱 COME AVVIARE TINTME
════════════════════════════════════════════════════════════════

Dopo l'installazione:
- Doppio click su "TINTME.bat" sul Desktop
- Oppure: Menu Start > TINTME
- Apri browser su: http://localhost:8080

⚠️  IMPORTANTE: Non chiudere la finestra nera (server)!

════════════════════════════════════════════════════════════════
  ⚙️  REQUISITI
════════════════════════════════════════════════════════════════

- Windows 10/11
- Connessione Internet (solo per prima installazione)
- Privilegi amministratore (per installare Java/Maven)

════════════════════════════════════════════════════════════════
  🆘 RISOLUZIONE PROBLEMI
════════════════════════════════════════════════════════════════

Se l'installazione fallisce:
1. Verifica connessione Internet
2. Disattiva temporaneamente l'antivirus
3. Esegui come amministratore
4. Controlla log in: C:\ProgramData\chocolatey\logs

════════════════════════════════════════════════════════════════
  📧 SUPPORTO
════════════════════════════════════════════════════════════════

Email: gabriele@tintme.com
Web: https://www.tintme.com

════════════════════════════════════════════════════════════════
README

echo "📦 Creando archivio ZIP..."
cd "$BUILD_DIR"
OUTPUT_ZIP="$OUTPUT_DIR/TINTME-Windows-Installer.zip"
zip -r "$OUTPUT_ZIP" . > /dev/null

# Pulizia
rm -rf "$BUILD_DIR"

# Mostra risultato
SIZE=$(du -h "$OUTPUT_ZIP" | cut -f1)

echo ""
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "  ✅ INSTALLER WINDOWS CREATO!"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""
echo "📦 File: $OUTPUT_ZIP"
echo "📊 Dimensione: $SIZE"
echo ""
echo "📤 CONDIVIDI QUESTO FILE AI TUOI AMICI WINDOWS!"
echo ""
echo "Istruzioni per l'installazione:"
echo "  1️⃣  Estrarre lo ZIP"
echo "  2️⃣  Click destro su INSTALLA-TINTME.bat"
echo "  3️⃣  Seleziona 'Esegui come amministratore'"
echo "  4️⃣  Tutto si installa automaticamente!"
echo ""
echo "L'installer installa automaticamente:"
echo "  ✅ Chocolatey (package manager)"
echo "  ✅ Java 17 (se mancante)"
echo "  ✅ Maven (se mancante)"
echo "  ✅ TINTME (compila e installa)"
echo "  ✅ Icona Desktop + Menu Start"
echo ""
