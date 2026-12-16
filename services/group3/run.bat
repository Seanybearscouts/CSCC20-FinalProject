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

javac -encoding UTF-8 -d out -cp "%JAR%" models\Person.java models\Personnel.java dao\PersonnelDAO.java database\DatabaseConnection.java database\DatabaseInitializer.java services\group3\AttendanceRecord.java services\group3\AttendanceDAO.java services\group3\Report.java services\group3\WeeklyReport.java services\group3\MarkRenderer.java services\group3\AttendanceMonitor.java
if errorlevel 1 (
    pause
    exit /b 1
)

java -cp "out;%JAR%" services.group3.AttendanceMonitor
pause