@echo off
title Lumi AI Chatbot - Compile and Run
echo Compiling source files...
if not exist "%~dp0build" mkdir "%~dp0build"
dir /s /b "%~dp0src\*.java" > "%~dp0sources.txt"
javac -d "%~dp0build" -encoding UTF-8 @"%~dp0sources.txt"
if errorlevel 1 (
    echo.
    echo Compilation failed. Make sure JDK is installed and added to PATH.
    pause
    exit /b 1
)
echo Compilation successful. Launching app...
java -cp "%~dp0build" com.lumiai.Main
pause
