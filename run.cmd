@echo off
REM TP6 runner - Spring Boot 3.2 + MySQL (docker container mlia-mysql, port 3307)
setlocal
cd /d "%~dp0"
mvn -q -B package -DskipTests
if errorlevel 1 exit /b 1
java -jar target\student-management.jar
endlocal
