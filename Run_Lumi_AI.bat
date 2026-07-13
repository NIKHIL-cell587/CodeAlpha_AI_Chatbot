@echo off
title Lumi AI Chatbot
echo Building latest version from source...
if not exist "%~dp0build" mkdir "%~dp0build"
dir /s /b "%~dp0src\*.java" > "%~dp0sources.txt"
javac -d "%~dp0build" -encoding UTF-8 @"%~dp0sources.txt"
if errorlevel 1 (
    echo.
    echo Could not compile. Make sure Java JDK 8 or higher is installed.
    echo Download it from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)
echo Starting Lumi AI Chatbot...
java -cp "%~dp0build" com.lumiai.Main
if errorlevel 1 (
    echo.
    echo Could not start the app. Make sure Java is installed correctly.
    pause
)
