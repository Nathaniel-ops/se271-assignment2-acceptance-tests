# SE 271 – Assignment 2: Acceptance Tests for the Final-Projects System

Acceptance tests (JUnit 4) written **before** the system exists. They are connected to the system
through an **Interface Bridge** (Option 3 from the lecture):

```
AddProjectTest, RegisterToProjectTest  --extends-->  ProjectSystemTest  --delegates to-->  ProjectSystemBridge (interface)
                                                    (setTestInterface)                      ^             ^
                                                                                       RealBridge     ProxyBridge
                                                                                  (real application) (stub, fixed answers)
```

## Structure
```
src/test/java/acceptance/bridge/   ProjectSystemBridge (interface), RealBridge, ProxyBridge,
                                   data types: ProjectProposal, ProjectStatus, RegistrationResult, FailureReason
src/test/java/acceptance/tests/    ProjectSystemTest (shared parent: adapter selection, reset, delegating actions)
                                   AddProjectTest (story 1), RegisterToProjectTest (story 2), AllTests (suite)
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

## Expected result with the Proxy adapter (default)
`Tests run: 4, Failures: 2`. The stub always answers "success", so the two tests that expect a
rejection (missing project name, project already full) fail. This is expected: running against the
stub only checks the tests and the connection, not a system that has not been written yet.

## Choosing the adapter
The adapter is selected by run configuration, not by changing the tests:
```powershell
.\run-tests.ps1 -Bridge Real
```
```sh
./run-tests.sh Real
mvn test -Dbridge=Real
```
Until the application exists, `RealBridge` throws `UnsupportedOperationException("system not yet available")`.
