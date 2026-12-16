@echo off
rem Go to the repo root (two folders up from this file)
cd /d "%~dp0..\.."

set "JAR="
for %%F in (lib\sqlite-jdbc*.jar) do set "JAR=%%F"
if not defined JAR (
    echo Put the sqlite-jdbc jar inside the lib folder of the repo.
    pause
    exit /b 1
)

javac -encoding UTF-8 -d out -cp "%JAR%" models\Person.java models\Personnel.java dao\PersonnelDAO.java database\DatabaseConnection.java database\DatabaseInitializer.java services\group8\AttendanceRecord.java services\group8\AttendanceDAO.java services\group8\Report.java services\group8\WeeklyReport.java services\group8\MarkRenderer.java services\group8\AttendanceMonitor.java
if errorlevel 1 (
    pause
    exit /b 1
)

java --enable-native-access=ALL-UNNAMED -cp "out;%JAR%" services.group8.AttendanceMonitor
pause
