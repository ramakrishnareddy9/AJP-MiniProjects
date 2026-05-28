@echo off
echo =============================================
echo Recipe Management System - Build Script
echo =============================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo.
    echo Please install Maven from: https://maven.apache.org/download.cgi
    echo Or add Maven to your system PATH
    pause
    exit /b 1
)

echo [1/3] Cleaning previous build...
call mvn clean
if %ERRORLEVEL% NEQ 0 (
    echo Build failed during clean phase
    pause
    exit /b 1
)

echo.
echo [2/3] Compiling project...
call mvn compile
if %ERRORLEVEL% NEQ 0 (
    echo Build failed during compile phase
    pause
    exit /b 1
)

echo.
echo [3/3] Build successful!
echo.
echo =============================================
echo To run the application, execute: run.bat
echo =============================================
pause
