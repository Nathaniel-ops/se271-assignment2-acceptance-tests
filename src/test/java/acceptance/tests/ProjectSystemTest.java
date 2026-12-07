package acceptance.tests;

import acceptance.bridge.ProjectProposal;
import acceptance.bridge.ProjectStatus;
import acceptance.bridge.ProjectSystemBridge;
import acceptance.bridge.ProxyBridge;
import acceptance.bridge.RealBridge;
import acceptance.bridge.RegistrationResult;
import org.junit.After;
import org.junit.Before;

import java.util.List;

/**
 * Shared parent of the story test classes (Option 3). It holds the selected adapter and
 * exposes the story-level actions as delegating methods, so story tests call
 * addProject(...), registerToProject(...) etc. directly and keep the same calls when the
 * adapter changes.
 *
 * The adapter is chosen by run configuration: -Dbridge=Real or -Dbridge=Proxy (default Proxy).
 */
public abstract class ProjectSystemTest {

    public static final String BRIDGE_PROPERTY = "bridge";

    private ProjectSystemBridge testInf;

    public void setTestInterface(String type) {
        if ("Real".equals(type)) {
            testInf = new RealBridge();
        } else if ("Proxy".equals(type)) {
            testInf = new ProxyBridge();
        } else {
            throw new IllegalArgumentException(type);
        }
    }

    /** Selects the adapter and starts every test from a known state. */
    @Before
    public void setUp() {
        setTestInterface(System.getProperty(BRIDGE_PROPERTY, "Proxy"));
        reset();
    }

    /** Restores the known state; JUnit runs @After even when an assertion failed. */
    @After
    public void tearDown() {
        reset();
    }

    // ---------- delegating methods (story-level actions) ----------

    public void reset() {
        testInf.reset();
    }

    public boolean addThirdYearStudent(String studentId, String firstName, String lastName) {
        return testInf.addThirdYearStudent(studentId, firstName, lastName);
    }

    public boolean addAdvisor(String username, String password, String fullName) {
        return testInf.addAdvisor(username, password, fullName);
    }

    public boolean approveProject(String projectCode) {
        return testInf.approveProject(projectCode);
    }

    public boolean markProjectForAdvising(String advisorUsername, String advisorPassword, String projectCode) {
        return testInf.markProjectForAdvising(advisorUsername, advisorPassword, projectCode);
    }

    public String addProject(ProjectProposal proposal) {
        return testInf.addProject(proposal);
    }

    public ProjectStatus getProjectStatus(String projectCode) {
        return testInf.getProjectStatus(projectCode);
    }

    public RegistrationResult registerToProject(String registeringStudentId, String projectCode,
                                                List<String> participantIds, String advisorName) {
        return testInf.registerToProject(registeringStudentId, projectCode, participantIds, advisorName);
    }

    // ---------- test data ----------

    /** A complete, valid proposal used as the base for the tests. */
    protected ProjectProposal validProposal() {
        return new ProjectProposal(
                "Smart parking app",
                "Mobile app that shows free parking spots on campus in real time",
                400,
                "Noa", "Cohen",
                "noa.cohen@example.com", "050-1234567",
                "Computer Science Dept.");
    }
}
