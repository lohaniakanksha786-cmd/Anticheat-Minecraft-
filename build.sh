#!/bin/bash
# Build script for Anticheat Plugin

echo "========================================="
echo "Building Anticheat Plugin for Minecraft 1.21"
echo "========================================="

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed. Please install Maven first."
    exit 1
fi

# Clean and build
echo "Running Maven build..."
mvn clean package -B

# Check if build was successful
if [ $? -eq 0 ]; then
    echo ""
    echo "========================================="
    echo "✅ Build successful!"
    echo "JAR file: target/anticheat-1.0.0.jar"
    echo "========================================="
    echo ""
    echo "To install on your server:"
    echo "1. Copy target/anticheat-1.0.0.jar to your server's plugins/ folder"
    echo "2. Restart the server"
    echo "3. Check /plugin list to verify it loads"
else
    echo ""
    echo "========================================="
    echo "❌ Build failed! Check the errors above."
    echo "========================================="
    exit 1
fi