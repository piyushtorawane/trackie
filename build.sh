#!/bin/bash

# Create directories if they don't exist
mkdir -p data

# Compile the Java files
echo "Compiling Java files..."
javac -cp "lib/*:src/main/java" src/main/java/**/*.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "To run the application, use: java -cp \"lib/*:src/main/java\" src.main.java.ui.MainWindow"
else
    echo "Compilation failed!"
fi