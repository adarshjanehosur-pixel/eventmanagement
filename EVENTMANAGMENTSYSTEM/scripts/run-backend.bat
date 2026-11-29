@echo off
setlocal
cd /d "%~dp0..\backend\eventmanagmentsystem"
where java >nul 2>&1
if errorlevel 1 (
  echo Java was not found on PATH.
  echo Install a JDK and reopen VS Code.
  pause
  exit /b 1
)
for /f "tokens=2,*" %%A in ('where java') do set "JAVA_EXE=%%A" & goto :found
:found
for %%I in ("%JAVA_EXE%") do set "JAVA_HOME=%%~dpI.."
set "JAVA_HOME=%JAVA_HOME:\bin=\%"
if exist ".\mvnw.cmd" (
  call .\mvnw.cmd spring-boot:run
) else (
  echo Maven wrapper not found.
  pause
)
endlocal
