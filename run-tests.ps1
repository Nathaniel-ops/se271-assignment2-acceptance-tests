# Compiles and runs the acceptance tests with the JUnit jars in lib/ (no Maven needed).
# Usage:  .\run-tests.ps1                      -> runs against the stub (ProxyBridge)
#         .\run-tests.ps1 -RealBridge <class>  -> runs against a real bridge on the classpath
param([string]$RealBridge = "")
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
$out = "out"
if (Test-Path $out) { Remove-Item -Recurse -Force $out }
New-Item -ItemType Directory $out | Out-Null
$cp = "lib/junit-4.12.jar;lib/hamcrest-core-1.3.jar"
$sources = Get-ChildItem -Recurse src/test/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d $out -cp $cp $sources
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
$jvmArgs = @()
if ($RealBridge -ne "") { $jvmArgs += "-Dbridge.real=$RealBridge" }
java @jvmArgs -cp "$out;$cp" org.junit.runner.JUnitCore acceptance.tests.AddProjectTest acceptance.tests.RegisterToProjectTest
