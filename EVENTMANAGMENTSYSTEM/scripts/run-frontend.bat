@echo off
cd /d "%~dp0..\frontend"
where python >nul 2>nul
if %errorlevel%==0 (
  echo Frontend: http://localhost:5500
  python -m http.server 5500
) else (
  echo Python was not found. Use VS Code Live Server on frontend/index.html instead.
  pause
)
