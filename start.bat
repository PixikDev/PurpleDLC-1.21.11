@echo off
chcp 65001 >nul
title PurpleDLC Launcher
cd /d "%~dp0"

echo ==========================================
echo   PurpleDLC  ^|  Minecraft 1.21.11 (Fabric)
echo ==========================================

where java >nul 2>nul
if errorlevel 1 (
    echo [!] Java не найдена. Установи JDK 21 ^(например Temurin: https://adoptium.net^) и добавь в PATH / JAVA_HOME.
    pause
    exit /b 1
)

for /f "tokens=3" %%v in ('java -version 2^>^&1 ^| findstr /i "version"') do set JV=%%~v
echo Java: %JV%
echo Первый запуск скачивает Gradle, Minecraft и Fabric - это может занять несколько минут.
echo.

call gradlew.bat runClient
if errorlevel 1 (
    echo.
    echo [!] Запуск завершился с ошибкой. Смотри лог выше.
    pause
)
