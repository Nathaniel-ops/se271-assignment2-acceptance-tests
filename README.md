# SE 271 – Assignment 2: Acceptance Tests for the Final-Projects System

Acceptance tests (JUnit 4) written **before** the system exists, connected to it through an
**Interface Bridge** (method 3). Until the real system is written, a proxy bridge acts as a stub
with fixed answers.

## Structure
```
src/test/java/acceptance/bridge/   ProjectSystemBridge (interface), ProxyBridge (stub/proxy), Driver,
                                   data types: ProjectProposal, ProjectStatus, RegistrationResult, FailureReason
src/test/java/acceptance/tests/    AddProjectTest (story 1), RegisterToProjectTest (story 2)
lib/                               junit-4.12.jar, hamcrest-core-1.3.jar
```

## Requirements
JDK 11 or newer (`java` and `javac` on the PATH).

## Run (no Maven needed)
Windows PowerShell:
```powershell
.\run-tests.ps1
```
Linux / macOS / Git Bash:
```sh
./run-tests.sh
```
Or with Maven: `mvn test`

## Expected result with the stub
`Tests run: 4, Failures: 2`. The stub always answers "success", so the two tests that expect a
rejection (missing project name, project already full) fail. This is expected: running against the
stub only checks the tests and the connection, not a system that has not been written yet.

## Running against the real system
Put the real bridge class (implements `ProjectSystemBridge`) and the system on the classpath and pass
its name - the test code does not change:
```powershell
.\run-tests.ps1 -RealBridge com.college.projects.RealBridge
```
```sh
mvn test -Dbridge.real=com.college.projects.RealBridge
```
(Environment variable `BRIDGE_REAL` works as well.)
