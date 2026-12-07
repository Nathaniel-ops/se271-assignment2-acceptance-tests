package acceptance.tests;

import acceptance.bridge.Driver;
import acceptance.bridge.ProjectProposal;
import acceptance.bridge.ProjectSystemBridge;
import org.junit.Before;

/** Common setup: every test class receives a bridge object from the Driver. */
public abstract class AcceptanceTestBase {

    protected ProjectSystemBridge bridge;

    @Before
    public void setUpBridge() {
        bridge = Driver.getBridge();
    }

    /** A complete, valid proposal used as the base for story 1 tests. */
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
