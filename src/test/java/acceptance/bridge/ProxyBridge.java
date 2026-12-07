package acceptance.bridge;

import java.util.List;

/**
 * Proxy bridge. While the real system does not exist ({@code real == null}) it acts as a
 * stub and returns fixed, predefined answers, so the tests compile and run. Once a real
 * bridge is plugged in, every call is forwarded to it unchanged.
 *
 * A green result against the stub only proves that the tests and the connection work,
 * not that the (not yet written) system is correct.
 */
public class ProxyBridge implements ProjectSystemBridge {

    static final String STUB_PROJECT_CODE = "STUB-PRJ-0001";
    static final String STUB_ACCESS_CODE = "STUB-ACCESS-0001";

    private ProjectSystemBridge real;

    public void setRealBridge(ProjectSystemBridge real) {
        this.real = real;
    }

    @Override
    public boolean addThirdYearStudent(String studentId, String firstName, String lastName) {
        if (real != null) return real.addThirdYearStudent(studentId, firstName, lastName);
        return true;
    }

    @Override
    public boolean addAdvisor(String username, String password, String fullName) {
        if (real != null) return real.addAdvisor(username, password, fullName);
        return true;
    }

    @Override
    public boolean approveProject(String projectCode) {
        if (real != null) return real.approveProject(projectCode);
        return true;
    }

    @Override
    public boolean markProjectForAdvising(String advisorUsername, String advisorPassword, String projectCode) {
        if (real != null) return real.markProjectForAdvising(advisorUsername, advisorPassword, projectCode);
        return true;
    }

    @Override
    public String addProject(ProjectProposal proposal) {
        if (real != null) return real.addProject(proposal);
        return STUB_PROJECT_CODE;          // fixed answer: "a code was produced"
    }

    @Override
    public ProjectStatus getProjectStatus(String projectCode) {
        if (real != null) return real.getProjectStatus(projectCode);
        return ProjectStatus.IN_REVIEW;    // fixed answer: "the project is in review"
    }

    @Override
    public RegistrationResult registerToProject(String registeringStudentId, String projectCode,
                                                List<String> participantIds, String advisorName) {
        if (real != null) return real.registerToProject(registeringStudentId, projectCode, participantIds, advisorName);
        return RegistrationResult.succeeded(STUB_ACCESS_CODE);   // fixed answer: "registration succeeded"
    }
}
