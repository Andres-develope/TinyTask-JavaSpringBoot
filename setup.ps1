# ProjectSync Setup Script
# For Windows PowerShell

Write-Host "=== ProjectSync Setup Script ===" -ForegroundColor Green

# Check if MySQL is running
Write-Host "Checking MySQL service..." -ForegroundColor Yellow
$mysqlService = Get-Service -Name "MySQL*" -ErrorAction SilentlyContinue

if ($mysqlService) {
    Write-Host "✓ MySQL service found: $($mysqlService.Name)" -ForegroundColor Green
    if ($mysqlService.Status -eq "Running") {
        Write-Host "✓ MySQL is running" -ForegroundColor Green
    } else {
        Write-Host "⚠ MySQL is not running. Starting service..." -ForegroundColor Yellow
        Start-Service -Name $mysqlService.Name -ErrorAction SilentlyContinue
    }
} else {
    Write-Host "❌ MySQL service not found. Please install MySQL 8.0+" -ForegroundColor Red
    Write-Host "Download from: https://dev.mysql.com/downloads/installer/" -ForegroundColor Blue
    exit 1
}

# Check Java version
Write-Host "Checking Java version..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "❌ Java not found. Please install JDK 21+" -ForegroundColor Red
    Write-Host "Download from: https://adoptium.net/" -ForegroundColor Blue
    exit 1
}

# Check Maven
Write-Host "Checking Maven..." -ForegroundColor Yellow
try {
    $mvnVersion = mvn -version 2>&1 | Select-String "Apache Maven"
    Write-Host "✓ Maven found: $mvnVersion" -ForegroundColor Green
} catch {
    Write-Host "❌ Maven not found. Please install Maven 3.6+" -ForegroundColor Red
    Write-Host "Download from: https://maven.apache.org/download.cgi" -ForegroundColor Blue
    exit 1
}

# Create database if MySQL is available
Write-Host "Setting up database..." -ForegroundColor Yellow
Write-Host "Please ensure MySQL is configured with:" -ForegroundColor Blue
Write-Host "  - Username: root" -ForegroundColor Cyan
Write-Host "  - Password: password" -ForegroundColor Cyan
Write-Host "  - Or update src/main/resources/application.properties with your credentials" -ForegroundColor Cyan

# Compile the project
Write-Host "Compiling project..." -ForegroundColor Yellow
mvn clean compile

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Project compiled successfully" -ForegroundColor Green
} else {
    Write-Host "❌ Compilation failed" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "=== Setup Complete! ===" -ForegroundColor Green
Write-Host ""
Write-Host "To run the application:" -ForegroundColor Yellow
Write-Host "  mvn spring-boot:run" -ForegroundColor Cyan
Write-Host ""
Write-Host "To run tests:" -ForegroundColor Yellow
Write-Host "  mvn test" -ForegroundColor Cyan
Write-Host ""
Write-Host "Access points:" -ForegroundColor Yellow
Write-Host "  - Frontend: http://localhost:8080" -ForegroundColor Cyan
Write-Host "  - API: http://localhost:8080/api/projects" -ForegroundColor Cyan
Write-Host "  - Health Check: http://localhost:8080/api/projects/health" -ForegroundColor Cyan