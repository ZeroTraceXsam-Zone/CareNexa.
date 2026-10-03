@echo off
setlocal
if not exist backend\.env if exist .env copy .env backend\.env >nul
start "CareNexa Backend" cmd /k "cd /d %~dp0backend && mvn spring-boot:run"
start "CareNexa Frontend" cmd /k "cd /d %~dp0frontend && npm install && npm run dev"
echo.
echo CareNexa startup windows opened. PostgreSQL must be running with the configured database.
echo Frontend: http://localhost:5173
pause
