@echo off
@path="C:\Users\Dev\Documents\java\jdk-17.0.12\bin"
echo.
echo ==============================================
echo     Database Installer - Via Maven
echo ==============================================
echo.
echo Compilando e iniciando via Maven...
echo.

mvn clean compile exec:java -Dexec.mainClass="org.majestic.DatabaseInstaller"

echo.
echo Instalador finalizado.
pause
