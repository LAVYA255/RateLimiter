public class Throttler {

    private final ThrottlePolicy policy;

    public Throttler(ThrottlePolicy policy) {
        this.policy = policy;
    }

    public boolean shouldAccept(IncomingRequest incoming) {
        return this.policy.isPermitted(incoming);
    }
}
