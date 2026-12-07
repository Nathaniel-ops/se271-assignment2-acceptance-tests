package acceptance.bridge;

import java.util.List;

/**
 * Option 3 (Interface Bridge): the contract of story-level actions the acceptance tests need
 * from the final-projects system. Tests depend on these actions, not on how they are carried out.
 * Two adapters implement it: {@link RealBridge} (calls the real application) and
 * {@link ProxyBridge} (fixed answers, used until the application exists).
 */
public interface ProjectSystemBridge {

    // ---------- known system state ----------

    /** Returns the system to a known, empty starting state (no students, advisors or projects). */
    void reset();

    // ---------- seeding preconditions ----------

    /** Registers a third-year student in the system. Returns true if the student now exists. */
    boolean addThirdYearStudent(String studentId, String firstName, String lastName);

    /** Registers an academic advisor with college credentials. Returns true if the advisor now exists. */
    boolean addAdvisor(String username, String password, String fullName);

    /** Head of projects approves a proposed project through the administration interface. */
    boolean approveProject(String projectCode);

    /** An advisor logs in with their credentials and marks a project they agree to advise. */
    boolean markProjectForAdvising(String advisorUsername, String advisorPassword, String projectCode);

    // ---------- user story 1: adding a project ----------

    /**
     * Submits and confirms a project proposal.
     * @return the project code produced by the system, or {@code null} if the proposal was not accepted.
     */
    String addProject(ProjectProposal proposal);

    /** @return the current status of the project with this code, or {@code null} if the code is unknown. */
    ProjectStatus getProjectStatus(String projectCode);

    // ---------- user story 2: registering to a project ----------

    /**
     * A student registers to a project, entering the IDs of all participants and the advisor's name,
     * and confirms.
     */
    RegistrationResult registerToProject(String registeringStudentId, String projectCode,
                                         List<String> participantIds, String advisorName);
}
