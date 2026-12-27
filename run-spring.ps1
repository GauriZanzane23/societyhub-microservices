$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21.0.12"
Get-NetTCPConnection -LocalPort 8081,8082,8083,8084 -State Listen -ErrorAction SilentlyContinue |
  ForEach-Object { Stop-Process -Id $_.OwningProcess -Force }
mvn -f backend-spring/pom.xml clean package
if ($LASTEXITCODE -ne 0) { throw "Build failed" }
foreach ($s in "auth","billing","community","security") {
  Start-Process powershell -ArgumentList "-NoExit", "-Command", "java -jar backend-spring/$s/target/$s.jar"
}
Set-Location societyhub-frontend
npm install
npm run dev
