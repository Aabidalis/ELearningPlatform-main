@echo off
echo ======================================
echo   EduLearn - E-Learning Platform
echo ======================================
echo.
echo Starting the application...
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven from https://maven.apache.org/download.cgi
    pause
    exit /b 1
)

REM Install dependencies if needed
if not exist "target" (
    echo Installing dependencies...
    call mvn clean install
    if %ERRORLEVEL% NEQ 0 (
        echo ERROR: Failed to install dependencies
        pause
        exit /b 1
    )
)

REM Run the application
echo.
echo Starting server...
echo.
echo Once started, open your browser and go to:
echo http://localhost:8080
echo.
echo Press Ctrl+C to stop the server
echo.

call mvn exec:java

pause

