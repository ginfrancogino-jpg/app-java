@echo off
REM Script per avviare Tintme su Windows

echo ========================================
echo   Avvio Tintme
echo ========================================
echo.

REM Verifica se app.jar esiste
if not exist "app.jar" (
    echo [ERRORE] app.jar non trovato!
    echo Esegui prima setup.bat per compilare il progetto
    pause
    exit /b 1
)

REM Configura Java 21 se disponibile
if exist "%ProgramFiles%\Eclipse Adoptium\jdk-21*" (
    for /d %%i in ("%ProgramFiles%\Eclipse Adoptium\jdk-21*") do (
        set "JAVA_HOME=%%i"
        set "PATH=%%i\bin;%PATH%"
    )
)

REM Esegui l'applicazione
echo Avvio applicazione...
java -jar app.jar

echo.
echo Applicazione chiusa
pause
