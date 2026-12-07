package acceptance.bridge;

/** The details a proposer enters when adding a project (user story 1). Plain data, no behaviour. */
public class ProjectProposal {
    public String projectName;
    public String shortDescription;
    public int estimatedHours;
    public String proposerFirstName;
    public String proposerLastName;
    public String proposerEmail;
    public String proposerPhone;
    public String organization;

    public ProjectProposal(String projectName, String shortDescription, int estimatedHours,
                           String proposerFirstName, String proposerLastName,
                           String proposerEmail, String proposerPhone, String organization) {
        this.projectName = projectName;
        this.shortDescription = shortDescription;
        this.estimatedHours = estimatedHours;
        this.proposerFirstName = proposerFirstName;
        this.proposerLastName = proposerLastName;
        this.proposerEmail = proposerEmail;
        this.proposerPhone = proposerPhone;
        this.organization = organization;
    }
}
