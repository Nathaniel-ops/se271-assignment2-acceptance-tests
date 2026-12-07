# Compiles and runs the acceptance-test suite with the JUnit jars in lib/ (no Maven needed).
# Usage:  .\run-tests.ps1                 -> Proxy adapter (stub with fixed answers)
#         .\run-tests.ps1 -Bridge Real    -> Real adapter (the real application)
param([ValidateSet("Proxy", "Real")][string]$Bridge = "Proxy")
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$out = "out"
if (Test-Path $out) { Remove-Item -Recurse -Force $out }
New-Item -ItemType Directory $out | Out-Null
$cp = "lib/junit-4.12.jar;lib/hamcrest-core-1.3.jar"
$sources = Get-ChildItem -Recurse src/test/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d $out -cp $cp $sources
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java "-Dbridge=$Bridge" -cp "$out;$cp" org.junit.runner.JUnitCore acceptance.tests.AllTests
