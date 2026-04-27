public class PolicyFactory {

    private static final String ROLLING = "SLIDING_WINDOW";

    public static ThrottlePolicy build(String policyType) {
        if (policyType == null) {
            throw new IllegalArgumentException("Policy type is missing");
        }

        switch (policyType.toUpperCase()) {
            case ROLLING:
                return new RollingWindowPolicy(5, 10_000L);
            default:
                throw new IllegalArgumentException("Unsupported policy: " + policyType);
        }
    }
}
