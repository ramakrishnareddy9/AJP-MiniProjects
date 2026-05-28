@echo off
echo =============================================
echo Recipe Management System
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

echo Starting Recipe Management System...
echo.
echo NOTE: Make sure PostgreSQL is running!
echo Database: first_hibernate
echo User: postgres
echo.

call mvn exec:java -Dexec.mainClass="com.recipe.RecipeApplication"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Application exited with errors
    pause
    exit /b 1
)

pause
