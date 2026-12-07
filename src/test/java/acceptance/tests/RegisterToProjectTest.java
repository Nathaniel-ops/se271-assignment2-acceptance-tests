package acceptance.tests;

import acceptance.bridge.FailureReason;
import acceptance.bridge.RegistrationResult;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/** User story 2 - registering to a project. */
public class RegisterToProjectTest extends AcceptanceTestBase {

    private static final String STUDENT_A = "111111118";
    private static final String STUDENT_B = "222222226";
    private static final String STUDENT_C = "333333334";
    private static final String ADVISOR_USER = "rlevi";
    private static final String ADVISOR_PASS = "Rl#2026pass";
    private static final String ADVISOR_NAME = "Dr. Ronit Levi";

    private String approvedProjectCode;

    /** Precondition: three third-year students, an advisor, and an approved project the advisor agreed to advise. */
    @Before
    public void prepareApprovedProjectWithAgreeingAdvisor() {
        assertTrue(bridge.addThirdYearStudent(STUDENT_A, "Dana", "Mizrahi"));
        assertTrue(bridge.addThirdYearStudent(STUDENT_B, "Yossi", "Peretz"));
        assertTrue(bridge.addThirdYearStudent(STUDENT_C, "Maya", "Katz"));
        assertTrue(bridge.addAdvisor(ADVISOR_USER, ADVISOR_PASS, ADVISOR_NAME));

        approvedProjectCode = bridge.addProject(validProposal());
        assertNotNull(approvedProjectCode);
        assertTrue(bridge.approveProject(approvedProjectCode));
        assertTrue(bridge.markProjectForAdvising(ADVISOR_USER, ADVISOR_PASS, approvedProjectCode));
    }

    /** AT2.1 - a pair of free third-year students registers with an agreeing advisor: success and an access code. */
    @Test
    public void register_pairWithAgreeingAdvisor_succeedsWithAccessCode() {
        RegistrationResult result = bridge.registerToProject(
                STUDENT_A, approvedProjectCode, Arrays.asList(STUDENT_A, STUDENT_B), ADVISOR_NAME);

        assertTrue("registration should succeed, got " + result, result.isSuccess());
        assertNotNull("an access code should be given", result.getAccessCode());
        assertFalse(result.getAccessCode().trim().isEmpty());
    }

    /** AT2.2 - the project already has two students: a third student is refused and told the project is full. */
    @Test
    public void register_projectAlreadyHasTwoStudents_failsWithProjectFull() {
        RegistrationResult first = bridge.registerToProject(
                STUDENT_A, approvedProjectCode, Arrays.asList(STUDENT_A, STUDENT_B), ADVISOR_NAME);
        assertTrue("precondition: the first pair is registered", first.isSuccess());

        RegistrationResult result = bridge.registerToProject(
                STUDENT_C, approvedProjectCode, Collections.singletonList(STUDENT_C), ADVISOR_NAME);

        assertFalse("a third student must not be registered, got " + result, result.isSuccess());
        assertEquals(FailureReason.PROJECT_FULL, result.getFailureReason());
    }
}
