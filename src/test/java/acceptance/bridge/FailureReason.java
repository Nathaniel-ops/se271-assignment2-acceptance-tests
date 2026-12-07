package acceptance.bridge;

/**
 * Business reasons for a failed registration, as derived from the requirements.
 * The bridge translates whatever the real system reports into one of these values,
 * so the tests never depend on message texts or on the system's internal codes.
 */
public enum FailureReason {
    PROJECT_FULL,                 // the project already has two students
    STUDENT_ALREADY_IN_PROJECT,   // a participant is already registered to another project this year
    PROJECT_NOT_APPROVED,         // the project was not approved / published
    ADVISOR_NOT_AGREED,           // the advisor did not mark this project as one they agree to advise
    ADVISOR_AT_CAPACITY,          // the advisor already advises four projects
    UNKNOWN_STUDENT,              // an ID that does not belong to a registered third-year student
    INVALID_INPUT                 // malformed input (e.g. ID with letters, missing advisor name)
}
