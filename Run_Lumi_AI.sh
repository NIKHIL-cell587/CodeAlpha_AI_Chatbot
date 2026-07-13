#!/bin/bash
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
echo "Building latest version from source..."
mkdir -p "$DIR/build"
find "$DIR/src" -name "*.java" > "$DIR/sources.txt"
javac -d "$DIR/build" -encoding UTF-8 @"$DIR/sources.txt"
if [ $? -ne 0 ]; then
    echo "Could not compile. Make sure Java JDK 8 or higher is installed."
    exit 1
fi
echo "Starting Lumi AI Chatbot..."
java -cp "$DIR/build" com.lumiai.Main
