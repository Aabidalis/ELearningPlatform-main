#!/bin/bash

echo "======================================"
echo "  EduLearn - E-Learning Platform"
echo "======================================"
echo ""
echo "Starting the application..."
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed or not in PATH"
    echo "Please install Maven from https://maven.apache.org/download.cgi"
    exit 1
fi

# Install dependencies if needed
if [ ! -d "target" ]; then
    echo "Installing dependencies..."
    mvn clean install
    if [ $? -ne 0 ]; then
        echo "ERROR: Failed to install dependencies"
        exit 1
    fi
fi

# Run the application
echo ""
echo "Starting server..."
echo ""
echo "Once started, open your browser and go to:"
echo "http://localhost:8080"
echo ""
echo "Press Ctrl+C to stop the server"
echo ""

mvn exec:java

