$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$cfg = "$HOME\societyhub.properties"
if (-not (Test-Path $cfg)) {
  "db.password=`r`nadmin.password=`r`ntoken.secret=$([guid]::NewGuid())$([guid]::NewGuid())" | Set-Content $cfg -Encoding ascii
  Start-Process notepad $cfg -Wait
}
$t = "$HOME\Downloads\apache-tomcat-10.1.26\apache-tomcat-10.1.26"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21.0.12"
$env:CATALINA_HOME = $t
$env:CATALINA_BASE = $t
Get-NetTCPConnection -LocalPort 8080 -State Listen -ErrorAction SilentlyContinue | ForEach-Object { Stop-Process -Id $_.OwningProcess -Force }
Start-Sleep 3
mvn clean package
if ($LASTEXITCODE -ne 0) { throw "Build failed" }
Remove-Item "$t\webapps\societyhub*" -Recurse -Force -ErrorAction SilentlyContinue
foreach ($s in "auth","billing","community","security") {
  Remove-Item "$t\webapps\$s" -Recurse -Force -ErrorAction SilentlyContinue
  Copy-Item "$s\target\$s.war" "$t\webapps\" -Force
}
& "$t\bin\startup.bat"
Set-Location societyhub-frontend
npm install
npm run dev
