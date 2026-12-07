package acceptance.bridge;

import java.util.List;

/**
 * Real adapter: translates each story-level action into calls on the real final-projects
 * application and translates the application's answers back into the contract's types
 * (project code, {@link ProjectStatus}, {@link RegistrationResult} with {@link FailureReason}).
 *
 * The application has not been written yet, so every method is a skeleton. When the
 * developers deliver the system, only this class is filled in - the tests do not change.
 * Example of the intended shape:
 * <pre>
 *   public String addProject(ProjectProposal p) {
 *       ProposalService service = new ProposalService();
 *       return service.submit(p.projectName, p.shortDescription, ...).getCode();
 *   }
 * </pre>
 */
public class RealBridge implements ProjectSystemBridge {

    private static UnsupportedOperationException notYetAvailable() {
        return new UnsupportedOperationException("system not yet available");
    }

    @Override
    public void reset() {
        throw notYetAvailable();
    }

    @Override
    public boolean addThirdYearStudent(String studentId, String firstName, String lastName) {
        throw notYetAvailable();
    }

    @Override
    public boolean addAdvisor(String username, String password, String fullName) {
        throw notYetAvailable();
    }

    @Override
    public boolean approveProject(String projectCode) {
        throw notYetAvailable();
    }

    @Override
    public boolean markProjectForAdvising(String advisorUsername, String advisorPassword, String projectCode) {
        throw notYetAvailable();
    }

    @Override
    public String addProject(ProjectProposal proposal) {
        throw notYetAvailable();
    }

    @Override
    public ProjectStatus getProjectStatus(String projectCode) {
        throw notYetAvailable();
    }

    @Override
    public RegistrationResult registerToProject(String registeringStudentId, String projectCode,
                                                List<String> participantIds, String advisorName) {
        throw notYetAvailable();
    }
}
