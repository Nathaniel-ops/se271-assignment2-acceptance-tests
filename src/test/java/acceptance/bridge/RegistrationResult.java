package acceptance.bridge;

/** Outcome of a registration attempt (user story 2): an access code on success, otherwise a reason. */
public class RegistrationResult {
    private final boolean success;
    private final String accessCode;
    private final FailureReason failureReason;

    private RegistrationResult(boolean success, String accessCode, FailureReason failureReason) {
        this.success = success;
        this.accessCode = accessCode;
        this.failureReason = failureReason;
    }

    public static RegistrationResult succeeded(String accessCode) {
        return new RegistrationResult(true, accessCode, null);
    }

    public static RegistrationResult failed(FailureReason reason) {
        return new RegistrationResult(false, null, reason);
    }

    public boolean isSuccess()               { return success; }
    public String getAccessCode()            { return accessCode; }
    public FailureReason getFailureReason()  { return failureReason; }

    @Override
    public String toString() {
        return success ? "SUCCESS(accessCode=" + accessCode + ")" : "FAILED(" + failureReason + ")";
    }
}
