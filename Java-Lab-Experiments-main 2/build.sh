#!/usr/bin/env bash
set -euo pipefail
mkdir -p bin
javac -d bin ./*.java
printf 'Compilation complete. Run a lab with: java -cp bin Lab01_StudentRecords\n'
