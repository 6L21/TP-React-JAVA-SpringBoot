@echo off
REM Kwiz Spring Boot Startup Script
title Kwiz Spring Boot Backend

echo ============================================================
echo    Kwiz Spring Boot Backend - Startup
echo ============================================================
echo.

cd /d "C:\Users\sylva\Documents\M2\Dev-web\ProjetREACT-Sylvain-Chollet\kwiz-spring"

echo Building project...
call mvnw.cmd clean package -DskipTests

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Build failed!
    echo.
    pause
    exit /b 1
)

echo.
echo ============================================================
echo   Starting Spring Boot on http://localhost:8080/api
echo   Press Ctrl+C to stop
echo ============================================================
echo.

java -jar target/kwiz-spring-1.0.0.jar --server.port=8080 --server.servlet.context-path=/api

pause
