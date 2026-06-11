#!/usr/bin/env pwsh
# Kwiz Spring Boot Startup Script

Write-Host "=== Kwiz Spring Boot Backend ===" -ForegroundColor Green
Write-Host "Building and starting on port 8080..." -ForegroundColor Cyan

# Clean, build, and run
.\mvnw.cmd clean spring-boot:run -DskipTests

# If startup fails, show help
if ($LASTEXITCODE -ne 0) {
    Write-Host "`n[ERROR] Startup failed!" -ForegroundColor Red
    Write-Host "Troubleshooting options:" -ForegroundColor Yellow
    Write-Host "1. Check H2 console: http://localhost:8080/api/h2-console" -ForegroundColor White
    Write-Host "2. View full logs: .\mvnw.cmd clean spring-boot:run -X" -ForegroundColor White
    Write-Host "3. Rebuild cache: Remove-Item -Path ~/.m2/repository/com -Force -Recurse" -ForegroundColor White
}
else {
    Write-Host "`n✅ Server started successfully!" -ForegroundColor Green
    Write-Host "📍 API endpoint: http://localhost:8080/api" -ForegroundColor Green
    Write-Host "📊 H2 Console: http://localhost:8080/api/h2-console" -ForegroundColor Green
}
