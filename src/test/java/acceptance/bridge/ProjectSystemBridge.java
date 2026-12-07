package acceptance.bridge;

import java.util.List;

/**
 * Interface Bridge (method 3): the business operations and the information the
 * acceptance tests need from the final-projects system. The tests talk only to this
 * interface; they know nothing about how the system is built or how it is reached
 * (UI, HTTP, database...). An implementing object is handed to the tests by {@link Driver}.
 */
public interface ProjectSystemBridge {

    // ---------- preparing the system state (preconditions) ----------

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
