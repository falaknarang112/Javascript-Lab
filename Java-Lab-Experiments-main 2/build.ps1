$ErrorActionPreference = 'Stop'
New-Item -ItemType Directory -Force -Path bin | Out-Null
javac -d bin *.java
Write-Host 'Compilation complete. Run a lab with: java -cp bin Lab01_StudentRecords'
