# PowerShell Microservice Generator
# Usage: .\generate-microservice.ps1 -ServiceName "user-service" -EntityName "User" -Database "mysql"

param(
    [string]$ServiceName = "example-service",
    [string]$EntityName = "Example",
    [string]$Database = "mysql"
)

$PackageName = "com.microservice." + ($ServiceName -replace '-', '')

Write-Host "🚀 Generating microservice: $ServiceName" -ForegroundColor Green
Write-Host "📦 Entity: $EntityName" -ForegroundColor Green
Write-Host "🗄️  Database: $Database" -ForegroundColor Green
Write-Host "📂 Package: $PackageName" -ForegroundColor Green

# Create directory structure
$BasePath = "src/main/java/$($PackageName -replace '\.', '/')"
@("controller", "service", "repository", "model", "dto", "config", "exception") | ForEach-Object {
    New-Item -ItemType Directory -Force -Path "$BasePath/$_" | Out-Null
}

New-Item -ItemType Directory -Force -Path "src/main/resources" | Out-Null
New-Item -ItemType Directory -Force -Path "src/test/java/$($PackageName -replace '\.', '/')" | Out-Null
New-Item -ItemType Directory -Force -Path ".github/docker" | Out-Null

Write-Host "✅ Directory structure created" -ForegroundColor Green
Write-Host "📝 Next: Configure pom.xml, create entity classes, and generate REST endpoints" -ForegroundColor Yellow
