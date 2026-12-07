package acceptance.bridge;

import java.util.List;

/**
 * Proxy adapter (stub). Lets the tests compile and run before the system exists by returning
 * fixed, predefined answers. It does not implement any business logic, so a passing test here
 * only confirms the test infrastructure and the connection, not the correctness of the system.
 */
public class ProxyBridge implements ProjectSystemBridge {

    static final String STUB_PROJECT_CODE = "STUB-PRJ-0001";
    static final String STUB_ACCESS_CODE = "STUB-ACCESS-0001";

    @Override
    public void reset() {
        // nothing to reset: the stub keeps no state
    }

    @Override
    public boolean addThirdYearStudent(String studentId, String firstName, String lastName) {
        return true;
    }

    @Override
    public boolean addAdvisor(String username, String password, String fullName) {
        return true;
    }

    @Override
    public boolean approveProject(String projectCode) {
        return true;
    }

    @Override
    public boolean markProjectForAdvising(String advisorUsername, String advisorPassword, String projectCode) {
        return true;
    }

    @Override
    public String addProject(ProjectProposal proposal) {
        return STUB_PROJECT_CODE;              // fixed answer: "a code was produced"
    }

    @Override
    public ProjectStatus getProjectStatus(String projectCode) {
        return ProjectStatus.IN_REVIEW;        // fixed answer: "the project is in review"
    }

    @Override
    public RegistrationResult registerToProject(String registeringStudentId, String projectCode,
                                                List<String> participantIds, String advisorName) {
        return RegistrationResult.succeeded(STUB_ACCESS_CODE);   // fixed answer: "registration succeeded"
    }
}
