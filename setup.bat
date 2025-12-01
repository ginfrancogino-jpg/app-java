@echo off
REM Script di setup automatico per Tintme su Windows
REM Questo script installa automaticamente tutte le dipendenze necessarie

setlocal enabledelayedexpansion

echo ========================================
echo   Setup di Tintme - Installazione
echo ========================================
echo.

REM Verifica se l'utente ha privilegi di amministratore
net session >nul 2>&1
if %errorLevel% neq 0 (
    echo [ERRORE] Questo script richiede privilegi di amministratore.
    echo Fai click destro e seleziona "Esegui come amministratore"
    pause
    exit /b 1
)

REM Verifica se Chocolatey e installato
where choco >nul 2>&1
if %errorLevel% neq 0 (
    echo [INFO] Chocolatey non trovato. Installazione in corso...
    @"%SystemRoot%\System32\WindowsPowerShell\v1.0\powershell.exe" -NoProfile -InputFormat None -ExecutionPolicy Bypass -Command "[System.Net.ServicePointManager]::SecurityProtocol = 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))" && SET "PATH=%PATH%;%ALLUSERSPROFILE%\chocolatey\bin"
    echo [OK] Chocolatey installato
) else (
    echo [OK] Chocolatey gia installato
)

REM Installa Java 21 se necessario
echo.
echo Controllo Java...
java -version >nul 2>&1
if %errorLevel% neq 0 (
    echo [INFO] Java non trovato. Installazione di Java 21...
    choco install openjdk21 -y
    echo [OK] Java 21 installato
) else (
    echo [OK] Java gia installato
)

REM Installa Maven se necessario
echo.
echo Controllo Maven...
where mvn >nul 2>&1
if %errorLevel% neq 0 (
    echo [INFO] Maven non trovato. Installazione in corso...
    choco install maven -y
    echo [OK] Maven installato
) else (
    echo [OK] Maven gia installato
)

REM Aggiorna le variabili d'ambiente
call refreshenv

REM Mostra versioni installate
echo.
echo ========================================
echo   Versioni installate:
echo ========================================
java -version 2>&1 | findstr "version"
mvn -version | findstr "Apache Maven"
echo.

REM Compila il progetto
echo ========================================
echo   Compilazione del progetto...
echo ========================================
call mvn clean package -DskipTests

if %errorLevel% equ 0 (
    echo.
    echo [OK] Progetto compilato con successo
    
    REM Copia il JAR nella root
    if exist "target\tintme-1.0.0.jar" (
        copy /Y "target\tintme-1.0.0.jar" "app.jar"
        echo [OK] app.jar creato
    )
    
    echo.
    echo ========================================
    echo   Setup completato con successo!
    echo ========================================
    echo.
    echo Per avviare l'applicazione, esegui:
    echo   run-app.bat
    echo.
) else (
    echo.
    echo [ERRORE] Errore durante la compilazione
    pause
    exit /b 1
)

pause
