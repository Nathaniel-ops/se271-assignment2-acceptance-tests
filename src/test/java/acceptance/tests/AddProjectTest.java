package acceptance.tests;

import acceptance.bridge.ProjectProposal;
import acceptance.bridge.ProjectStatus;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertFalse;

/** User story 1 - adding a project. */
public class AddProjectTest extends AcceptanceTestBase {

    /** AT1.1 - all mandatory details entered and confirmed: a code is produced and the project is "in review". */
    @Test
    public void addProject_allDetailsConfirmed_returnsCodeAndStatusInReview() {
        String code = bridge.addProject(validProposal());

        assertNotNull("a project code should be produced", code);
        assertFalse("the project code should not be empty", code.trim().isEmpty());
        assertEquals(ProjectStatus.IN_REVIEW, bridge.getProjectStatus(code));
    }

    /** AT1.2 - a mandatory detail (project name) is missing: the proposal is not accepted and no code is produced. */
    @Test
    public void addProject_missingProjectName_notAcceptedAndNoCode() {
        ProjectProposal proposal = validProposal();
        proposal.projectName = "";

        String code = bridge.addProject(proposal);

        assertNull("no project code should be produced for an incomplete proposal", code);
    }
}
