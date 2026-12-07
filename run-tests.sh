#!/bin/sh
# Compiles and runs the acceptance-test suite with the JUnit jars in lib/ (no Maven needed).
# Usage:  ./run-tests.sh        -> Proxy adapter (stub with fixed answers)
#         ./run-tests.sh Real   -> Real adapter (the real application)
cd "$(dirname "$0")" || exit 1
BRIDGE="${1:-Proxy}"
SEP=":"; case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) SEP=";";; esac
CP="lib/junit-4.12.jar${SEP}lib/hamcrest-core-1.3.jar"
rm -rf out && mkdir out
javac -encoding UTF-8 -d out -cp "$CP" $(find src/test/java -name '*.java') || exit 1
java "-Dbridge=$BRIDGE" -cp "out${SEP}${CP}" org.junit.runner.JUnitCore acceptance.tests.AllTests
