#!/bin/bash
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
mkdir -p "$DIR/build"
find "$DIR/src" -name "*.java" > "$DIR/sources.txt"
echo "Compiling source files..."
javac -d "$DIR/build" -encoding UTF-8 @"$DIR/sources.txt"
if [ $? -ne 0 ]; then
    echo "Compilation failed. Make sure JDK is installed."
    exit 1
fi
echo "Compilation successful. Launching app..."
java -cp "$DIR/build" com.lumiai.Main
