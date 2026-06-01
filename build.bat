@echo off
REM Build script for Anticheat Plugin (Windows)

echo =========================================
echo Building Anticheat Plugin for Minecraft 1.21
echo =========================================

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven is not installed. Please install Maven first.
    pause
    exit /b 1
)

REM Clean and build
echo Running Maven build...
call mvn clean package -B

if %ERRORLEVEL% EQU 0 (
    echo.
    echo =========================================
    echo Build successful!
    echo JAR file: target/anticheat-1.0.0.jar
    echo =========================================
    echo.
    echo To install on your server:
    echo 1. Copy target/anticheat-1.0.0.jar to your server's plugins/ folder
    echo 2. Restart the server
    echo 3. Check /plugin list to verify it loads
    pause
) else (
    echo.
    echo =========================================
    echo Build failed! Check the errors above.
    echo =========================================
    pause
    exit /b 1
)