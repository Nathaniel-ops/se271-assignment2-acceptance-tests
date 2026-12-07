#!/bin/sh
# Compiles and runs the acceptance tests with the JUnit jars in lib/ (no Maven needed).
# Usage:  ./run-tests.sh                 -> runs against the stub (ProxyBridge)
#         ./run-tests.sh <RealBridgeClass> -> runs against a real bridge on the classpath
cd "$(dirname "$0")" || exit 1
SEP=":"; case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) SEP=";";; esac
CP="lib/junit-4.12.jar${SEP}lib/hamcrest-core-1.3.jar"
rm -rf out && mkdir out
javac -encoding UTF-8 -d out -cp "$CP" $(find src/test/java -name '*.java') || exit 1
if [ -n "$1" ]; then PROP="-Dbridge.real=$1"; else PROP=""; fi
java $PROP -cp "out${SEP}${CP}" org.junit.runner.JUnitCore acceptance.tests.AddProjectTest acceptance.tests.RegisterToProjectTest
